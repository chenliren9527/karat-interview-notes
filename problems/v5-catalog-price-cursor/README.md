# Product Catalog · Variant V5 price-sorted composite cursor (standalone runnable)

> **Self-authored GCB5 stretch variant, not an original interview question.** Original F2 `search` is already implemented; `ProductCatalogTest` and `SearchAcceptanceTest` are green baseline. `searchByPrice` is a compile-ready stub throwing `UnsupportedOperationException`, so the five new `V5AcceptanceTest` tests fail until implemented.

Java 17 · JUnit 5 · AssertJ · Maven

## Your task

Implement `ProductCatalog.searchByPrice(String category, Long minPriceCents, Long maxPriceCents, String afterCursor, int limit)` without changing existing `search` or `listActive`:

- Same validation/filtering as F2: only active products; optional category ignoring case; inclusive optional price bounds; `limit` 1 through `MAX_PAGE_SIZE` (100); invalid input throws `IllegalArgumentException` without mutation.
- Sort by `priceCents` ascending, then `sku` ascending as deterministic tie-breaker.
- `afterCursor == null` starts at the first match. Otherwise it is an opaque cursor previously returned by `nextCursor`; pass it back unchanged and continue strictly after the last returned `(priceCents, sku)` pair.
- Equal-price products may cross a page boundary but must never be duplicated or skipped. A malformed/blank/negative-price/empty-SKU cursor throws `IllegalArgumentException`.
- `nextCursor` is non-null only if another match exists; it must encode both price and SKU. Exact-fit last page and empty tail return `null`.

Run `mvn test`: existing tests are green baseline, `V5AcceptanceTest` is the target. This is a stretch task; for one-week prep, a whiteboard explanation of the composite cursor is sufficient if time is short.

## Reference answer and oral practice

Complete reference methods, full acceptance tests, cursor format/trade-offs, database `(price_cents, sku)` row-value connection and Chinese/English oral answers: root README **§2.20, V5**. Recommended oral time: 60 seconds.

## 中文说明

起始 `ProductCatalog` 已实现原有 F2 `search`，既有测试全绿；新 `searchByPrice` 是占位方法。请实现价格升序、同价按 SKU 升序的键集分页，游标必须同时携带 `(priceCents, sku)` 的严格后继位置，正确处理分类/价格过滤、`limit` 校验、同价跨页、最后一页 null 和畸形游标。测试不依赖游标内部编码，只把它当不透明值往返。运行 `mvn test` 可直接做题；完整实现、边界、数据库类比和中英文口述见根 README §2.20 的 V5。
