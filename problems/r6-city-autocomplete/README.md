# City Autocomplete

> **练习类型：修 bug · 缓存一致性。** 对应当前 GCB5 口径中的 *debugging*：修复已有城市前缀搜索在数据变更后的缓存失效问题。起始测试有预期失败项。

Prefix search over the list of supported cities, with an in-memory cache in
front of the source list. Used by the address form.

## Build and test

```bash
mvn test
```

## Usage

```java
CityAutocomplete autocomplete = new CityAutocomplete();
autocomplete.addCity("Berlin");
autocomplete.search("Ber");   // ["Berlin"]
```

## Layout

```
src/main/java/com/example/cities/
└── CityAutocomplete.java
```

Background and a longer walkthrough: [main notes](../../README.md) §2.11.

## 中文说明

**题意**：城市前缀搜索带缓存。

**要求**：新增城市后必须立刻能搜到；不同前缀的缓存互不干扰。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- add `Paris`, call `search("Pa")` to warm the cache, then add `Palermo` and search `"Pa"` again → both `Paris` and `Palermo` are returned immediately. (The starter returns the stale cached `["Paris"]`; this uses a non-empty cached prefix, unlike the existing empty-prefix test.)

## Variant exercise V2 — remove cities and idempotent adds

Self-authored GCB5 variant, to attempt after the original R6 fix. Full reference code, acceptance tests and oral answers: root README §2.11, **V2**.

Extend the write side while keeping the original cache-invalidation fix:

- `addCity("Berlin")` called twice must not produce duplicate search results.
- Add `boolean removeCity(String city)`: return `true` when an existing city was removed, `false` when it was absent.
- Adds, duplicates, removals and re-adding must be reflected immediately even when related prefixes were already cached.
- `null` or blank inputs for `addCity` / `removeCity` throw `IllegalArgumentException` and do not mutate state.
- Search results stay unmodifiable and matching remains prefix-based and case-sensitive.
- This variant is single-threaded for functional correctness; explain how you would make cache invalidation safe under concurrency as a follow-up.

## 变体练习 V2（删除城市与幂等新增）

在 R6 原题修复后继续扩展写路径：重复 `addCity` 不产生重复结果；新增 `removeCity` 返回是否删除了已有城市；无论新增、重复新增、删除还是删后重加，相关前缀缓存都必须立即反映变化；`addCity`/`removeCity` 收到 null 或空白抛 `IllegalArgumentException` 且不改状态；返回列表仍不可变。完整答案、测试与口述见根 README §2.11 的 **V2**。
