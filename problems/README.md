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

Run one with `mvn test` inside its folder.

## Differences from the notes

- **R1**: the notes use `findByIdempotencyKey` and catch inside `@Transactional`;
  the project scopes the key by `tenant_id`, uses `TransactionTemplate` and maps
  `ConflictException` to 409.
- **R2**: the notes also cover pagination; the project only has the average bug.
- **R3**: the notes mention a `(tenant_id, created_at)` index; the project asserts
  the query count, the schema has no index.
- **R6**: the notes use a bounded Caffeine cache with TTL; the project is a plain
  `HashMap` cache so the invalidation bug is easy to reproduce.
- **R7**: the notes use Spring Retry + Resilience4j; the project is a hand-written
  retry loop so the "retry business errors" bug is visible.
- **R8**: the notes use `setDeletedBy` and `Audit.of(...)`; the project has
  `setDeletedAt` and an `AuditEntry(policyId, action, actor)` entity.

Anything that only exists in the notes is background; the runnable contract is
the README plus the tests inside each project.
