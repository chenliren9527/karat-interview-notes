package com.example.catalog;

/**
 * A sellable product. Prices are integer cents; SKU comparison is lexicographic.
 */
public record Product(String sku, String name, String category, long priceCents, boolean active) {

    public Product {
        requireText(sku, "sku");
        requireText(name, "name");
        requireText(category, "category");
        if (priceCents < 0) {
            throw new IllegalArgumentException("priceCents must not be negative");
        }
    }

    private static void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }
}
