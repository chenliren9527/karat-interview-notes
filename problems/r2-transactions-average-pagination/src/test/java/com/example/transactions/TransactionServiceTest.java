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
class TransactionServiceTest {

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
                new Transaction("A", new BigDecimal("15.00"), TransactionStatus.COMPLETED),
                new Transaction("B", new BigDecimal("5.00"), TransactionStatus.COMPLETED)));
    }

    @Test
    void averagesOnlyTheCustomersTransactions() {
        assertThat(service.averagePerCustomer("A")).isEqualByComparingTo("15.00");
    }

    @Test
    void returnsZeroForCustomerWithoutTransactions() {
        repo.deleteAll();

        assertThat(service.averagePerCustomer("Z")).isEqualByComparingTo("0");
    }
}
