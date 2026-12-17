package com.example.refunds;

/**
 * A refund already applied to a payment. Amounts are integer cents.
 */
public record Refund(String refundId, String paymentId, long amountCents) {

    public Refund {
        if (refundId == null || refundId.isBlank()) {
            throw new IllegalArgumentException("refundId is required");
        }
        if (paymentId == null || paymentId.isBlank()) {
            throw new IllegalArgumentException("paymentId is required");
        }
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents must be positive");
        }
    }
}
