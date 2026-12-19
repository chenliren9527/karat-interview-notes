# Product Catalog

Java 17 · JUnit 5 · AssertJ · Maven.

`ProductCatalog` stores products in memory and currently supports adding/finding products, listing active products by SKU and filtered pagination with `search(category, minPriceCents, maxPriceCents, afterSku, limit)`.

## Price-ordered search requirement

Add:

```java
public CatalogPage searchByPrice(String category, Long minPriceCents, Long maxPriceCents,
                                 String afterCursor, int limit)
```

- Apply the same validation and filtering as `search`: active products only; optional category matches ignoring case; optional inclusive price bounds; `limit` from 1 through `ProductCatalog.MAX_PAGE_SIZE` (100); invalid input throws `IllegalArgumentException` without mutation.
- Sort by `priceCents` ascending, then by `sku` ascending as a deterministic tie-breaker.
- `afterCursor == null` starts at the first match. A non-null cursor is an opaque value previously returned as `nextCursor`; clients pass it back unchanged. Continue strictly after the last returned `(priceCents, sku)` pair. Equal-price products may cross a page boundary but must never be duplicated or skipped.
- Malformed, blank, negative-price or missing-SKU cursors are rejected with `IllegalArgumentException`.
- `nextCursor` is non-null only when another matching product exists and must encode both price and SKU. An exact-fit final page or empty tail returns `null`.
- The cursor format is an implementation detail; callers treat it as opaque.
- Do not change `search(...)` or `listActive()` behavior. Results remain immutable.

The catalog is in-memory and single-threaded.

## Build and test

```bash
mvn test
```
