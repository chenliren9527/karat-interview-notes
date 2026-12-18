# Practice Problems

Real-world coding exercises. Each folder is a self-contained project with a small
service or library, tests and a README. Pick one folder and work inside it.

These are practice projects reconstructed from notes and the target role's
assessment description, **not official or confirmed exam questions**. The root
notes (Chinese) cover R1–R11 with longer walkthroughs; the runnable projects here
are the source of truth when code and prose differ.

R1–R11 are debugging/feature-gap exercises that start with a failing test.
**F1 and F2 are self-authored feature-extension exercises that start from a fully
green baseline**, so you can practise adding functionality without breaking
existing behaviour. Each project README states its task type. After the parent
exercise, five projects also contain **variant exercises (V1–V6)** for transfer
practice.

| # | Project | Type | Time | Stack | Notes |
|---|---|---|---|---|---|
| R1 | [r1-payments](r1-idempotency/README.md) | 修 bug · 幂等 | 30 min | Spring Boot · JPA · H2 | §2.6 |
| R2 | [r2-transactions](r2-transactions-average/README.md) | 修 bug · 聚合范围 | 30 min | Spring Boot · JPA · H2 | §2.7 |
| R3 | [r3-policies](r3-policy-list/README.md) | 修 bug · N+1 查询 | 30 min | Spring Boot · JPA · H2 | §2.8 |
| R4 | [r4-swipes](r4-badge-swipes/README.md) | 修 bug · 时间边界 | 30 min | Java · JUnit | §2.9 |
| R5 | [r5-access](r5-entry-exit/README.md) | 修 bug · 并发 | 30 min | Java · JUnit | §2.10 |
| R6 | [r6-cities](r6-city-autocomplete/README.md) | 修 bug · 缓存一致性 | 30 min | Java · JUnit | §2.11 |
| R7 | [r7-pricing](r7-pricing-retries/README.md) | 修 bug · 重试分类 | 30 min | Java · JUnit | §2.12 |
| R8 | [r8-policy-admin](r8-policy-admin/README.md) | 功能补齐 · 软删除/审计 | 30 min | Spring Boot · JPA · H2 | §2.13 |
| R9 | [r9-courses](r9-course-prerequisites/README.md) | 修 bug · 环检测 | 30 min | Java · JUnit | §2.14 |
| R10 | [r10-occupancy](r10-max-occupancy/README.md) | 修 bug · 排序/边界 | 30 min | Java · JUnit | §2.15 |
| R11 | [r11-file-dedup](r11-file-dedup/README.md) | 修 bug · 误判/哈希 | 30 min | Java · JUnit | §2.16 |
| F1 | [f1-payment-refunds](f1-payment-refunds/README.md) | **加功能 · 基线全绿** | 30 min | Java 17 · JUnit · AssertJ | §2.19 |
| F2 | [f2-catalog-search](f2-catalog-search/README.md) | **加功能 · 基线全绿** | 30 min | Java 17 · JUnit · AssertJ | §2.20 |

## Coding variant exercises

Self-authored GCB5 follow-ups, not original interview questions. Attempt them
after the parent exercise is green. Each variant spec is in its parent project
README; the root README has the reference implementation, full acceptance tests
and Chinese/English oral answers.

| Variant | Parent | Focus | Root answer |
|---|---|---|---|
| V1 | R2 | Only `COMPLETED` transactions; correct denominator and zero rule | §2.7 |
| V2 | R6 | Idempotent add, `removeCity`, multi-write cache invalidation | §2.11 |
| V3 | R7 | Retry exception matrix; only transient failures retried | §2.12 |
| V4 | F1 | Concurrent refunds: no over-refund, concurrent idempotent retry | §2.19 |
| V5 | F2 | Price-ascending keyset pagination with `(price, sku)` cursor (stretch) | §2.20 |
| V6 | R7 | Configurable `maxAttempts`, backward-compatible constructor, retry contract matrix | §2.12 |

## Run and verify

Run one with `mvn test` inside its folder. Java/Maven are the example stack, not
a requirement from the assessment; use the language you are strongest in when
practising for the real interview.

## Notes

The R1–R11 walkthroughs in the repository root follow the code in these projects:
the "before" snippets are the files you start with, and the "after" snippets are
the changes the tests expect. Complete reference implementations, acceptance tests
and explanations for F1 and F2 are embedded in root README §2.19–§2.20. Reference
solutions, full acceptance tests and oral answers for variants V1–V6 are in the
same answer sections as their parent exercises. Every R and F project README
points to its answer section in the root notes. If a note and a project ever
disagree, the project wins.

## 中文说明

每个目录是一道独立的练习：R1–R11 先 `mvn test` 看到失败的测试，再读代码定位、修改、跑绿；其中 R1–R7、R9–R11 为修 bug，R8 为在已有服务上补齐软删除与审计功能。F1（支付账本部分退款）与 F2（商品目录过滤与键集分页）是自编的功能扩展题，起点测试全绿，先为新功能写 failing test，再在保持旧行为的前提下实现。各项目 README 开头都标注了任务类型。**全部 Coding 题的参考答案已同步到根 README：R1–R11 见 §2.6–§2.16，F1/F2 的完整参考实现、验收测试与口述见 §2.19–§2.20。** V1–V6 是完成父题后的自编变形练习，题目和验收在父项目 README，完整参考实现、验收测试、边界与中英文口述在根 README 父题同节的 V 小节。所有项目均为练习，不代表正式考题；背景与解析见根目录 §2.x，冲突时以目录里的代码和测试为准。语言不限于 Java，选自己最熟练且允许的语言。
