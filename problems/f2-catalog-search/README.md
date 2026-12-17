# Product Catalog · Feature Extension F2

> **Self-authored feature-extension exercise (not an original interview question).**
> The starter code is healthy: adding products, looking them up and listing active products already work, and `mvn test` is green. Your job is to add a real API-shaped feature — filtered keyset pagination — without breaking existing behaviour.

> **参考答案（Reference answer）**：完整参考实现、实现要点、可直接运行的验收测试和 60 秒口述已同步到仓库根 README 的 [§2.20 功能扩展练习：F2](../../README.md#220--功能扩展练习f2-商品目录过滤与键集分页)。建议先独立完成并写出自己的测试，再对照答案。

Java 17 · JUnit 5 · AssertJ · integer cents (`long`)

## Why this exercise exists

The current assessment describes a Backend GCB5 role working on server-side logic, databases and APIs that serve data to clients, with attention to correctness, performance and scalability. Real-World Coding requires **debugging and adding functionality to an existing codebase**.

F1 practises business rules and idempotency in a payment ledger. F2 practises a different kind of feature work: extending an existing read path with **filters and cursor pagination** while preserving its contract and deterministic ordering.

## What already works

The API lives in `com.example.catalog.ProductCatalog`.

```java
ProductCatalog catalog = new ProductCatalog();
catalog.add(new Product("SKU-002", "Laptop", "electronics", 129_900, true));
catalog.add(new Product("SKU-001", "Mouse", "electronics", 2_500, true));
catalog.add(new Product("SKU-003", "Old mouse", "electronics", 1_000, false));

catalog.find("SKU-001");     // Optional containing Mouse
catalog.find("missing");    // Optional.empty()
catalog.listActive();       // [SKU-001 Mouse, SKU-002 Laptop], ascending SKU order
```

- `Product(sku, name, category, priceCents, active)` requires non-blank text fields and `priceCents >= 0`.
- `add(product)` rejects a duplicate SKU with `IllegalArgumentException` and leaves the original unchanged.
- `listActive()` returns only active products in ascending SKU order (natural `String` order). The list is unmodifiable.
- Inactive products stay in the catalog and can still be found by `find`, but they are hidden from `listActive()`.

## Your task

Implement the existing entry point in `ProductCatalog`:

```java
public CatalogPage search(String category, Long minPriceCents, Long maxPriceCents,
                          String afterSku, int limit)
```

The starter method throws `UnsupportedOperationException`. `CatalogPage` is already provided as `CatalogPage(List<Product> items, String nextCursor)`; its constructor stores an immutable copy of the items. This exercise uses an in-memory, single-threaded catalog. Thread safety, persistence and HTTP controllers are out of scope, though you should be able to explain how an index or database query would support this API at larger scale.

### Acceptance rules

1. **Validate the request.** Throw `IllegalArgumentException` for any of:
   - `category` is non-null but blank;
   - `minPriceCents` or `maxPriceCents` is non-null and negative;
   - both price bounds are present and `minPriceCents > maxPriceCents`;
   - `afterSku` is non-null but blank;
   - `limit < 1` or `limit > ProductCatalog.MAX_PAGE_SIZE` (100).

   `null` is the only "no filter / start from beginning" value. A failed call must not modify the catalog.
2. **Return active matching products only.** Inactive products are never included. Null optional arguments mean no restriction.
3. **Filter semantics.**
   - `category`: when non-null, match products whose category equals it ignoring case (`equalsIgnoreCase`); do not change the stored product's category.
   - `minPriceCents`: when non-null, include products with `priceCents >= minPriceCents`.
   - `maxPriceCents`: when non-null, include products with `priceCents <= maxPriceCents`.
   - All supplied filters combine with AND. Price bounds are inclusive. Zero is a valid price and bound.
4. **Ordering and cursor.** Consider all active products matching the filters, ordered by ascending `sku` using natural `String.compareTo` order. If `afterSku` is non-null, include only products whose `sku` is **strictly greater than** `afterSku`. The cursor is an exclusive lower bound; it does not have to correspond to a product that is still in the catalog. It is not a page number or an offset.
5. **Keyset page and next cursor.** Return at most `limit` products in ascending SKU order. Set `nextCursor` to the last returned item's `sku` **only when at least one more matching product exists after this page**. If there are no more matches — including when the result set is empty or the page consumes the remainder exactly — `nextCursor` must be `null`. Passing a previous non-null `nextCursor` as `afterSku` with the same filters must return the next disjoint page with no duplicates and no skipped matches.
6. **Immutable result.** `items` is unmodifiable. Calling `search` must not change the catalog or any existing `listActive()` behaviour.

The cursor is intentionally a plain SKU rather than Base64: focus on the keyset semantics and boundary cases, not token encoding.

## Build and test

```bash
mvn test
```

The baseline suite covers existing behaviour only and passes on the starter code. Add your own tests for the new search contract; they should fail before implementation and pass afterwards.

## Suggested 30-minute workflow

1. 3–5 min: read `ProductCatalog`, `Product`, `CatalogPage` and baseline tests; run `mvn test`.
2. 5 min: restate the acceptance rules and work out one example with inactive products, price bounds and two pages.
3. 5–10 min: write failing tests for filtering, cursor exclusion, exact-fit last page and invalid requests before changing production code.
4. 10–15 min: implement `search` with minimal private helpers; preserve existing public signatures and behaviour.
5. 3–5 min: run all tests and explain off-by-one/last-page handling, stable ordering and how you would index this in a database.

## Self-check cases to pin with tests

- Active SKUs `SKU-001`, `SKU-002`, `SKU-004`, `SKU-005` and one inactive `SKU-003`: search with `limit=2` returns `SKU-001`, `SKU-002` and cursor `SKU-002`; next call with that cursor returns `SKU-004`, `SKU-005` and `nextCursor == null`.
- Exactly two active matches with `limit=2` → both returned, `nextCursor == null` (do not return a cursor pointing to an empty page).
- `category="ELECTRONICS"` matches products stored with category `electronics`; category filter and inclusive min/max price filter combine with AND.
- `afterSku="SKU-003"` excludes `SKU-003` itself; even an unknown cursor `"SKU-003A"` acts as a pure lexicographic boundary.
- `limit=0`, `limit=101`, negative bounds, `min > max`, blank category or blank cursor → `IllegalArgumentException`, catalog unchanged.
- Returned page list is unmodifiable; existing active list still has exactly the same contents and order after search calls.

## 中文说明

**练习类型**：功能扩展（自编，不是原始面经题）。起始代码可正常工作，`mvn test` 全绿；只有 `ProductCatalog.search(...)` 尚未实现。本题对应 GCB5 后端岗位的 API、数据服务、性能与正确性要求，练习在已有读接口上增加**过滤 + 键集分页**，同时不破坏旧行为。

**参数约定**：`category`、`minPriceCents`、`maxPriceCents`、`afterSku` 用 `null` 表示不过滤/从头开始；`limit` 必须在 1–100。非空但空白的 category/afterSku、负价格边界、min > max、越界 limit 均抛 `IllegalArgumentException`，调用失败不能改状态。

**查询语义**：

- 只返回 `active == true` 的商品；分类比较忽略大小写，价格上下界均包含，所有条件取 AND。
- 按 `sku` 的自然字符串升序排序；`afterSku` 是排他的下界，只返回 `sku > afterSku` 的匹配项，游标不必仍存在于目录中。
- 最多返回 `limit` 条；**只有后面确实还有匹配项时**，`nextCursor` 才是本页最后一条的 `sku`，否则为 `null`（空结果、恰好取完最后一页都为 `null`）。把上一页游标原样传回应得到不重不漏的下一页。
- `items` 不可修改；不能改变 `listActive()` 的结果或目录内容。游标故意直接使用 SKU，不需要实现 Base64 编解码。

**不在范围**：数据库/HTTP、持久化、多线程并发；但应能口述在真实数据库中如何用复合索引与键集分页支撑该接口。建议先写 failing tests，再实现并跑全量回归。

## Variant exercise V5 — price ascending with composite cursor (stretch)

Self-authored GCB5 stretch variant, to attempt after the original F2 implementation. Full reference code, acceptance tests and oral answers: root README §2.20, **V5**.

Keep `search(...)` unchanged and add a second keyset query on `ProductCatalog`:

```java
public CatalogPage searchByPrice(String category, Long minPriceCents, Long maxPriceCents,
                                 String afterCursor, int limit)
```

Rules:

- Same validation and filtering as F2: only active products, optional category ignoring case, optional inclusive price bounds, `limit` from 1 through 100; invalid inputs throw `IllegalArgumentException`.
- Order by `priceCents` ascending, then by `sku` ascending as a deterministic tie-breaker (do not replace this with price only).
- `afterCursor == null` starts at the first match. A non-null cursor must be an opaque value previously returned as `nextCursor`; clients pass it back unchanged. Malformed, blank, negative-price or missing-SKU cursors are rejected with `IllegalArgumentException`.
- Continue strictly after the last returned `(priceCents, sku)` pair. Equal-price products may be split across pages, but no item may be duplicated or skipped.
- Return the same `CatalogPage` shape. `nextCursor` is non-null only when another match exists; return it as a composite value carrying both price and SKU. A page that exactly consumes the remainder returns `null`.
- Do not change existing `search(...)` or `listActive()` behaviour.

## 变体练习 V5（价格升序 + SKU 复合游标，选练）

保留 F2 原有 `search` 不变，新增 `searchByPrice(...)`，按 `priceCents` 升序、同价再按 `sku` 升序；过滤、校验和 active 规则同 F2。游标必须是包含 `(priceCents, sku)` 的不透明复合值，下一页严格从上一页最后的 `(price, sku)` 之后继续；同价商品跨页不能重复或遗漏，最后一页 `nextCursor == null`。完整参考实现、验收测试与口述见根 README §2.20 的 **V5**。本题是选练，时间不足只口述复合游标与数据库行值比较思路。
