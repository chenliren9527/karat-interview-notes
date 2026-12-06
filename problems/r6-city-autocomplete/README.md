# City Autocomplete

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

- two different prefixes → no cross-talk between cached entries.
