# Quote Service · Variant V3 exception matrix (standalone runnable)

> **Self-authored GCB5 validation variant, not an original interview question.** This is a partly fixed R7 baseline: business errors already rethrow, original `QuoteServiceTest` is green, but the broad `catch (Exception)` still retries a non-transient failure. `V3AcceptanceTest` exposes the remaining defect.

Java 17 · JUnit 5 · AssertJ · Maven

## Your task

Make `QuoteService.fetchQuote` satisfy the full exception matrix with at most **3 total attempts** (the first call counts as attempt 1):

- Persistent `TransientException`: exactly 3 calls, then propagate the original `TransientException`.
- Transient failures on attempts 1 and 2, success on attempt 3: 3 calls, return the quote.
- `BusinessException`: 1 call, rethrow the same instance immediately.
- Non-transient checked exception such as `IOException`: 1 call, immediately wrap in `IllegalStateException("Non-retryable failure", cause)`; never enter another attempt.

Run `mvn test`: original `QuoteServiceTest` is green baseline, `V3AcceptanceTest` currently fails on the non-transient checked-exception case. This variant is about the failure matrix and regression tests, not implementing timeouts or a circuit breaker.

## Reference answer and oral practice

Corrected reference class and complete acceptance tests: root README **§2.12 R7After + V3**. Chinese/English oral reasoning is under §2.12 V3. Recommended oral time: 60 seconds. V3 is the exception-contract validation used before M3's second stage V6.

## 中文说明

这是 R7 的“部分修复”起始代码：业务异常已直接抛、原测试全绿，但泛化的 `catch (Exception)` 仍会把 `IOException` 等非瞬态异常带进下一轮，所以 `V3AcceptanceTest` 的非瞬态用例失败。请修复为只有 `TransientException` 消耗尝试次数，总尝试最多 3 次（含首次），业务和其他异常始终只调用一次；非瞬态受检异常立即包装为带 cause 的 `IllegalStateException`。运行 `mvn test` 可直接做题，完整参考实现与中英文口述见根 README §2.12 的 V3。
