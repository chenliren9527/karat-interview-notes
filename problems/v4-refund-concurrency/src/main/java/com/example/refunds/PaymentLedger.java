package com.example.refunds;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * In-memory payment ledger with merchant-level captured totals.
 *
 * <p>Recording payments, gross totals and read-side refund queries already work.
 * The refund write path is the feature you need to add.
 */
public final class PaymentLedger {

    private final Map<String, Payment> payments = new LinkedHashMap<>();
    private final Map<String, Refund> refunds = new LinkedHashMap<>();

    /**
     * Records a captured payment. Payment IDs are unique across the ledger.
     *
     * @throws IllegalArgumentException if the ID is already used
     */
    public void record(Payment payment) {
        Objects.requireNonNull(payment, "payment");
        if (payments.containsKey(payment.paymentId())) {
            throw new IllegalArgumentException("Payment already recorded: " + payment.paymentId());
        }
        payments.put(payment.paymentId(), payment);
    }

    /**
     * @throws NoSuchElementException if the payment does not exist
     */
    public Payment getPayment(String paymentId) {
        Objects.requireNonNull(paymentId, "paymentId");
        Payment payment = payments.get(paymentId);
        if (payment == null) {
            throw new NoSuchElementException("Unknown payment: " + paymentId);
        }
        return payment;
    }

    /**
     * Returns the refunds applied to a payment, in the order they were accepted.
     * The returned list is unmodifiable.
     *
     * @throws NoSuchElementException if the payment does not exist
     */
    public List<Refund> refundsFor(String paymentId) {
        getPayment(paymentId);
        return refunds.values().stream()
                .filter(refund -> refund.paymentId().equals(paymentId))
                .toList();
    }

    /**
     * @throws NoSuchElementException if the payment does not exist
     */
    public long refundedCentsFor(String paymentId) {
        long total = 0;
        for (Refund refund : refundsFor(paymentId)) {
            total = Math.addExact(total, refund.amountCents());
        }
        return total;
    }

    /**
     * Gross captured amount for a merchant, before refunds.
     * Unknown merchants have a total of zero.
     */
    public long capturedCentsFor(String merchantId) {
        Objects.requireNonNull(merchantId, "merchantId");
        long total = 0;
        for (Payment payment : payments.values()) {
            if (payment.merchantId().equals(merchantId)) {
                total = Math.addExact(total, payment.capturedCents());
            }
        }
        return total;
    }

    /**
     * Captured amount minus refunds for all payments belonging to a merchant.
     * Unknown merchants have a net total of zero.
     */
    public long netCapturedCentsFor(String merchantId) {
        long gross = capturedCentsFor(merchantId);
        long refunded = 0;
        for (Refund refund : refunds.values()) {
            if (getPayment(refund.paymentId()).merchantId().equals(merchantId)) {
                refunded = Math.addExact(refunded, refund.amountCents());
            }
        }
        return Math.subtractExact(gross, refunded);
    }

    public Refund refund(String refundId, String paymentId, long amountCents) {
        if (refundId == null || refundId.isBlank()) {
            throw new IllegalArgumentException("refundId is required");
        }
        if (paymentId == null || paymentId.isBlank()) {
            throw new IllegalArgumentException("paymentId is required");
        }
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents must be positive");
        }

        Refund existing = refunds.get(refundId);
        if (existing != null) {
            if (existing.paymentId().equals(paymentId) && existing.amountCents() == amountCents) {
                return existing;
            }
            throw new IllegalStateException("Refund ID already used with a different payload: " + refundId);
        }

        Payment payment = getPayment(paymentId);
        long alreadyRefunded = refundedCentsFor(paymentId);
        long remaining = Math.subtractExact(payment.capturedCents(), alreadyRefunded);
        if (amountCents > remaining) {
            throw new IllegalArgumentException("Refund exceeds remaining refundable amount");
        }

        Refund refund = new Refund(refundId, paymentId, amountCents);
        refunds.put(refundId, refund);
        return refund;
    }
}
