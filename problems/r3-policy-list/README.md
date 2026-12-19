# Policies Service

Read API behind the policy list page. The page shows, for one tenant, each policy
with its customer's name.

Spring Boot 3.3 · Java 17 · Spring Data JPA · H2 (in-memory, per run)

## Domain

- `policy` — tenant, customer id, status, created time.
- `customer` — name.

## Service

`PolicyService.getPolicies(tenantId)` returns `PolicyView(id, customerName, status)`
for every policy of the tenant. Customers are expected to exist; a missing
customer row is an error today.

## Run

```bash
mvn spring-boot:run
```

## Test

```bash
mvn test
```

## Configuration

H2 in-memory; schema in `schema.sql` (`ddl-auto: none`). Hibernate statistics are
enabled in `application.yml` for diagnostics.

## Layout

```
src/main/java/com/example/policies/
├── PoliciesApplication.java
├── domain/{Customer,Policy}.java
├── repo/{CustomerRepository,PolicyRepository}.java
└── service/{PolicyService,PolicyView}.java
```
