package com.example.payments;

import com.example.payments.domain.Payment;
import com.example.payments.repo.PaymentRepository;
import com.example.payments.service.ConflictException;
import com.example.payments.service.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class PaymentServiceTest {

    @Autowired
    PaymentService service;

    @Autowired
    PaymentRepository repo;

    @BeforeEach
    void clean() {
        repo.deleteAll();
    }

    @Test
    void retryWithSameKeyCreatesOnePayment() {
        Payment first = service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
        Payment retry = service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));

        assertThat(repo.count()).isEqualTo(1);
        assertThat(retry.getId()).isEqualTo(first.getId());
    }

    @Test
    void sameKeyDifferentAmountIsRejected() {
        service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));

        assertThatThrownBy(() ->
                service.charge("t1", "ord-1", "key-1", new BigDecimal("12.00")))
                .isInstanceOf(ConflictException.class);
    }

    @Test
    void sameKeyInDifferentTenantIsIndependent() {
        Payment a = service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
        Payment b = service.charge("t2", "ord-1", "key-1", new BigDecimal("10.00"));

        assertThat(repo.count()).isEqualTo(2);
        assertThat(b.getId()).isNotEqualTo(a.getId());
    }

    @Test
    void concurrentRetriesCreateOnePayment() throws Exception {
        int threads = 10;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch start = new CountDownLatch(1);
        List<Future<Payment>> futures = new ArrayList<>();

        for (int i = 0; i < threads; i++) {
            futures.add(pool.submit(() -> {
                start.await();
                return service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
            }));
        }
        start.countDown();

        Long firstId = null;
        for (Future<Payment> f : futures) {
            try {
                Payment p = f.get(5, TimeUnit.SECONDS);
                if (firstId == null) {
                    firstId = p.getId();
                }
                assertThat(p.getId()).isEqualTo(firstId);
            } catch (ExecutionException e) {
                assertThat(e.getCause()).isInstanceOf(ConflictException.class);
            }
        }
        pool.shutdown();

        assertThat(repo.count()).isEqualTo(1);
    }
}
