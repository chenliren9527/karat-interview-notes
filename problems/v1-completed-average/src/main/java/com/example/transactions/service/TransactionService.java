package com.example.transactions.service;

import com.example.transactions.domain.Transaction;
import com.example.transactions.repo.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<Transaction> list() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public BigDecimal averagePerCustomer(String customerId) {
        List<Transaction> list = repo.findByCustomerId(customerId);
        if (list.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal sum = list.stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(list.size()), 2, RoundingMode.HALF_UP);
    }
}
