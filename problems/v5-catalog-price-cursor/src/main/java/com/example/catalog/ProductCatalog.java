package com.example.catalog;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * In-memory product catalog.
 *
 * <p>Adding products, looking them up and listing active products already work.
 * Filtered keyset pagination is the feature you need to add.
 */
public final class ProductCatalog {

    public static final int MAX_PAGE_SIZE = 100;

    private static final Comparator<Product> BY_SKU = Comparator.comparing(Product::sku);

    private final Map<String, Product> productsBySku = new LinkedHashMap<>();

    /**
     * Adds a product. SKUs are unique across the catalog.
     *
     * @throws IllegalArgumentException if the SKU is already used
     */
    public void add(Product product) {
        Objects.requireNonNull(product, "product");
        if (productsBySku.containsKey(product.sku())) {
            throw new IllegalArgumentException("Product already exists: " + product.sku());
        }
        productsBySku.put(product.sku(), product);
    }

    public Optional<Product> find(String sku) {
        Objects.requireNonNull(sku, "sku");
        return Optional.ofNullable(productsBySku.get(sku));
    }

    /**
     * Returns every active product ordered by ascending SKU.
     * The returned list is unmodifiable. Inactive products are hidden.
     */
    public List<Product> listActive() {
        return productsBySku.values().stream()
                .filter(Product::active)
                .sorted(BY_SKU)
                .toList();
    }

    public CatalogPage search(String category, Long minPriceCents, Long maxPriceCents,
                              String afterSku, int limit) {
        if (category != null && category.isBlank()) {
            throw new IllegalArgumentException("category must not be blank");
        }
        if (minPriceCents != null && minPriceCents < 0) {
            throw new IllegalArgumentException("minPriceCents must not be negative");
        }
        if (maxPriceCents != null && maxPriceCents < 0) {
            throw new IllegalArgumentException("maxPriceCents must not be negative");
        }
        if (minPriceCents != null && maxPriceCents != null && minPriceCents > maxPriceCents) {
            throw new IllegalArgumentException("minPriceCents must not exceed maxPriceCents");
        }
        if (afterSku != null && afterSku.isBlank()) {
            throw new IllegalArgumentException("afterSku must not be blank");
        }
        if (limit < 1 || limit > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("limit must be between 1 and " + MAX_PAGE_SIZE);
        }

        List<Product> candidates = productsBySku.values().stream()
                .filter(Product::active)
                .filter(product -> category == null || product.category().equalsIgnoreCase(category))
                .filter(product -> minPriceCents == null || product.priceCents() >= minPriceCents)
                .filter(product -> maxPriceCents == null || product.priceCents() <= maxPriceCents)
                .filter(product -> afterSku == null || product.sku().compareTo(afterSku) > 0)
                .sorted(BY_SKU)
                .limit((long) limit + 1)
                .toList();

        boolean hasMore = candidates.size() > limit;
        List<Product> items = hasMore ? candidates.subList(0, limit) : candidates;
        String nextCursor = hasMore ? items.get(items.size() - 1).sku() : null;
        return new CatalogPage(items, nextCursor);
    }

    public CatalogPage searchByPrice(String category, Long minPriceCents, Long maxPriceCents,
                                     String afterCursor, int limit) {
        throw new UnsupportedOperationException("Price-ordered search is not implemented yet");
    }
}
