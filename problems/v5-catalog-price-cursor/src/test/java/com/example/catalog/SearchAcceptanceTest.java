package com.example.catalog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SearchAcceptanceTest {

    private ProductCatalog catalog;
    private Product sku1;
    private Product sku2;
    private Product sku4;
    private Product sku5;

    @BeforeEach
    void setUp() {
        catalog = new ProductCatalog();
        sku1 = new Product("SKU-001", "Mouse", "Electronics", 2_500, true);
        sku2 = new Product("SKU-002", "Laptop", "electronics", 129_900, true);
        Product inactive = new Product("SKU-003", "Old mouse", "electronics", 1_000, false);
        sku4 = new Product("SKU-004", "Desk", "office", 49_900, true);
        sku5 = new Product("SKU-005", "Pen", "office", 500, true);
        catalog.add(sku5);
        catalog.add(sku2);
        catalog.add(inactive);
        catalog.add(sku1);
        catalog.add(sku4);
    }

    @Test
    void walksAllPagesWithoutDuplicatesOrGaps() {
        CatalogPage first = catalog.search(null, null, null, null, 2);
        assertThat(first.items()).containsExactly(sku1, sku2);
        assertThat(first.nextCursor()).isEqualTo("SKU-002");

        CatalogPage second = catalog.search(null, null, null, first.nextCursor(), 2);
        assertThat(second.items()).containsExactly(sku4, sku5);
        assertThat(second.nextCursor()).isNull();

        List<String> visited = new ArrayList<>();
        String cursor = null;
        do {
            CatalogPage page = catalog.search(null, null, null, cursor, 2);
            page.items().forEach(product -> visited.add(product.sku()));
            cursor = page.nextCursor();
        } while (cursor != null);
        assertThat(visited).containsExactly("SKU-001", "SKU-002", "SKU-004", "SKU-005");
    }

    @Test
    void exactFitLastPageDoesNotReturnCursorAndEmptyResultIsEmpty() {
        CatalogPage page = catalog.search("office", null, null, null, 2);
        assertThat(page.items()).containsExactly(sku4, sku5);
        assertThat(page.nextCursor()).isNull();

        CatalogPage empty = catalog.search(null, null, null, "SKU-999", 10);
        assertThat(empty.items()).isEmpty();
        assertThat(empty.nextCursor()).isNull();

        CatalogPage emptyFiltered = catalog.search("missing", null, null, null, 1);
        assertThat(emptyFiltered.items()).isEmpty();
        assertThat(emptyFiltered.nextCursor()).isNull();
    }

    @Test
    void combinesCategoryAndInclusivePriceFiltersCaseInsensitively() {
        CatalogPage electronics = catalog.search("ELECTRONICS", null, null, null, 10);
        assertThat(electronics.items()).containsExactly(sku1, sku2);

        CatalogPage officeUnderOrEqualDesk = catalog.search("OFFICE", 500L, 49_900L, null, 10);
        assertThat(officeUnderOrEqualDesk.items()).containsExactly(sku4, sku5);

        CatalogPage officeMiddle = catalog.search("office", 501L, 49_899L, null, 10);
        assertThat(officeMiddle.items()).isEmpty();

        CatalogPage exactElectronics = catalog.search("electronics", 2_500L, 2_500L, null, 10);
        assertThat(exactElectronics.items()).containsExactly(sku1);
    }

    @Test
    void afterSkuIsExclusiveAndNeedNotExist() {
        assertThat(catalog.search(null, null, null, "SKU-002", 10).items()).containsExactly(sku4, sku5);
        assertThat(catalog.search(null, null, null, "SKU-003", 10).items()).containsExactly(sku4, sku5);
        assertThat(catalog.search(null, null, null, "SKU-003A", 10).items()).containsExactly(sku4, sku5);
        assertThat(catalog.search(null, null, null, "SKU-0019", 10).items()).containsExactly(sku2, sku4, sku5);
        assertThat(catalog.search(null, null, null, "SKU-000", 1).nextCursor()).isEqualTo("SKU-001");
    }

    @Test
    void filtersAndCursorCombineWithLookaheadOnlyForMoreMatches() {
        CatalogPage first = catalog.search("electronics", 1_000L, null, null, 1);
        assertThat(first.items()).containsExactly(sku1);
        assertThat(first.nextCursor()).isEqualTo("SKU-001");

        CatalogPage second = catalog.search("electronics", 1_000L, null, first.nextCursor(), 1);
        assertThat(second.items()).containsExactly(sku2);
        assertThat(second.nextCursor()).isNull();

        CatalogPage officeFirst = catalog.search("office", null, null, "SKU-004", 1);
        assertThat(officeFirst.items()).containsExactly(sku5);
        assertThat(officeFirst.nextCursor()).isNull();
    }

    @Test
    void rejectsInvalidInputs() {
        assertThatThrownBy(() -> catalog.search(" ", null, null, null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, -1L, null, null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, -1L, null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, 100L, 99L, null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, null, " ", 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, null, null, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, null, null, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, null, null, 101)).isInstanceOf(IllegalArgumentException.class);
        assertThat(catalog.listActive()).containsExactly(sku1, sku2, sku4, sku5);
    }

    @Test
    void acceptsBoundaryLimitZeroPriceAndDefensiveCopies() {
        Product free = new Product("SKU-000", "Free sample", "promo", 0, true);
        Product next = new Product("SKU-006", "Demo", "promo", 100, true);
        catalog.add(free);
        catalog.add(next);

        CatalogPage page = catalog.search(null, 0L, 0L, null, 100);
        assertThat(page.items()).containsExactly(free);
        assertThat(page.nextCursor()).isNull();
        assertThatThrownBy(() -> page.items().add(free)).isInstanceOf(UnsupportedOperationException.class);

        CatalogPage boundary = catalog.search(null, null, null, null, 100);
        assertThat(boundary.items()).hasSize(6);
        assertThat(boundary.nextCursor()).isNull();

        CatalogPage afterBoundary = catalog.search(null, null, null, "SKU-001", 100);
        assertThat(afterBoundary.items()).extracting(Product::sku)
                .containsExactly("SKU-002", "SKU-004", "SKU-005", "SKU-006");
        assertThat(catalog.listActive()).containsExactly(free, sku1, sku2, sku4, sku5, next);
        assertThat(catalog.find("SKU-003")).isPresent();
    }
}
