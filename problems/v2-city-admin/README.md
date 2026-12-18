# City Autocomplete Admin · Variant V2 (standalone runnable)

> **Self-authored GCB5 variant, not an original interview question.** The original R6 cache-invalidation fix is already applied and `CityAutocompleteTest` is green. `removeCity` is a compile-ready stub; the new `V2AcceptanceTest` tests fail until the variant is implemented.

Java 17 · JUnit 5 · AssertJ · Maven

## Your task

Extend `CityAutocomplete` while preserving the original `search` and `addCity` signatures and existing behaviour:

- Repeated `addCity` of the same city must not create duplicate search results.
- Implement `public boolean removeCity(String city)`: return `true` when an existing city was removed, `false` when absent.
- Adds, duplicates, removals and re-adding must be visible immediately even when a related prefix was already cached.
- `addCity` / `removeCity` with `null` or blank input throw `IllegalArgumentException` without changing state.
- Search results stay in stable insertion order for equal prefixes, remain unmodifiable, and matching stays prefix-based and case-sensitive.

Run `mvn test` to see the failing `V2AcceptanceTest`; keep original `CityAutocompleteTest` green. This variant is single-threaded for functional correctness; explain concurrency protection as a follow-up.

## Reference answer and oral practice

Complete `CityAutocomplete` reference implementation, complete acceptance tests, trade-offs and Chinese/English oral answers: root README **§2.11, V2**. Recommended oral time: 60 seconds. Also the second stage of mock M2 in root README §4.1–§4.2.

## 中文说明

本项目已包含 R6 的写后失效缓存修复，起始原测试全绿。重复 `addCity` 当前会产生重复结果，`removeCity` 是编译占位会抛 `UnsupportedOperationException`。请实现幂等新增、删除、删后重加、非法输入校验和立即缓存失效，保持返回列表不可变。运行 `mvn test` 可直接做题；完整参考实现、验收测试、边界与中英文口述在根 README §2.11 的 V2。
