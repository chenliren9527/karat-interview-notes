package com.example.catalog;

import java.util.List;

/**
 * One page of catalog results.
 *
 * @param items      immutable products in ascending SKU order
 * @param nextCursor SKU to pass as {@code afterSku} for the next page, or null on the last page
 */
public record CatalogPage(List<Product> items, String nextCursor) {

    public CatalogPage {
        items = List.copyOf(items);
    }
}
