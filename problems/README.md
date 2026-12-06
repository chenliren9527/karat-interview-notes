# Practice Problems

Real-world coding exercises. Each folder is a self-contained project with a small
service, some tests and a README. Pick one folder and work inside it.

The notes in the repository root (Chinese) cover the same cases with a longer
walkthrough; the code there is illustrative and does not always match the runnable
projects here. Where they differ, the project is the source of truth.

| # | Project | Time | Stack | Notes section |
|---|---|---|---|---|
| 1 | [r1-payments](r1-idempotency/README.md) | 30 min | Spring Boot · JPA · H2 | §2.6 |
| 2 | [r2-transactions](r2-transactions-average/README.md) | 30 min | Spring Boot · JPA · H2 | §2.7 |
| 3 | [r3-policies](r3-policy-list/README.md) | 30 min | Spring Boot · JPA · H2 | §2.8 |
| 4 | [r4-swipes](r4-badge-swipes/README.md) | 30 min | Java · JUnit | §2.9 |
| 5 | [r5-access](r5-entry-exit/README.md) | 30 min | Java · JUnit | §2.10 |
| 6 | [r6-cities](r6-city-autocomplete/README.md) | 30 min | Java · JUnit | §2.11 |
| 7 | [r7-pricing](r7-pricing-retries/README.md) | 30 min | Java · JUnit | §2.12 |
| 8 | [r8-policy-admin](r8-policy-admin/README.md) | 30 min | Spring Boot · JPA · H2 | §2.13 |
| 9 | [r9-courses](r9-course-prerequisites/README.md) | 30 min | Java · JUnit | §2.14 |
| 10 | [r10-occupancy](r10-max-occupancy/README.md) | 30 min | Java · JUnit | §2.15 |
| 11 | [r11-file-dedup](r11-file-dedup/README.md) | 30 min | Java · JUnit | §2.16 |

Run one with `mvn test` inside its folder.

## Notes

The walkthroughs in the repository root now match the code in these projects: the
"before" snippets are the files you start with, and the "after" snippets are the
changes the tests expect. If a note and a project ever disagree, the project wins.

## 中文说明

每个目录是一道独立的练习题：先 `mvn test` 看红的那条测试，再读代码定位、修改、跑绿。
题目背景与更长的解析见仓库根目录的笔记（对应的 §2.x 小节）；两者冲突时以目录里的代码和测试为准。
