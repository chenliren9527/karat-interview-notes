# Product Catalog

In-memory product catalog for a storefront read path.
Java 17 · JUnit 5 · AssertJ · integer cents (`long`) · single-threaded.

## Current API

`Product(sku, name, category, priceCents, active)` is stored in `ProductCatalog`. Existing Javadoc and tests define field validation, duplicate-SKU handling, `find` and `listActive`; active listings are immutable and ordered by SKU.

## Feature request

The storefront needs filtered, cursor-based browsing. Implement:

```java
public CatalogPage search(String category, Long minPriceCents, Long maxPriceCents,
                          String afterSku, int limit)
```

Return active products only. Null optional filters mean no restriction; a non-null category matches ignoring case, and price bounds are inclusive. Results are ordered by natural SKU order and start strictly after `afterSku` when supplied. `limit` accepts 1 through `ProductCatalog.MAX_PAGE_SIZE`. Reject malformed filters, cursors or limits without changing the catalog.

`CatalogPage` already stores an immutable item list. Return at most `limit` products; `nextCursor` is the last returned SKU only when another matching product exists, otherwise `null`. Passing a returned cursor back with the same filters must produce a disjoint next page with no gaps. The cursor is a plain SKU, not Base64 or an offset. Keep `listActive()` and all existing behavior compatible.

Persistence, HTTP and thread safety are out of scope.

## Build and test

```bash
mvn test
```
