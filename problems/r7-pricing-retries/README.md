# Quote Service

> **练习类型：修 bug · 重试分类。** 对应当前 GCB5 口径中的 *debugging*：修复已有报价客户端对业务异常错误重试的问题。起始测试有预期失败项。

Fetches quotes from the pricing dependency. Network hiccups are common, so
transient failures should be retried up to three attempts in total; non-transient
failures should fail fast.

## Build and test

```bash
mvn test
```

## Behaviour

- `QuoteService.fetchQuote(id)` calls `PricingClient` and returns the quote.
- `TransientException` — the dependency timed out or replied 5xx.
- `BusinessException` — the request itself is invalid (unknown product, bad
  parameters). Retrying will not help.

## Layout

```
src/main/java/com/example/pricing/
├── Quote.java
├── PricingClient.java
├── BusinessException.java
├── TransientException.java
└── QuoteService.java
```

Background and a longer walkthrough: [main notes](../../README.md) §2.12.

## 中文说明

**题意**：报价服务对下游失败做重试。

**要求**：只重试瞬态失败（超时/网络）；业务错误（如 400）不重试，直接抛。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- a non-transient checked `Exception` (for example `new IOException("bad payload")`) → wrapped in `IllegalStateException` and thrown immediately; only one client call. (Existing tests already cover `BusinessException` and transient retries; the starter also retries other exceptions, so this regression catches the overly broad retry.)

## Variant exercise V3 — exception classification matrix

Self-authored GCB5 validation variant, to attempt after the corrected R7 implementation. Full acceptance test file and oral answers: root README §2.12, **V3**.

Prove the retry contract under every failure shape:

- Persistent `TransientException`: exactly three total calls, then the original transient failure type is thrown.
- Transient failures on the first two attempts followed by success on the third: three calls and the quote is returned.
- `BusinessException`: one call, rethrown immediately.
- Non-transient checked `Exception` such as `IOException`: one call, immediately wrapped in `IllegalStateException` with the original cause; never retried.
- The count is **three attempts in total**, not an initial call plus three retries.

## 变体练习 V3（异常分类矩阵）

完成 R7 的正确重试分类后，用测试覆盖四种情况：持续瞬态失败恰好调用 3 次并保留原异常类型；前两次瞬态失败、第三次成功返回报价；业务异常直接抛出且只调用一次；`IOException` 等非瞬态受检异常只调用一次并立即包装为带 cause 的 `IllegalStateException`。注意是“最多尝试 3 次（含首次）”。完整测试与中英文口述见根 README §2.12 的 **V3**。

## Variant exercise V6 — configurable retry attempts

Self-authored GCB5 feature extension, used as the second stage of mock M3. Full reference class, acceptance tests, call-count matrix and oral answers: root README §2.12, **V6**.

After R7's exception classification and V3's matrix are correct, make the attempt budget configurable without breaking compatible callers:

- Add `public QuoteService(PricingClient client, int maxAttempts)`.
- `maxAttempts` must be at least 1; otherwise throw `IllegalArgumentException` from the constructor.
- Keep `public QuoteService(PricingClient client)` working and defaulting to 3 total attempts.
- Only `TransientException` is retried. A persistent transient failure makes exactly `maxAttempts` total calls and still propagates the original exception type.
- `BusinessException` and other non-transient exceptions are still attempted only once regardless of `maxAttempts`; non-transient checked exceptions are wrapped immediately in `IllegalStateException` with their cause.
- Recovery within the configured budget returns the quote; no extra call is made after success.
- Existing R7 and V3 tests must stay green. Add tests for invalid limits, default behaviour, `maxAttempts` values 1/3/5, recovery on the final allowed attempt, and non-retryable failures under a large budget.

## 变体练习 V6（可配置重试次数）

在 R7 修复与 V3 异常矩阵通过后，把尝试上限做成可配置：新增 `QuoteService(PricingClient client, int maxAttempts)`，`maxAttempts >= 1` 否则构造器抛 `IllegalArgumentException`；旧的单参数构造器继续可用并默认 3 次；只重试 `TransientException`，持续瞬态失败恰好调用 `maxAttempts` 次，业务异常和其他非瞬态异常仍只调用 1 次，非瞬态受检异常立即包装为带 cause 的 `IllegalStateException`；成功立即返回不额外调用。保留旧测试，并覆盖非法配置、默认值、1/3/5 次、最后一次尝试恢复及大预算下的不可重试异常。完整参考实现、验收测试、调用次数矩阵和中英文口述见根 README §2.12 的 **V6**。
