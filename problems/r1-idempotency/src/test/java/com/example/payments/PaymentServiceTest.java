package com.example.payments;

import com.example.payments.domain.Payment;
import com.example.payments.repo.PaymentRepository;
import com.example.payments.service.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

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
    void createsPayment() {
        Payment payment = service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));

        assertThat(payment.getId()).isNotNull();
        assertThat(repo.count()).isEqualTo(1);
    }

    @Test
    void retryWithSameKeyCreatesOnePayment() {
        service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
        service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));

        assertThat(repo.count()).isEqualTo(1);
    }
}
