package com.example.catalog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Existing behaviour that must stay green before and after adding search.
 */
class ProductCatalogTest {

    private ProductCatalog catalog;

    @BeforeEach
    void setUp() {
        catalog = new ProductCatalog();
    }

    @Test
    void addsAndFindsAProductBySku() {
        Product laptop = new Product("SKU-002", "Laptop", "electronics", 129_900, true);

        catalog.add(laptop);

        assertThat(catalog.find("SKU-002")).contains(laptop);
        assertThat(catalog.find("missing")).isEmpty();
    }

    @Test
    void rejectsDuplicateSkuWithoutChangingExistingProduct() {
        Product original = new Product("SKU-001", "Mouse", "electronics", 2_500, true);
        catalog.add(original);

        assertThatThrownBy(() -> catalog.add(new Product("SKU-001", "Other mouse", "electronics", 1, true)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("SKU-001");

        assertThat(catalog.find("SKU-001")).contains(original);
        assertThat(catalog.listActive()).containsExactly(original);
    }

    @Test
    void productFieldsAreValidated() {
        assertThatThrownBy(() -> new Product(" ", "Mouse", "electronics", 100, true))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Product("SKU-001", null, "electronics", 100, true))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Product("SKU-001", "Mouse", "", 100, true))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Product("SKU-001", "Mouse", "electronics", -1, true))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void listActiveReturnsOnlyActiveProductsSortedBySku() {
        Product cable = new Product("SKU-003", "Cable", "accessories", 500, true);
        Product mouse = new Product("SKU-001", "Mouse", "electronics", 2_500, true);
        Product inactive = new Product("SKU-002", "Old mouse", "electronics", 1_000, false);
        Product keyboard = new Product("SKU-004", "Keyboard", "electronics", 5_000, true);

        catalog.add(cable);
        catalog.add(inactive);
        catalog.add(keyboard);
        catalog.add(mouse);

        assertThat(catalog.listActive()).containsExactly(mouse, cable, keyboard);
        assertThat(catalog.find(inactive.sku())).contains(inactive);
    }

    @Test
    void listActiveIsUnmodifiable() {
        Product product = new Product("SKU-001", "Mouse", "electronics", 2_500, true);
        catalog.add(product);

        List<Product> active = catalog.listActive();

        assertThatThrownBy(() -> active.add(product)).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void emptyCatalogHasNoActiveProducts() {
        assertThat(catalog.listActive()).isEmpty();
        assertThat(catalog.find("anything")).isEmpty();
    }
}
