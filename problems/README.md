# Backend Engineering Projects

Each directory is a self-contained Java/Maven project with production-style source, unit tests and a technical README. Work inside the project directory with the Java version and dependencies declared by its `pom.xml`.

| ID | Project | Stack | Domain |
|---|---|---|---|
| R1 | [Payments Service](r1-idempotency/README.md) | Spring Boot · JPA · H2 | Payment recording and retry safety |
| R2 | [Transactions Service](r2-transactions-average/README.md) | Spring Boot · JPA · H2 | Customer transaction reporting |
| R3 | [Policies Service](r3-policy-list/README.md) | Spring Boot · JPA · H2 | Tenant policy listing |
| R4 | [Badge Swipe Analyzer](r4-badge-swipes/README.md) | Java · JUnit | Time-window activity detection |
| R5 | [Entry / Exit Tracker](r5-entry-exit/README.md) | Java · JUnit | Office occupancy state |
| R6 | [City Autocomplete](r6-city-autocomplete/README.md) | Java · JUnit | Cached prefix search |
| R7 | [Quote Service](r7-pricing-retries/README.md) | Java · JUnit | Downstream quote retrieval |
| R8 | [Policy Admin Service](r8-policy-admin/README.md) | Spring Boot · JPA · H2 | Policy lifecycle and audit |
| R9 | [Course Planner](r9-course-prerequisites/README.md) | Java · JUnit | Prerequisite graph validation |
| R10 | [Office Occupancy](r10-max-occupancy/README.md) | Java · JUnit | Badge-event peak computation |
| R11 | [File Deduplication](r11-file-dedup/README.md) | Java · JUnit | Content-based duplicate detection |
| F1 | [Payment Ledger](f1-payment-refunds/README.md) | Java 17 · JUnit · AssertJ | Refund processing |
| F2 | [Product Catalog](f2-catalog-search/README.md) | Java 17 · JUnit · AssertJ | Filtered keyset pagination |
| V1 | [Transactions Average](v1-completed-average/README.md) | Spring Boot · JPA · H2 | Completed-transaction reporting |
| V2 | [City Autocomplete Admin](v2-city-admin/README.md) | Java 17 · JUnit · AssertJ | City administration and cache consistency |
| V3 | [Quote Service](v3-retry-matrix/README.md) | Java 17 · JUnit · AssertJ | Retry exception handling |
| V4 | [Payment Ledger](v4-refund-concurrency/README.md) | Java 17 · JUnit · AssertJ | Concurrent refunds |
| V5 | [Product Catalog](v5-catalog-price-cursor/README.md) | Java 17 · JUnit · AssertJ | Price-ordered keyset pagination |
| V6 | [Quote Service](v6-configurable-retries/README.md) | Java 17 · JUnit · AssertJ | Configurable retry budget |
| D1 | [Account Ledger](d1-account-ledger/README.md) | Java 17 · JUnit · AssertJ · in-memory | Account entries, balances and transfers |
| D2 | [Room Booking](d2-room-booking/README.md) | Java 17 · JUnit · AssertJ · in-memory | Room reservations and recurring bookings |

## Build and test

Run from a project directory:

```bash
mvn test
```

The reference implementations, design notes and review material for these projects are maintained in the [repository notes](../README.md). Source code, Javadoc and tests in each project are authoritative for that project's API and behavior.
