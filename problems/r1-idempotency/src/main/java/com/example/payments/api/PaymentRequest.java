package com.example.payments.api;

import java.math.BigDecimal;

public record PaymentRequest(String orderId, BigDecimal amount) {
}
