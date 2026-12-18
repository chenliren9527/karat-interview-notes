package com.example.refunds;

/**
 * A captured payment. Amounts are stored as integer cents to avoid rounding errors.
 */
public record Payment(String paymentId, String merchantId, long capturedCents) {

    public Payment {
        requireText(paymentId, "paymentId");
        requireText(merchantId, "merchantId");
        if (capturedCents <= 0) {
            throw new IllegalArgumentException("capturedCents must be positive");
        }
    }

    private static void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }
}
