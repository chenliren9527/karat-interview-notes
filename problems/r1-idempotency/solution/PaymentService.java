package com.example.payments.service;

import com.example.payments.domain.Payment;
import com.example.payments.domain.PaymentStatus;
import com.example.payments.repo.PaymentRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;

@Service
public class PaymentService {

    private final PaymentRepository repo;
    private final TransactionTemplate tx;

    public PaymentService(PaymentRepository repo, PlatformTransactionManager tm) {
        this.repo = repo;
        this.tx = new TransactionTemplate(tm);
    }

    // 注意：charge 本身不加 @Transactional。
    // 唯一键冲突后必须在一个「新事务」里回查；
    // 如果整个方法在一个事务里，catch 到异常时事务已经被标记 rollback-only。
    public Payment charge(String tenantId, String orderId,
                          String idempotencyKey, BigDecimal amount) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key is required");
        }

        Payment existing = repo.findByTenantIdAndIdempotencyKey(tenantId, idempotencyKey)
                .orElse(null);
        if (existing != null) {
            return sameOrConflict(existing, amount);
        }

        try {
            return tx.execute(status -> repo.saveAndFlush(new Payment(
                    tenantId, orderId, idempotencyKey, amount, PaymentStatus.PENDING)));
        } catch (DataIntegrityViolationException e) {
            // 另一个并发请求先插入了：新事务里回查
            Payment p = repo.findByTenantIdAndIdempotencyKey(tenantId, idempotencyKey)
                    .orElseThrow();
            return sameOrConflict(p, amount);
        }
    }

    private Payment sameOrConflict(Payment p, BigDecimal amount) {
        if (p.getAmount().compareTo(amount) != 0) {
            throw new ConflictException("Idempotency-Key reused with a different amount");
        }
        return p;
    }
}
