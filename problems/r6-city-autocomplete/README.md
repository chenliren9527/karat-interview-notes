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
