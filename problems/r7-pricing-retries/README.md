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
