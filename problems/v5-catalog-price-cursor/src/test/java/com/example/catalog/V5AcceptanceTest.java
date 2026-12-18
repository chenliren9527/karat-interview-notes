package com.example.catalog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V5AcceptanceTest {

    private ProductCatalog catalog;

    @BeforeEach
    void setUp() {
        catalog = new ProductCatalog();
        // Insertion order is deliberately unrelated to (price, SKU) order.
        catalog.add(new Product("SKU-105", "Lamp", "office", 500, true));
        catalog.add(new Product("SKU-103", "Pen", "office", 250, true));
        catalog.add(new Product("SKU-000", "Retired", "office", 1, false));
        catalog.add(new Product("SKU-106", "Sticker", "office", 250, true));
        catalog.add(new Product("SKU-102", "Mouse", "electronics", 500, true));
        catalog.add(new Product("SKU-104", "Monitor", "electronics", 900, true));
        catalog.add(new Product("SKU-101", "Notebook", "office", 500, true));
    }

    private static List<String> skus(CatalogPage page) {
        return page.items().stream().map(Product::sku).toList();
    }

    @Test
    void walksAllPagesByPriceThenSkuWithoutDuplicatesOrGaps() {
        List<String> visited = new ArrayList<>();
        String cursor = null;
        do {
            CatalogPage page = catalog.searchByPrice(null, null, null, cursor, 2);
            page.items().forEach(product -> visited.add(product.sku()));
            cursor = page.nextCursor();
        } while (cursor != null);

        assertThat(visited).containsExactly(
                "SKU-103", "SKU-106",   // 250 cents, SKU ascending
                "SKU-101", "SKU-102",   // 500 cents: split across pages below too
                "SKU-105", "SKU-104");  // SKU-105 shares 500 with the previous page
    }

    @Test
    void equalPriceTieContinuesAcrossPageBoundary() {
        CatalogPage first = catalog.searchByPrice(null, 500L, 500L, null, 2);
        assertThat(skus(first)).containsExactly("SKU-101", "SKU-102");
        assertThat(first.nextCursor()).isNotBlank();

        CatalogPage second = catalog.searchByPrice(null, 500L, 500L, first.nextCursor(), 2);
        assertThat(skus(second)).containsExactly("SKU-105");
        assertThat(second.nextCursor()).isNull();
    }

    @Test
    void filtersAndActiveFlagApplyBeforeCompositePagination() {
        CatalogPage page = catalog.searchByPrice("OFFICE", 250L, 500L, null, 10);
        assertThat(skus(page)).containsExactly("SKU-103", "SKU-106", "SKU-101", "SKU-105");
        assertThat(page.nextCursor()).isNull();

        CatalogPage exactFit = catalog.searchByPrice("office", 500L, 500L, null, 2);
        assertThat(skus(exactFit)).containsExactly("SKU-101", "SKU-105");
        assertThat(exactFit.nextCursor()).isNull();

        CatalogPage electronics = catalog.searchByPrice("ELECTRONICS", null, null, null, 10);
        assertThat(skus(electronics)).containsExactly("SKU-102", "SKU-104");
    }

    @Test
    void compositeCursorRoundTripsWhenSkuContainsColon() {
        ProductCatalog local = new ProductCatalog();
        local.add(new Product("A:2", "Alpha two", "special", 100, true));
        local.add(new Product("A:3", "Alpha three", "special", 100, true));
        local.add(new Product("A:1", "Alpha one", "special", 100, true));

        CatalogPage first = local.searchByPrice("SPECIAL", null, null, null, 2);
        assertThat(skus(first)).containsExactly("A:1", "A:2");
        assertThat(first.nextCursor()).isNotBlank();

        CatalogPage second = local.searchByPrice("special", null, null, first.nextCursor(), 2);
        assertThat(skus(second)).containsExactly("A:3");
        assertThat(second.nextCursor()).isNull();
    }

    @Test
    void rejectsMalformedCursorsAndInvalidParameters() {
        for (String cursor : List.of(" ", "500", ":SKU-101", "500:", "500: ", "abc:SKU-101", "-1:SKU-101", " 500:SKU-101")) {
            assertThatThrownBy(() -> catalog.searchByPrice(null, null, null, cursor, 10))
                    .as("cursor=%s", cursor)
                    .isInstanceOf(IllegalArgumentException.class);
        }
        assertThatThrownBy(() -> catalog.searchByPrice(" ", null, null, null, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, -1L, null, null, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, null, -1L, null, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, 101L, 100L, null, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, null, null, null, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, null, null, null, 101)).isInstanceOf(IllegalArgumentException.class);
        assertThat(catalog.listActive()).hasSize(6);
    }
}
