package com.example.pricing;

import java.math.BigDecimal;

public record Quote(String id, BigDecimal price) {
}
