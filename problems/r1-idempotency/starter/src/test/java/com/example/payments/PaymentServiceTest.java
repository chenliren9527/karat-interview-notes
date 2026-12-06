package com.example.payments;

import com.example.payments.domain.Payment;
import com.example.payments.repo.PaymentRepository;
import com.example.payments.service.ConflictException;
import com.example.payments.service.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * 任务 1：先让这个测试变绿（它现在应该是红的）。
 * 任务 2：把两个 @Disabled 的测试打开，并让它们通过。
 */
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
        service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
        service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));

        assertThat(repo.count()).isEqualTo(1);
    }

    @Test
    @Disabled("任务 2：同 key 不同金额应返回 409")
    void sameKeyDifferentAmountIsRejected() {
        service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));

        assertThatThrownBy(() ->
                service.charge("t1", "ord-1", "key-1", new BigDecimal("12.00")))
                .isInstanceOf(ConflictException.class);
    }

    @Test
    @Disabled("任务 2：并发重试只能产生一条记录")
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
