package com.example.payments.repo;

import com.example.payments.domain.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByTenantIdAndIdempotencyKey(String tenantId, String idempotencyKey);
}
