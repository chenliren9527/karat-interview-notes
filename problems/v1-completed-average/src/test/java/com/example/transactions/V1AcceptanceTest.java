package com.example.transactions;

import com.example.transactions.domain.Transaction;
import com.example.transactions.domain.TransactionStatus;
import com.example.transactions.repo.TransactionRepository;
import com.example.transactions.service.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class V1AcceptanceTest {

    @Autowired
    TransactionService service;

    @Autowired
    TransactionRepository repo;

    @BeforeEach
    void seed() {
        repo.deleteAll();
        repo.saveAll(List.of(
                new Transaction("A", new BigDecimal("10.00"), TransactionStatus.COMPLETED),
                new Transaction("A", new BigDecimal("20.00"), TransactionStatus.COMPLETED),
                new Transaction("A", new BigDecimal("91.00"), TransactionStatus.FAILED),
                new Transaction("B", new BigDecimal("7.00"), TransactionStatus.FAILED),
                new Transaction("C", new BigDecimal("5.00"), TransactionStatus.COMPLETED)));
    }

    @Test
    void failedTransactionsAreExcludedFromNumeratorAndDenominator() {
        // (10 + 20) / 2 = 15.00, not (10 + 20 + 91) / 3 = 40.33.
        assertThat(service.averagePerCustomer("A")).isEqualByComparingTo("15.00");
    }

    @Test
    void customerWithOnlyFailedTransactionsGetsZeroNotGlobalAverage() {
        assertThat(service.averagePerCustomer("B")).isEqualByComparingTo("0");
    }

    @Test
    void completedCustomerIsUnaffectedByOtherCustomersFailures() {
        assertThat(service.averagePerCustomer("C")).isEqualByComparingTo("5.00");
        assertThat(service.averagePerCustomer("Z")).isEqualByComparingTo("0");
        assertThat(service.list()).hasSize(5);
    }
}
