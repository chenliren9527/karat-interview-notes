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

    /**
     * Returns a filtered page of active products using keyset pagination.
     *
     * <p>This is the feature to implement. See this project's README for the
     * exact filter, ordering, cursor and validation rules.
     *
     * @param category      optional category filter; null means all categories
     * @param minPriceCents optional inclusive minimum price; null means no minimum
     * @param maxPriceCents optional inclusive maximum price; null means no maximum
     * @param afterSku      optional exclusive SKU lower bound; null starts from the first SKU
     * @param limit         page size, from 1 through {@link #MAX_PAGE_SIZE} inclusive
     * @throws UnsupportedOperationException until the feature is implemented
     */
    public CatalogPage search(String category, Long minPriceCents, Long maxPriceCents,
                              String afterSku, int limit) {
        throw new UnsupportedOperationException("Filtered catalog search is not implemented yet");
    }
}
