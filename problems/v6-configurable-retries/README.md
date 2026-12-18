# Quote Service · Variant V6 configurable retries (standalone runnable)

> **Self-authored GCB5 feature-extension variant, not an original interview question.** This is the healthy fixed-3 retry baseline: original `QuoteServiceTest` and the V3 exception matrix (`V3BaselineAcceptanceTest`) are green. The two-argument constructor is a compile-ready stub throwing `UnsupportedOperationException`, so `V6AcceptanceTest` fails until implemented.

Java 17 · JUnit 5 · AssertJ · Maven

## Your task

Make total attempts configurable without breaking existing callers:

- Implement `public QuoteService(PricingClient client, int maxAttempts)`.
- `maxAttempts < 1` throws `IllegalArgumentException` from the constructor (do not silently default).
- Keep `public QuoteService(PricingClient client)` working and defaulting to **3 total attempts**.
- Only `TransientException` is retried. Persistent transient failure makes exactly `maxAttempts` total calls and propagates the last original `TransientException`.
- Success returns immediately with no extra call; transient failures on the first N−1 calls followed by success on call N return the quote.
- `BusinessException` is rethrown as the same instance after one call. Other non-transient checked exceptions such as `IOException` are immediately wrapped in `IllegalStateException("Non-retryable failure", cause)` after one call, regardless of how large `maxAttempts` is.
- Existing `QuoteServiceTest` and `V3BaselineAcceptanceTest` stay green. `V6AcceptanceTest` covers invalid limits, default, N=1/3/5, final-attempt recovery, immediate success and non-retryable failures under a large budget.

Run `mvn test` to see baseline green and `V6AcceptanceTest` red. This is the second stage of mock M3.

## Reference answer and oral practice

Complete `QuoteService` reference implementation, full acceptance tests, call-count matrix for N=1/3/5 and Chinese/English oral answers: root README **§2.12, V6**. Recommended oral time: 60 seconds. The mock review is root README §4.2 M3.

## 中文说明

起始代码是已修正异常分类的固定 3 次重试版本，原测试和 V3 异常矩阵均绿；新增二参构造器只是编译占位。请实现可配置 `maxAttempts`（必须 ≥1，否则构造器抛 `IllegalArgumentException`），保留旧单参数构造器默认 3 次；仅 `TransientException` 消耗尝试次数，持续瞬态失败恰好调用 N 次并保留原异常，业务和其他非瞬态异常始终只调用一次，非瞬态受检异常立即带 cause 包装。运行 `mvn test` 可直接做题；完整参考实现、调用次数矩阵、验收测试和中英文口述见根 README §2.12 的 V6。
