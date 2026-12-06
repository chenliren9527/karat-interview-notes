# R1 模拟题 · 重复扣款 / 幂等（Duplicate charge / idempotency）

> 对应文档 2.6 节的 R1。**先自己练，再看 `solution/`**——直接看答案等于没练。

## 面试官怎么开场

> "Here's a small payments service. Clients call it, and sometimes they time out, so they retry. Right now a retry creates a second charge — we've seen customers billed twice. The failing test in `PaymentServiceTest` shows it. Can you reproduce it, fix it, and make sure it can't happen again under concurrency?"

30 分钟内他会追加：

> "Same key but a different amount — what should happen? And what if ten retries arrive at the same time?"

## 你的任务

1. **任务 1（复现 + 修复）**：同一 `Idempotency-Key` 重试两次，只能产生一条记录；让 `retryWithSameKeyCreatesOnePayment` 变绿。
2. **任务 2（边界 + 并发）**：同 key 不同金额返回 **409**；10 个并发重试只产生一条记录；把两个 `@Disabled` 的测试打开并跑通。

评估的是"读懂现有代码 → 用测试复现 → 最小修改 → 补测试"这条链路，不是让你重写整个服务。

## 仓库结构

```
starter/
├── pom.xml                          Spring Boot 3.3 / Java 17 / H2
└── src/
    ├── main/java/com/example/payments/
    │   ├── PaymentApplication.java
    │   ├── api/PaymentController.java      POST /payments（X-Tenant-Id + Idempotency-Key）
    │   ├── api/PaymentRequest.java
    │   ├── domain/Payment.java
    │   ├── domain/PaymentStatus.java
    │   ├── repo/PaymentRepository.java
    │   └── service/PaymentService.java     ← bug 在这里
    ├── main/resources/
    │   ├── application.yml
    │   └── schema.sql                      ← 缺唯一索引，这是另一半
    └── test/java/com/example/payments/
        └── PaymentServiceTest.java         ← 一条红、两条 @Disabled
solution/                             参考实现（修好后的同名文件）
```

## 跑起来

需要 JDK 17+ 和 Maven：

```bash
cd starter
mvn -q test
```

第一条测试是红的：

```
retryWithSameKeyCreatesOnePayment
  expected: 1
   but was: 2
```

> 本仓库的 Markdown 是离线写的，没有在这个环境里编译过（没有 JRE）；代码按 Spring Boot 3.3 + JPA 写的，本地跑如有小问题按报错修即可。

## 30 分钟怎么走

| 时间 | 动作 |
|---|---|
| 0–5 min | 读 `PaymentController` → `PaymentService` → `schema.sql` → 测试；跑一遍测试看到红 |
| 5–8 min | 说出根因：没有幂等键校验、没有唯一约束；两条重试各插一条 |
| 8–18 min | 最小修改：先查、加唯一索引、冲突回查；跑绿第一条测试 |
| 18–25 min | 打开两个 `@Disabled`：金额冲突返回 409、并发 10 个只留一条 |
| 25–30 min | 口述：还差什么（幂等窗口/TTL、PENDING 状态、监控与告警） |

## 验收标准

- 同一 `(tenantId, idempotencyKey)` 重复调用：返回**同一条**记录的 id，库里只有一条。
- 同 key 但金额不同：抛 `ConflictException`（HTTP 409），不覆盖原记录。
- 不同租户用同一个 key：互不影响，各有一条。
- 10 个并发同 key：只有 1 条记录，其余要么拿到同一条，要么 409。

## 参考实现：三个关键点

### 1. 唯一索引兜底，而不是"先查后插"

```sql
CREATE UNIQUE INDEX uk_payment_idem ON payment (tenant_id, idempotency_key);
```

先查只是让"已成功的重试"少写一次；并发下两个请求可以同时查不到，**最终靠数据库唯一键收敛**。

### 2. 冲突回查必须在事务之外

```java
// charge 不加 @Transactional：唯一键冲突后要在新事务里回查
public Payment charge(...) {
    Payment existing = repo.findByTenantIdAndIdempotencyKey(tenantId, key).orElse(null);
    if (existing != null) return sameOrConflict(existing, amount);

    try {
        return tx.execute(s -> repo.saveAndFlush(new Payment(...)));
    } catch (DataIntegrityViolationException e) {
        return sameOrConflict(repo.findByTenantIdAndIdempotencyKey(tenantId, key).orElseThrow(), amount);
    }
}
```

如果整个方法在一个事务里，catch 到冲突时事务已是 rollback-only，回查会失败（MySQL 抛 `UnexpectedRollbackException`，PG 里事务直接 aborted）。这是这题最容易踩的坑，也是面试官最想看你有没有意识到的地方。

### 3. 同一个 key 不能换金额再用

```java
if (p.getAmount().compareTo(amount) != 0) {
    throw new ConflictException("Idempotency-Key reused with a different amount");
}
```

否则客户端可以拿旧 key 改金额"重放"，绕过风控。

完整文件在 `solution/`：`PaymentService.java`、`PaymentRepository.java`、`PaymentController.java`（409 映射）、`schema.sql`、`PaymentServiceTest.java`。

## 评分点（面试官在看什么）

| 维度 | 拿分动作 | 常见失分 |
|---|---|---|
| 复现 | 先跑测试、用失败用例说话 | 直接改代码，说不清为什么 |
| 定位 | 指出"服务没校验 + 表没约束"两处 | 只改 Service，漏了唯一索引 |
| 修改 | 改动 < 20 行、不动调用方 | 重写 Service、改接口签名 |
| 正确性 | 先查 + 唯一索引 + 冲突回查 + 金额校验 | catch 放在同一事务里 |
| 测试 | 补并发与 409 两条，跑全量 | 只让第一条绿 |
| 沟通 | 边做边说取舍 | 静默十分钟 |

## 可能被追问

- **为什么不用 `synchronized` / 内存 Map 去重？** 单机有效，多实例失效，重启即丢；幂等要落库。
- **幂等键保留多久？** 按业务窗口（常见 24h）定期清理，避免表无限增长；TTL 与业务对账周期对齐。
- **"处理中"的重复请求返回什么？** 返回 409 或 202 + 同一个 paymentId，让客户端轮询，而不是再扣一次。
- **能不能只用 `INSERT ... ON DUPLICATE KEY`？** 可以（MySQL），但要注意回查与事务边界；跨库不通用。
- **如果 key 由网关注入而不是客户端？** 网关注入只能防网关级重试，客户端重试仍需自己的 key。
- **返回 201 还是 200？** 首次创建 201，幂等重放返回 200 + 同一条资源，二者都可，但要在文档里写清。

## 常见错误（对照检查）

- 只加"先查后插"：并发下仍会双插。
- 唯一索引漏了 `tenant_id`：A 租户的 key 会挡住 B 租户。
- 在 `@Transactional` 方法里 catch `DataIntegrityViolationException` 后继续查库。
- 用 `amount` 相等来判断"同一次请求"，而不是幂等键。
- 补了测试但没跑全量，把别的行为改坏了。
