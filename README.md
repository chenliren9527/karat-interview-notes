# Backend GCB5 · 面试复习笔记（计划即题目）

> **目标**：Engineering / Backend / GCB5（Mid-level） · Java 优先
>
> **形式**：20 min System Design – Breadth（40%）+ 30 min Real-World Backend Coding（60%）
>
> **考试时间**：2026-12-29 周二 14:00（以正式邀约为准） · v3.17（12-20 深夜排期：12-21 起执行） · 非官方个人备考资料，题面/范围/流程以正式邀约和考官为准。

## 怎么用

**从上往下按日期学，不需要跳章。** 每个 Day 先给限时安排，紧接着给当天实际题目；题目下面直接附完整答案、要写的参考代码、口述稿和考官信号。先只看日程与题面独立作答，再看当天答案，完成后进入下一天。

- Coding 项目运行说明在各项目英文 README；源码、Javadoc、测试是行为真相。
- 全部项目目录与链接见 [problems/README.md](problems/README.md)。
- 每天先回忆昨日错题，限时编码并出声；结束后写 3 行错题卡，次日先提取。
- Breadth 与语言题先计时口述再看答案；最后一天只复现高频题，不新学。
- **图的使用边界**：B1–B6 是系统设计口述用白板图；D1-A/D1-B 是编程题学习用解题流程图，**不要求考试时必须画**。
- **附录 D 是选做补充**：来自通用 Karat 社区面经的 DSA/架构审查加练，不属于已确认的 GCB5 主线；只有主线完成、精力富余，或邀约明确提到相关形式时才看，不替代 20+30 主线。


- **Breadth 口述长度对齐 20 分钟考试**：每题第一轮只练 **60–90 秒**：结论 → 机制/2–3 点 → tradeoff → 失败模式或监控；有追问问再展开到 2–3 分钟。文中的“3 分钟答法 / 完整英文示范 70–90 秒”是学习参考，不是每题考试都要说满 3 分钟。20 分钟通常是多个孤立 topic 的快问快答，不要把主题强行串成一个大型系统。

## 记忆回路：每日开始 3 分钟 + 结束 5 分钟

> 用间隔提取强化记忆：先合上材料回忆，再看锚点，只补遗漏关键词。不重读长答案，也不把复习堆到 D8。下面给出可执行的固定时段；最多 3 个重点，卡住 10 秒就看本行锚点，锚点不够再看自己前几天的错题卡。

| 日期 | 开始 3 分钟（闭卷回抽，带锚点） | 结束 5 分钟（闭卷复述） |
|---|---|---|
| D1 · 12-21 | **21:00 直接开始**；D0 已取消，无旧题可抽 | **22:40–22:45**：F1 校验→按 refundId 查重→剩余额度→追加一次；同 payload 返原结果，异 payload 冲突 |
| D2 · 12-22 | **白天按本日“白天 Breadth 冲刺”表**：按高概率优先：REV-1 → REV-3 → EST-1 → S2 → S-V2 学习；每块学完立即闭卷回抽；15:00 五题间隔回抽。**20:57 不再另设回抽** | **22:20–22:25**：F1 校验→幂等查重→余量→追加；S2 等值列→范围列（如有）→排序列→覆盖/回表；R1 同 key 同指纹返原、异指纹 409、唯一约束+撞键回查；P8 看 `2 null 0` |
| D3 · 12-23 | **20:57–21:00**：D2 ① S2 等值列→范围列→排序列→覆盖/回表；② R1 同 key 同指纹返原、异指纹 409、唯一约束+撞键回查 | **22:25–22:30**：S4 至少一次+消费幂等+DLQ；S5 本地事务/outbox/saga；R5 同一 employeeId 并发 enter 只允许一个 true，exit 同样原子 |
| D4 · 12-24 | **20:57–21:00**：D3 ① S4 至少一次+消费幂等+DLQ；② S5 outbox/saga；③ R5 同一 employeeId 并发 enter 只允许一个 true | **22:25–22:30**：AccountLedger 基本校验→幂等查重→账户/余额校验→原子追加；Q1–Q6 只选最没把握的 1 题说关键词 |
| D5 · 12-25 | **20:57–21:00**：D4 AccountLedger 校验顺序（基本校验→幂等→余额→追加）；再抽 D1 的 F1 同 payload 返原、异 payload 冲突（D+4） | **22:25–22:30**：S6 先无状态扩展/读副本再分片、S7 令牌桶/滑窗+429 Retry-After；F2 active/忽略大小写/包含式边界/limit+1 游标 |
| D6 · 12-26 | **08:57–09:00**：D5 ① S6 先扩展/副本再分片；② S7 令牌桶/滑窗+429；再抽 D2 R1 唯一约束+撞键回查（D+4） | **22:25–22:30**：EST-2 8,300/s vs 69/s；REV-2 大小粗筛+哈希+不可变 blob/引用计数；R7 只重试 TransientException，Business 原样直抛 |
| D7 · 12-27 | **08:57–09:00**：D6 ① R2/V1 只算该客户，V1 只算 COMPLETED、无成功交易返 0；② R7 只重试 TransientException；再抽 D3 R5 同一 employeeId 并发 enter 只允许一个 true（D+4） | **20:15–20:20**：S11 QPS/存储/带宽三公式；S12 expand-contract；两套模拟任选 1 个最没把握的错点 |
| D8 · 12-28 | **不另加 3 分钟**：21:00–21:20 的高频六连抽就是最终提取，已含 D1 的 REV-1/REV-3/EST-1 和 D6 的 EST-2/REV-2/OPS-1；按 D8 表执行，不翻答案直到口述完 | **不另加 5 分钟**：21:30–22:10 的错题卡、自我介绍/清单已含收尾；**22:10 硬停** |

**规则**：① D3–D5 的 3 分钟在 20:57–21:00；D6/D7 在 08:57–09:00；D1 21:00 直接开始（无旧题）；D2 的白天学习已含多次即时/间隔回抽，晚上不再另设 20:57 回抽；D8 不另加。结束 5 分钟：D1 22:40–22:45、D2 22:20–22:25、D3–D6 22:25–22:30、D7 20:15–20:20；D8 已含在 21:30–22:10 内。② 每次只抽表内最多 3 项，其他未列内容由自己错题卡决定，不额外加时。③ 已确认 **12-29 周二 14:00 考试**：D8 晚 22:10 硬停；考试当天早上不做新题，只按“12-29 考试日流程”轻量温习与检查设备。④ 卡住 10 秒才看本行锚点；六连抽时则先跳过，六题说完再看本日全文。

---

## D1 · 12-21 周一（上班）· T1 强化精简

**目标**：从今晚（12-21 周一）起执行；保留 T1 的高频 Breadth 三题、F1 退款功能与 Quickfire B。漏掉的 D1 Account Ledger / Quickfire A 已移到 D4，S3/S-V3 移到 D6；M1 取消，不硬塞三小时。

> **如果今晚 D1 Breadth 没学完**：12-22 白天按 D2 的“白天 Breadth 冲刺”表，先按高概率优先补完 REV-1 → REV-3 → EST-1，再学 D2 的 S2 → S-V2。F1 若今晚仍未完成，不占用白天，改到 12-22 晚上 21:00–21:30 先补；Quickfire A 降为后续空档选做。

| 时间 | 内容 | 完成标准 |
|---|---|---|
| 21:00–21:30 | **A · 高频 Breadth 后三题**：`REV-1 → REV-3 → EST-1` | 每题先口述再看骨架：无界线程/重试 → 有界池+队列+背压+幂等；一致哈希只均衡数量不均衡字节/热点；日志 100×200×300B 推年存储与冷热分层 |
| 21:30–21:40 | 休息 | 离开屏幕 |
| 21:40–22:10 | **B · F1 支付账本部分退款（T1 加功能）**：[f1-payment-refunds](problems/f1-payment-refunds/README.md)，限时 30 min | 同 ID 同 payload 返回原退款；不同 payload 冲突 `IllegalStateException`；超额/非法不改状态且不占 ID；整数分、不超退、查询有序不可变 |
| 22:10–22:25 | 休息、整理验收点 | 离开屏幕；把 F1 的 3–5 个关键验收点记在错题卡，不继续写代码 |
| 22:25–22:40 | **C · Quickfire B**：`Q7–Q10` + `P3/P6/P12` | checked/unchecked、finally/try-with-resources、保留 cause、重试分类；P3 finally 覆盖返回值、P6 整数除法、P12 suppressed |
| 22:40 后 | 收尾休息 | 写错题卡，不补新题；23:00 前睡 |

**本日实际题目（已直接拆到本段；完整题面/答案在 README 对应标题）**：
- **语言口述 **：Q7 Checked 与 unchecked 异常有什么区别？如何选；Q8 `try`/`finally` 与 `try-with-resources` 的执行顺序是什么；Q9 为什么异常要保留 cause？重复包装有什么问题；Q10 重试一个调用前应判断什么。
- **输出预测 **：P3 finally 与返回值；P6 整数除法与取余；P12 try-with-resources 与 suppressed（小代码先写输出，再展开答案）。
- **REV-1 每个视频新建一个线程**：媒体处理服务每收到一个上传任务就 `new Thread` 做 CPU 密集转码，没有上限；任务超时后客户端会立刻重试。流量上涨时会发生什么？如何改造？
- **REV-3 按文件数量做一致性哈希**：对象存储集群用一致性哈希把文件放到节点；运维说“每个节点文件数量基本相同，所以负载已经均衡”。但文件大小差异 100 倍，少数热点文件占大部分读取。指出问题并改进。
- **EST-1 日志保留一年的存储成本**：100 个服务，平均每个每秒写 200 条日志；压缩后每条日志平均占磁盘 300 字节。计划保留一年，存两份副本，索引/元数据开销按 20% 估。需要多少存储？热数据只留 30 天又需要多少？

### D1 · 本日题目完整答案、要写代码与口述

> 先只按上面的时间和题面独立作答；完成后读这里。答案与代码都属于今天，不需要翻其他章节。

#### D1 Breadth 场景题答案：REV-1

###### REV-1 每个视频新建一个线程

**场景**：媒体处理服务每收到一个上传任务就 `new Thread` 做 CPU 密集转码，没有上限；任务超时后客户端会立刻重试。流量上涨时会发生什么？如何改造？

**Scenario (English)**: The media-processing service starts a `new Thread` for every upload task to perform CPU-intensive transcoding, with no upper bound. After a task times out, the client retries immediately. What happens as traffic grows, and how would you redesign the service?

以下流程图仅用于复习时串起 REV-1 的因果，不是考试必画内容。

##### 本日解题流程图（学习用，不要求考试必画）D1-A 转码：有界队列 + 工作池（REV-1）

```mermaid
flowchart LR
    U["Upload job"] --> API["API accepts job"]
    API --> Q["Bounded queue with backpressure"]
    Q --> W["Fixed worker pool sized to cores"]
    W --> T["CPU-bound transcoding"]
    T --> O["Object storage / CDN"]
    T --> DB[("Job state and idempotency key")]
    Q -.->|"queue full"| R["429 busy or Retry-After"]
```

**口述**：请求线程只做接收和入队，CPU 密集转码由有界线程池或进程池执行；队列满时拒绝或背压，客户端按退避+jitter 重试。同一视频版本用幂等键避免重复任务；转码失败进重试/死信。取舍是异步完成和额外任务状态，换来线程数、内存和 CPU 竞争可控。

**60 秒骨架**

- **缺陷**：线程数随流量无界增长，内存栈、上下文切换和 CPU 竞争会把机器拖垮；没有背压/队列上限；每个重试都可能启动重复转码，浪费 CPU 且结果覆盖/乱序；单任务无限占用资源。
- **改法**：上传接口只持久化任务并返回 jobId，立即异步受理；CPU 任务用按核数配置的**有界线程池/工作进程 + 有界队列**，队列满返回可重试的繁忙或背压；按媒体 ID + 版本做幂等，状态机避免重复处理；超时取消/隔离坏任务，重试有限退避。
- **取舍**：异步化让用户等待结果、增加状态存储；限流/拒绝让部分上传延后，但保护整体稳定。CPU 受限时盲目加线程无用，可横向加 worker 但必须配合队列。

**易错/追问**：用 `newCachedThreadPool` 或无限队列，只是把 OOM/延迟问题藏起来；在请求线程同步 `future.get()` 仍会占满 Web 线程；只加机器不管重试重复任务。

**English cue:** Unbounded thread creation and retries turn a CPU-bound workload into resource exhaustion and duplicate work; accept jobs asynchronously, use a bounded pool and queue with backpressure, and make jobs idempotent.

**完整英文示范（约 70 秒）**

> The service creates one new thread per video with no upper bound. Under load, the number of threads, memory used by stacks, context switching and CPU contention all grow until throughput collapses. Timeouts followed by immediate client retries make it worse because the same video can be transcoded several times. I would make the API accept the upload as a job, persist it, and return a job ID. CPU-bound transcoding would run on a bounded worker pool or process pool sized to the available cores, with a bounded queue. When the queue is full, the service applies backpressure or rejects with a retryable busy response, and clients back off. Each video version gets an idempotency key and state machine so duplicate deliveries do not start duplicate work. The trade-off is asynchronous completion and extra job state, but it protects availability. I would measure queue age, active workers, CPU and duplicate-job rate, and set a dead-letter or failure path for poison inputs.

**复习映射**：S4、S6、S7、S10；R7 重试分类。


#### D1 Breadth 场景题答案：REV-3

###### REV-3 按文件数量做一致性哈希

**场景**：对象存储集群用一致性哈希把文件放到节点；运维说“每个节点文件数量基本相同，所以负载已经均衡”。但文件大小差异 100 倍，少数热点文件占大部分读取。指出问题并改进。

**Scenario (English)**: An object-storage cluster places files on nodes using consistent hashing. Operations says, "Every node has roughly the same number of files, so the load is already balanced." But file sizes differ by a factor of 100, and a few hot files account for most reads. Identify the problem and propose improvements.

**60 秒骨架**

- **缺陷**：只均衡 key 数量，没有均衡**字节数、带宽、请求 QPS、CPU**；大文件/热文件所在节点先爆；热点 key 在环上仍是单点；一致性哈希只减少扩缩容时的迁移，不是负载均衡器。
- **改法**：按节点容量加权虚拟节点；监控每节点字节/QPS/磁盘/带宽；大文件切块分散，热对象多副本/缓存/CDN；专用大对象存储池，读写负载分开；扩缩容时渐进迁数据、预热缓存防惊群。
- **取舍**：虚拟节点/副本增加元数据和一致性成本；更均衡换来可预测尾延迟。若单一超热 key 无法拆分，只能缓存/复制读，写仍受单 key 限制。

**English cue:** Consistent hashing balances keys, not bytes or traffic; weight nodes by capacity, watch per-node size and QPS, and handle hot objects with replication or caching.

**完整英文示范（约 70 秒）**

> The ring balances the number of file keys, not the load. If one file is a hundred times larger than another or one object receives most of the reads, the node that owns it can saturate even when every node owns the same number of keys. Hashing also does not fix a hot key because that key always maps to the same primary replica. I would weight nodes by capacity using virtual nodes, and monitor bytes stored, bandwidth, request QPS and CPU per node rather than key count alone. Large objects can be chunked across nodes, while hot objects need caching at the edge and multiple read replicas. When adding a node, move data gradually and warm caches so the new node is not overloaded. The trade-off is more metadata and replication complexity for better balance and tail latency, and for a single extremely hot write key the solution is batching or splitting that key rather than only changing the hash ring.

**复习映射**：S6 分片/扩容、S-V5 热点租户、S3。


#### D1 Breadth 场景题答案：EST-1

###### EST-1 日志保留一年的存储成本

**场景**：100 个服务，平均每个每秒写 200 条日志；压缩后每条日志平均占磁盘 300 字节。计划保留一年，存两份副本，索引/元数据开销按 20% 估。需要多少存储？热数据只留 30 天又需要多少？

**Scenario (English)**: One hundred services each write an average of 200 log lines per second; after compression, each line occupies an average of 300 bytes on disk. The retention plan is one year with two copies, and index/metadata overhead is estimated at 20%. How much storage is needed? How much is needed if only 30 days of hot data are kept?

**60 秒骨架**

- **假设**：使用压缩后的平均落盘大小；读/写峰值另算，副本数 2，额外开销系数 1.2。
- **公式**：写入字节/秒 = 服务数 × 每服务条/秒 × 每条存储大小；日增量 = ×86,400；年量 = 日增量 ×365 ×副本 ×开销。
- **数量级**：100×200=20,000 条/秒；×300 B≈6 MB/s；一天约 0.52 TB；单副本一年约 189 TB；两副本加开销约 **454 TB（约 0.45 PB）**。30 天双副本加开销约 **37 TB**。
- **含义**：这不是靠单机本地盘随便留的量。采集先入缓冲/消息队列，批量压缩落对象存储；按生命周期把 30 天热数据放可查询层，老数据转低成本归档；高噪声 debug 日志采样，保留期由合规决定。
- **取舍**：保留越久、查询越快，成本越高；先抽样测真实平均字节数，并区分索引与压缩比例。

**易错/追问**：只按 20,000 条/秒报答案却不换算 PB；忘记副本和索引；把 365 天热索引都放搜索集群；日志峰值写入带宽与容量是两笔账。追问：“如果平均每条只有 100 B 呢？”按比例缩放并复述假设，不重算到精确个位。

**完整英文示范（约 70 秒）**

> Let me state the assumptions first. A hundred services at two hundred lines per second is twenty thousand lines per second. If one stored line averages about three hundred bytes after compression, that is six megabytes per second, or roughly 0.52 terabytes per day. Over 365 days a single copy is about 189 terabytes. With two replicas and about twenty percent overhead for indexes and metadata, I would provision roughly 454 terabytes, or about 0.45 petabytes, for a year. For the hot thirty days the same math gives around 37 terabytes with replication. That tells me storage cost is significant but predictable. I would stream logs into a buffer, batch and compress them in object storage, and use lifecycle policies to move older data to cold tiers while keeping only the recent window searchable. I would also sample debug logs and monitor actual bytes per event. The trade-off is retention and query speed versus cost, and I would validate the average size from a real one-day sample.

**复习映射**：S11 容量估算、S9 可观测性。



#### D1 编码答案：F1 Payment Ledger（含选练 V4，不在今日必做）

##### 2.19  功能扩展练习：F1 支付账本部分退款

**English ticket:** Implement `PaymentLedger.refund(refundId, paymentId, amountCents)` for full and partial refunds against captured payments. Refund IDs are ledger-wide idempotency keys: an identical retry returns the original `Refund` even after the payment is fully refunded, while reusing an accepted ID with a different `paymentId` or amount throws `IllegalStateException`. Reject null/blank IDs or `amountCents <= 0` with `IllegalArgumentException`, reject an unknown payment with `NoSuchElementException`, and reject a refund that exceeds the remaining captured amount with `IllegalArgumentException`. Failed calls must not alter balances or reserve an ID; refund queries stay ordered and unmodifiable, merchant net captured reflects accepted refunds only, and existing behavior and signatures stay compatible.

当前截图把 **adding functionality to an existing codebase** 与 debugging 放在同等重要的位置。R1–R11 大多从一个已经有缺陷的实现出发；为了专门练“旧功能全绿，在此基础上加新功能”，仓库新增了自编练习 [F1 支付账本部分退款](problems/f1-payment-refunds/README.md)。它不属于原始面经编号，也不代表正式考题。

- **起点**：`problems/f1-payment-refunds/` 的支付记录、商户汇总和查询都能工作，已有 JUnit 测试全绿；只有新功能入口 `PaymentLedger.refund(...)` 尚未实现。
- **任务**：实现部分/全额退款，支持重试幂等、拒绝同一退款 ID 的冲突复用、禁止超额退款，并让净收款金额反映已退款金额；旧接口和旧行为不能回归。
- **怎么练**：先跑 `mvn test` 确认基线全绿，读 README 的验收规则，先补会失败的新功能测试，再用最小改动实现，最后跑全量并口述幂等、边界和兼容性取舍。
- **建议时限**：30 分钟；若只练设计，可用 5 分钟先说出数据模型、幂等键作用域和异常策略，再动手。

**现有代码（节选）**

`PaymentLedger` 已有 `payments` / `refunds` 两个 `LinkedHashMap`，以及 `record`、`getPayment`、`refundsFor`、`refundedCentsFor`、`capturedCentsFor`、`netCapturedCentsFor`。起始代码只缺写路径：

```java
public Refund refund(String refundId, String paymentId, long amountCents) {
    throw new UnsupportedOperationException("Refunds are not implemented");
}
```

**实现思路**

1. **先校验基本输入**：`refundId`、`paymentId` 非 null 且非空白，`amountCents > 0`，否则 `IllegalArgumentException`。
2. **先查幂等键，再判断额度**：`refundId` 在整个账本内唯一。已经成功处理过的同 `refundId`、同 `paymentId`、同金额，直接返回原 `Refund`；即使该支付已经退完，重试仍成功且不重复记账。同 ID 但不同支付或不同金额，抛 `IllegalStateException`。
3. **新退款校验支付存在**：用已有 `getPayment(paymentId)`，不存在抛 `NoSuchElementException`。
4. **禁止超额**：剩余可退额度 = `payment.capturedCents() - refundedCentsFor(paymentId)`。新金额大于余额时抛 `IllegalArgumentException`，不写入 `refunds`，也不占用该 `refundId`。
5. **成功后只写一次**：把 `new Refund(refundId, paymentId, amountCents)` 放进已有 `refunds` Map。查询和净额方法会自动反映这笔退款，不需要改旧方法和旧测试。

把上面的实现思路串成一张决策图（先看流程，再读参考代码）：

这张图仅作 F1 复习/口述辅助，不是考试要求提交的白板内容；可以不画，直接按步骤写代码。

##### 本日解题流程图（学习用，不要求考试必画）D1-B 部分退款：幂等与额度检查（F1）

```mermaid
flowchart TD
    A["refund request"] --> B["Validate blank IDs and positive amount"]
    B --> C{"refundId already accepted"}
    C -->|"same payment and amount"| D["Return original Refund"]
    C -->|"different payment or amount"| E["Throw IllegalStateException"]
    C -->|"new refund id"| F{"payment exists"}
    F -->|"no"| G["Throw NoSuchElementException"]
    F -->|"yes"| H{"amount within remaining"}
    H -->|"no"| I["Throw IllegalArgumentException without state change"]
    H -->|"yes"| J["Append Refund once"]
    J --> K["refundsFor ordered immutable and net decreases once"]
```

**说明**：这张图就是 F1 的执行顺序——基本校验 → 幂等查重（同 payload 返原结果、异 payload 冲突）→ 仅新请求检查支付与剩余额度 → 成功后追加一次；失败不改状态、不占 ID。如果严格按接口做“同支付同金额”比较，则不同 `paymentId` 或不同金额都走冲突分支。

**参考实现（替换起始 stub 及其上方已不适用的 `UnsupportedOperationException` 注释；其余代码保持不变）**

```java
public Refund refund(String refundId, String paymentId, long amountCents) {
    if (refundId == null || refundId.isBlank()) {
        throw new IllegalArgumentException("refundId is required");
    }
    if (paymentId == null || paymentId.isBlank()) {
        throw new IllegalArgumentException("paymentId is required");
    }
    if (amountCents <= 0) {
        throw new IllegalArgumentException("amountCents must be positive");
    }

    Refund existing = refunds.get(refundId);
    if (existing != null) {
        if (existing.paymentId().equals(paymentId) && existing.amountCents() == amountCents) {
            return existing;
        }
        throw new IllegalStateException("Refund ID already used with a different payload: " + refundId);
    }

    Payment payment = getPayment(paymentId);
    long alreadyRefunded = refundedCentsFor(paymentId);
    long remaining = Math.subtractExact(payment.capturedCents(), alreadyRefunded);
    if (amountCents > remaining) {
        throw new IllegalArgumentException("Refund exceeds remaining refundable amount");
    }

    Refund refund = new Refund(refundId, paymentId, amountCents);
    refunds.put(refundId, refund);
    return refund;
}
```

**为什么这样写**

- **幂等检查必须在超额检查之前**：全额退款成功后再次重试同一笔退款，剩余额度已经是 0；如果先检查余额会把合法重试误判为超额。
- **冲突检查必须先于新退款额度判断**：同一 `refundId` 换了金额或支付，是 ID 重用冲突（`IllegalStateException`），不是普通的超额或参数错误。
- **异常前不产生副作用**：参数校验、查重、查支付、校验余额都在 `refunds.put` 之前，所以失败请求不会留下半成品，也不会消耗失败的 ID。之后用同一 ID 发起合法请求可以成功。
- **退款 ID 的作用域是整个账本**：不是每个支付各有一套 `refundId`；全局 `refunds` Map 正好承载这个约束。
- **金额用 `long` 分**：不用 `double`；`Math.subtractExact` 让异常溢出尽早暴露。
- **复杂度**：命中幂等重试平均 `O(1)`（HashMap 查找）；新退款因起始代码的 `refundedCentsFor` 会遍历已有退款，所以最坏 `O(R)`，`R` 为账本累计退款条数，额外空间 `O(R)`（`refundsFor` 会物化退款列表）。生产环境可用数据库唯一约束、按支付的已退累计字段/索引和事务锁，避免扫描和并发超退。

**验收测试（已随项目提供）**

`problems/f1-payment-refunds/src/test/java/com/example/refunds/RefundAcceptanceTest.java` 已包含下面的 6 条验收测试，保留原 `PaymentLedgerTest` 不改。参考实现下应有 **12 个测试全绿**（原有 6 + 新增 6）。

```java
package com.example.refunds;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RefundAcceptanceTest {

    private PaymentLedger ledger;

    @BeforeEach
    void setUp() {
        ledger = new PaymentLedger();
        ledger.record(new Payment("pay-1", "merchant-a", 10_000));
        ledger.record(new Payment("pay-2", "merchant-a", 5_000));
        ledger.record(new Payment("pay-3", "merchant-b", 8_000));
    }

    @Test
    void acceptsPartialRefundsUntilFullyRefunded() {
        Refund first = ledger.refund("r-1", "pay-1", 3_000);
        Refund second = ledger.refund("r-2", "pay-1", 7_000);

        assertThat(first).isEqualTo(new Refund("r-1", "pay-1", 3_000));
        assertThat(ledger.refundsFor("pay-1")).containsExactly(first, second);
        assertThat(ledger.refundedCentsFor("pay-1")).isEqualTo(10_000);
        assertThat(ledger.capturedCentsFor("merchant-a")).isEqualTo(15_000);
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(5_000);
        assertThat(ledger.refundedCentsFor("pay-2")).isZero();
        assertThat(ledger.netCapturedCentsFor("merchant-b")).isEqualTo(8_000);
    }

    @Test
    void retryReturnsOriginalWithoutDuplicatingEvenWhenFullyRefunded() {
        Refund original = ledger.refund("r-1", "pay-1", 10_000);

        Refund retried = ledger.refund("r-1", "pay-1", 10_000);

        assertThat(retried).isEqualTo(original);
        assertThat(ledger.refundsFor("pay-1")).containsExactly(original);
        assertThat(ledger.refundedCentsFor("pay-1")).isEqualTo(10_000);
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(5_000);
    }

    @Test
    void rejectsReusingRefundIdWithDifferentPayload() {
        Refund original = ledger.refund("r-1", "pay-1", 3_000);

        assertThatThrownBy(() -> ledger.refund("r-1", "pay-1", 2_000))
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "pay-2", 3_000))
                .isInstanceOf(IllegalStateException.class);

        assertThat(ledger.refundsFor("pay-1")).containsExactly(original);
        assertThat(ledger.refundsFor("pay-2")).isEmpty();
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(12_000);
    }

    @Test
    void rejectsOverRefundAndDoesNotReserveId() {
        ledger.refund("r-1", "pay-1", 7_000);

        assertThatThrownBy(() -> ledger.refund("r-2", "pay-1", 3_001))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(ledger.refundsFor("pay-1")).hasSize(1);
        assertThat(ledger.refundedCentsFor("pay-1")).isEqualTo(7_000);
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(8_000);

        Refund accepted = ledger.refund("r-2", "pay-1", 3_000);
        assertThat(accepted.amountCents()).isEqualTo(3_000);
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(5_000);
    }

    @Test
    void validatesInputsAndUnknownPaymentWithoutMutation() {
        assertThatThrownBy(() -> ledger.refund(null, "pay-1", 100)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund(" ", "pay-1", 100)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", null, 100)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "", 100)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "pay-1", 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "pay-1", -5)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "missing", 100)).isInstanceOf(NoSuchElementException.class);

        assertThat(ledger.refundedCentsFor("pay-1")).isZero();
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(15_000);
        assertThat(ledger.refundsFor("pay-1")).isEmpty();
        assertThat(ledger.refund("r-1", "pay-1", 100)).isNotNull();
    }

    @Test
    void refundsForIsUnmodifiableAndOrdered() {
        ledger.refund("r-2", "pay-1", 200);
        ledger.refund("r-1", "pay-1", 100);
        ledger.refund("r-3", "pay-1", 300);

        List<Refund> refunds = ledger.refundsFor("pay-1");
        assertThat(refunds).extracting(Refund::refundId).containsExactly("r-2", "r-1", "r-3");
        assertThatThrownBy(() -> refunds.add(new Refund("r-4", "pay-1", 1)))
                .isInstanceOf(UnsupportedOperationException.class);
        assertThat(ledger.refundedCentsFor("pay-1")).isEqualTo(600);
    }
}
```

**口述（60 秒）**

> **中**：F1 的起点支付记录和查询都正常，旧测试全绿，我要加的是 `refund`。我先校验参数，再按全局 `refundId` 查重：同支付同金额直接返回原记录，保证重试幂等且不重复扣减；ID 被换成不同支付或金额就抛冲突异常。新请求才检查支付存在和剩余可退额度，超额抛参数异常且不写状态、不占用 ID。成功后只写一次退款，所以查询和商户净额自动反映；旧接口和旧测试不变。取舍是内存版靠扫描退款列表，生产要靠唯一约束和事务。
>
> **EN**: The ledger already records payments and answers read queries; all baseline tests are green. I implement only `refund`. I validate inputs first, then look up the global refund ID: the same payment and amount returns the original refund, making retries idempotent without double counting; reusing the ID with a different payload throws a conflict. For a new ID I check that the payment exists and that the amount does not exceed the remaining refundable balance; over-refunds throw without writing state or reserving the ID. One write updates all existing queries and merchant net totals, and old behaviour stays unchanged. The in-memory version scans refunds; production would use a unique constraint and a transaction.

###### V4 变形题：并发退款不超退（自编）

**English ticket:** Make the same `PaymentLedger` thread-safe without changing its public API or single-threaded rules. For one 10,000-cent payment, eight threads concurrently requesting 6,000-cent refunds with distinct IDs must yield exactly one success and seven `IllegalArgumentException`s, with 6,000 cents refunded and merchant net captured of 4,000 cents. Eight concurrent retries with the same refund ID, payment, and amount must all return the same refund, store it once, and deduct it once. No failed call may leave partial state.

**题目（在 F1 单线程参考实现全绿之后）**：把同一个 `PaymentLedger` 做成线程安全的。对一笔 10,000 分支付，8 个线程各用不同 `refundId` 同时退 6,000 分 → 只能 1 个成功，另外 7 个抛 `IllegalArgumentException`，最终已退 6,000、商户净额 4,000。8 个线程用同一个 `refundId`、同支付、同金额并发重试 → 全部返回同一笔退款，只记录一次、只扣一次。F1 的全部单线程规则和旧测试保持。

**参考改动**：F1 的内存账本用 `LinkedHashMap`/`ArrayList` 保存状态，做法是让**同一把监视器锁**保护所有读写。基于 F1 参考实现，将访问 `payments`/`refunds` 的 public 实例方法统一加 `synchronized`：`record(...)`、`getPayment(...)`、`refundsFor(...)`、`refundedCentsFor(...)`、`capturedCentsFor(...)`、`netCapturedCentsFor(...)` 和 `refund(...)`。内部调用重入同一把锁是允许的；关键是“检查已有退款 ID → 检查剩余额度 → 写入 `refunds`”不可被另一个线程穿插。改动后的核心签名与实现如下（其余方法只加 `synchronized`，方法体不变）：

```java
public synchronized Refund refund(String refundId, String paymentId, long amountCents) {
    if (refundId == null || refundId.isBlank()) {
        throw new IllegalArgumentException("refundId is required");
    }
    if (paymentId == null || paymentId.isBlank()) {
        throw new IllegalArgumentException("paymentId is required");
    }
    if (amountCents <= 0) {
        throw new IllegalArgumentException("amountCents must be positive");
    }

    Refund existing = refunds.get(refundId);
    if (existing != null) {
        if (existing.paymentId().equals(paymentId) && existing.amountCents() == amountCents) {
            return existing;
        }
        throw new IllegalStateException("Refund ID already used with a different payload: " + refundId);
    }

    Payment payment = getPayment(paymentId);
    long alreadyRefunded = refundedCentsFor(paymentId);
    long remaining = Math.subtractExact(payment.capturedCents(), alreadyRefunded);
    if (amountCents > remaining) {
        throw new IllegalArgumentException("Refund exceeds remaining refundable amount");
    }

    Refund refund = new Refund(refundId, paymentId, amountCents);
    refunds.put(refundId, refund);
    return refund;
}
```

> 也可以用 `ReentrantLock` 或读写锁实现同样语义；不能只给 `payments`/`refunds` 换成 `ConcurrentHashMap` 就结束，因为“查余额再插入”的复合操作仍需原子化。生产多实例场景应依赖数据库事务、行锁/乐观版本和唯一约束，而不是 JVM 的 `synchronized`。

**完整并发验收测试**（`src/test/java/com/example/refunds/V4ConcurrencyAcceptanceTest.java`；提交文件用 `ROUNDS=200` 与 `ROUNDS=50` 多轮重复，避免并发竞态偶发假绿）：

```java
package com.example.refunds;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

class V4ConcurrencyAcceptanceTest {

    private static final int ROUNDS = 200;

    @Test
    void distinctRefundIdsCannotOverRefundUnderConcurrency() throws Exception {
        for (int round = 0; round < ROUNDS; round++) {
            assertOneSuccessfulRefund();
        }
    }

    private static void assertOneSuccessfulRefund() throws Exception {
        PaymentLedger ledger = new PaymentLedger();
        ledger.record(new Payment("pay-concurrent", "merchant-a", 10_000));

        int threads = 8;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch start = new CountDownLatch(1);
        List<Future<Refund>> futures = new ArrayList<>();
        try {
            for (int i = 0; i < threads; i++) {
                final String refundId = "bulk-" + i;
                futures.add(pool.submit(() -> {
                    start.await();
                    return ledger.refund(refundId, "pay-concurrent", 6_000);
                }));
            }
            start.countDown();

            int succeeded = 0;
            int overRefunded = 0;
            for (Future<Refund> future : futures) {
                try {
                    Refund refund = future.get(15, TimeUnit.SECONDS);
                    assertThat(refund.amountCents()).isEqualTo(6_000);
                    succeeded++;
                } catch (ExecutionException e) {
                    assertThat(e.getCause()).isInstanceOf(IllegalArgumentException.class);
                    overRefunded++;
                }
            }

            assertThat(succeeded).isEqualTo(1);
            assertThat(overRefunded).isEqualTo(threads - 1);
            assertThat(ledger.refundsFor("pay-concurrent")).hasSize(1);
            assertThat(ledger.refundedCentsFor("pay-concurrent")).isEqualTo(6_000);
            assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(4_000);
        } finally {
            pool.shutdownNow();
        }
    }

    @Test
    void sameRefundIdConcurrentRetryIsIdempotent() throws Exception {
        for (int round = 0; round < 50; round++) {
            assertSameRefundIdRetryIsIdempotent();
        }
    }

    private static void assertSameRefundIdRetryIsIdempotent() throws Exception {
        PaymentLedger ledger = new PaymentLedger();
        ledger.record(new Payment("pay-retry", "merchant-b", 10_000));

        int threads = 8;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch start = new CountDownLatch(1);
        List<Future<Refund>> futures = new ArrayList<>();
        try {
            for (int i = 0; i < threads; i++) {
                futures.add(pool.submit(() -> {
                    start.await();
                    return ledger.refund("same-id", "pay-retry", 4_000);
                }));
            }
            start.countDown();

            List<Refund> returned = new ArrayList<>();
            for (Future<Refund> future : futures) {
                returned.add(future.get(15, TimeUnit.SECONDS));
            }
            assertThat(returned).allMatch(new Refund("same-id", "pay-retry", 4_000)::equals);
            assertThat(ledger.refundsFor("pay-retry")).containsExactly(new Refund("same-id", "pay-retry", 4_000));
            assertThat(ledger.refundedCentsFor("pay-retry")).isEqualTo(4_000);
            assertThat(ledger.netCapturedCentsFor("merchant-b")).isEqualTo(6_000);
        } finally {
            pool.shutdownNow();
        }
    }
}
```

#### D1 语言题答案：Quickfire B

**Q7 Checked 与 unchecked 异常有什么区别？如何选？**

**English:** What is the difference between checked and unchecked exceptions, and when should you use each?

**口述要点**：`Throwable` 分 `Error`（JVM 级严重问题，通常不处理）和 `Exception`。`RuntimeException` 及其子类是 unchecked，编译器不强制 catch/declare；其他 `Exception` 是 checked，调用方必须捕获或声明。Checked 适合调用方能够恢复、属于方法契约的外部失败；编程错误、非法参数、状态冲突通常用 unchecked，如 `IllegalArgumentException`、`IllegalStateException`、`NullPointerException`。不要空 `catch (Exception e) {}` 或随意 `catch (Throwable)`。

**陷阱**：checked/unchecked 不是“严重程度”之分；业务代码常用领域异常继承 `RuntimeException`。Checklist 中 `NoSuchElementException` 和 `ArithmeticException` 也都是运行时异常，但 API 可以明确写进 Javadoc。

**English cue:** Checked exceptions are part of the compile-time contract for recoverable failures; unchecked exceptions usually signal programming errors or rule violations.

**Q8 `try`/`finally` 与 `try-with-resources` 的执行顺序是什么？**

**English:** What is the execution order of `try`/`finally` and `try-with-resources`?

**口述要点**：先执行 try；正常或异常退出 try 时，若有 finally 就执行，之后才继续返回或传播异常。try 中 `return expr` 会先计算保存返回值，finally 改局部变量不会改已保存值；但 finally 自己 `return` 会覆盖。`try-with-resources` 在离开块时按声明逆序调用 `close()`；如果 try 和 close 都抛异常，close 的异常作为 suppressed 挂在主异常上，不丢主因。实现 `AutoCloseable` 的资源优先使用它。

**English cue:** `finally` runs on both normal and abrupt exit; avoid returning from it. Try-with-resources closes in reverse order and preserves suppressed exceptions.

**Q9 为什么异常要保留 cause？重复包装有什么问题？**

**English:** Why should an exception preserve its cause, and what goes wrong with repeated wrapping?

**口述要点**：`throw new IllegalStateException("...", e)` 保存根因 `getCause()`，上层日志和排障能看到真实失败链；只抛新异常并只放 message 会丢失堆栈。业务异常若不需重新分类可直接重抛原实例；需要翻译成抽象层异常时保留 cause。不要无脑把每层都换新异常造成噪音或在能处理处吞掉；日志记录后若继续抛通常无需每层重复打日志。

**陷阱**：`e.getMessage()` 可能为 null；不要把密钥、密码、完整支付卡号等敏感信息写进 message/日志；`InterruptedException` 要恢复中断标志或重新抛出，不要吞。

**English cue:** Wrap with the original cause so root-cause information survives; never swallow an exception silently.

**Q10 重试一个调用前应判断什么？**

**English:** What should you check before retrying a call?

**口述要点**：先判断是否瞬态可恢复（超时、连接重置、部分 5xx/429）还是确定性失败（参数非法、业务拒绝、认证失败、其他非瞬态异常）；只有幂等或具备幂等键的操作才重试。限制总尝试次数（含首次），用指数退避 + 随机 jitter 防重试风暴，设总超时和熔断/降级；成功立即返回，不额外调用。失败最终保留原异常类型或带 cause 包装。仓库 R7/V3 的固定矩阵：瞬态最多 3 次含首次；V6 为可配置的 `maxAttempts` 次（旧单参构造器仍默认 3 次）；业务异常直抛一次；非瞬态异常立即包装 cause。

**English cue:** Retry only transient failures on idempotent operations, with a bounded attempt budget, backoff and jitter; fail fast on deterministic errors.

---

###### D1 输出预测：P3 / P6 / P12

**P3 finally 与返回值**

**English:** `finally` and return values

```java
static int f() {
    int x = 1;
    try {
        x++;
        return x;
    } finally {
        x++;
        System.out.print("finally=" + x + " ");
    }
}
// main:
System.out.println("result=" + f());
```

<details>
<summary>答案与原因</summary>

`finally=3 result=2`。try 中 `x++` 后为 2，`return x` 先保存返回值 2；finally 把局部 x 改为 3 并打印；局部修改不改变已保存的返回值 2。若 finally 自己 `return 3`，则会覆盖成 3，同时可能吞掉异常，因此不推荐。
</details>

**P6 整数除法与取余**

**English:** Integer division and remainder

```java
System.out.println(7 / 2 + " " + 7 % 2 + " " + (-7) / 2 + " " + (-7) % 2);
```

<details>
<summary>答案与原因</summary>

`3 1 -3 -1`。整数除法向零截断，余数符号与被除数一致。要小数结果至少一侧为浮点或 `BigDecimal`；但金额不要用二进制浮点。
</details>

**P12 try-with-resources 与 suppressed**

**English:** `try-with-resources` and suppressed exceptions

```java
class Res implements AutoCloseable {
    public void close() { throw new IllegalStateException("close"); }
}
try (Res r = new Res()) {
    throw new IllegalArgumentException("body");
} catch (RuntimeException e) {
    System.out.println(e.getMessage() + " / " + e.getSuppressed()[0].getMessage());
}
```

<details>
<summary>答案与原因</summary>

`body / close`。try 主体异常是主异常，资源关闭也失败时，close 异常被加为主异常的 suppressed；仍然按逆序关闭其他资源。不要只 catch close 的异常而漏掉主体异常。
</details>

---

###### 口述自检

- 能否每个问题先给一句结论，再给一行代码/一个反例？
- 能否把概念联系到仓库真实 bug：`equals/hashCode` 与可变 key、`finally` 与吞异常、重试分类、并发 check-then-act、不可变回执、整数/浮点金额？
- 卡住超过 10 秒时是否先承认边界再给可行基本答案，而不是沉默？
- 英文只需说清关键词与因果，不要求逐字翻译；每题用手机录 60 秒回听一次。

## D2 · 12-22 周二（上班 · 白天 Breadth 冲刺 D1+D2；晚上补 F1 + R1 编码）

**目标**：利用白天工作间隙完成并巩固 D1、D2 的 Breadth；按**高概率优先**排序：`REV-1 → REV-3 → EST-1 → S2 → S-V2`（不改变原定时间）。晚上做两个 30 分钟 coding：先补 D1 的 F1，再做 D2 的 R1；Quickfire 只保留 10 分钟。R2 与 D1 AccountLedger 仍分别由 D6/D4 补课，不占今天。

### 白天：工作间隙 Breadth 冲刺

> 时间可随会议整体平移，但顺序和“学完立即闭卷回抽”不变。每题只做：读题 1–2 min → 合上答案口述 60–90 秒 → 对照骨架，只补 2–3 个遗漏关键词。题目/答案：D1 的 REV/EST 在本文件上方 D1 答案区，S2/S-V2 在本日答案区。

| 时间 | 顺序/题目 | 完成标准 |
|---|---|---|
| 09:00–09:15 | **1 · REV-1（最高概率）**：每个视频新建一个线程 | 说清无界线程/重试的问题 → 有界线程池+有界队列+背压+幂等；不看答案完成 60–90 秒口述 |
| 09:20–09:35 | **2 · REV-3（高概率）**：按文件数量做一致性哈希 | 说清“文件数均衡≠字节/带宽/QPS 均衡”，再补容量加权虚拟节点、热点副本/缓存/CDN、渐进迁移 |
| 09:45–10:05 | **3 · EST-1（高概率）**：日志保留一年存储 | 先自己写假设和三行算式：20,000 条/秒×300 B≈6 MB/s → ≈0.52 TB/天 → ≈454 TB/年、≈37 TB/30 天；漏单位再对照 |
| 10:05–10:10 | **D1 即时回抽** | 合上资料，每题一句：REV-1 改法、EST-1 三个数字、REV-3 为什么不均衡；卡住 10 秒再看本行自己的关键词 |
| 10:20–10:35 | **4 · S2（D2 入门）**：数据库表与索引 | 说清 `(tenant_id,status,created_at)` 等值列→范围列（如有）→排序列、覆盖索引/回表、EXPLAIN，以及低选择性列是否适合前导 |
| 10:45–11:05 | **5 · S-V2（D2 变形）**：复合索引排序/写放大 | 说出查询形态决定索引顺序、覆盖/回表、写放大与维护取舍；不要只说“加索引” |
| 11:05–11:10 | **D2 即时回抽** | 合上资料，用 3 分钟以内把 S2 和 S-V2 各说 60 秒；只记漏掉的关键词 |
| 15:00–15:08 | **间隔回抽（D1+D2 五题）** | 每个题只给一句结论 + 一个关键词：REV-1、REV-3、EST-1、S2、S-V2；卡住 10 秒再看自己写的 2–3 个关键词 |

**白天成功标准**：五个 topic 按高概率顺序（REV-1、REV-3、EST-1、S2、S-V2）都能在 60–90 秒内说出“结论 → 关键机制 → tradeoff”，并且 15:00 回抽时不看整篇答案。**白天不做 coding、不刷 V4/V5/V6。**

### 晚上：补完 D1 F1 + D2 R1 两个 coding

| 时间 | 分段题目 | 完成标准 |
|---|---|---|
| 21:00–21:30 | **A · 补完 D1 的 F1 支付账本部分退款（T1 加功能）**：[f1-payment-refunds](problems/f1-payment-refunds/README.md)，限时 30 min | 先把未完成的 `refund` 补完、跑测试；校验→refundId 查重（同 payload 返原/异 payload 冲突）→查支付与剩余额度→追加一次；跑通 6 条基线 + 6 条验收测试（12/12）；只做单线程 F1，不碰 V4 |
| 21:30–21:40 | 休息 | 离开屏幕 |
| 21:40–22:10 | **B · R1 重复扣款（T2 编码）**：[r1-idempotency](problems/r1-idempotency/README.md)，限时 30 min；用 S1/S-V1 当思路提示 | 先跑测试复现重复入账；同租户同 `Idempotency-Key` 同 payload 返回原记录；不同金额或 orderId 冲突；`(tenant_id,idempotency_key)` 唯一约束兜底；并发插入撞键后回查 |
| 22:10–22:20 | **Quickfire** `Q11/Q12` + `P8`（只给 10 min） | Q11/Q12 各 60–90 秒口述；P8 先写输出再看 `2 null 0`；卡住记录，不展开成长篇 |
| 22:20–22:25 | **结束 5 分钟闭卷回抽** | F1 校验/幂等顺序 + S2 索引顺序 + R1 幂等/409/唯一约束各说一句；写错题卡 |
| 22:25 后 | 收尾休息 | Quickfire 没做完直接留到通勤，不再加题；23:00 前睡 |

**本日实际题目（完整题面/答案：D1 的 REV/EST 在 D1 答案区，S2/S-V2/R1/Quickfire 在本日答案区）**：
- **D1 Breadth 补学（高概率优先）**：REV-1 每个视频新建一个线程；REV-3 按文件数量做一致性哈希；EST-1 日志保留一年的存储成本。
- **D2 Breadth**：S2 数据库表与索引；S-V2 复合索引：租户+状态过滤按时间倒序。
- **D1 编码补课**：F1 Payment Ledger 部分退款（单线程版，先补完今天未完成部分；V4 不做）。
- **D2 编码**：R1 重复扣款/幂等（含 S1/S-V1 口述）。
- **语言口述**：Q11 `ArrayList` 和 `LinkedList` 怎么选？Q12 `HashMap` 的基本结构和工作原理？它线程安全吗。
- **输出预测**：P8 Map 的 merge 与 get（小代码先写输出，再展开答案）。

### D2 · 本日题目完整答案、要写代码与口述

> 先只按上面的时间和题面独立作答；完成后读这里。答案与代码都属于今天，不需要翻其他章节。

#### D2 Breadth 主题答案：S2 索引 + S-V2

##### 1.3  S2  DB schema & index（数据库表与索引）

给定查询，设计表、索引，并解释为什么快。

**开场问法（English）**

> “Here's the query: the latest 20 ACTIVE policies for one tenant. Design the table and the index, and explain why the index makes it fast.”

**3 分钟答法（中文）**

1. 澄清读写比例、数据量、查询模式、一致性要求。
2. 表：主键、业务唯一键、状态、时间、金额（最小单位）、审计字段。
3. 索引：等值列在前、范围列在后、排序列最后；复合索引遵守最左前缀。
4. 用 EXPLAIN 看 type / key / rows / Extra；避免 N+1 和函数导致索引失效。
5. 迁移：大表加索引要 online；改字段用 expand-contract。

**3 分钟口述（English）**

> First I clarify the query, its filters and the data volume. I design the table, then a composite index that matches the filter order and sort — here `(tenant_id, status, created_at)`. I confirm with `EXPLAIN` that it is used. The trade-off is write amplification and index size; an extra index is not free.

**加分点与易错点**

- 索引不是越多越好：写放大、存储、优化器可能选错。
- 低基数列（如 status）单独索引通常没用，适合放进复合索引。
- 覆盖索引减少回表；区分度高的列更适合前导。
- 深 offset 分页慢，用 keyset（`where (created_at,id) < (?,?)`）。

**追问（基于开场题深挖）**

- **为什么复合索引顺序是这样？（Why is the composite index ordered this way?）**

> **→** 遵循“等值列 → 范围列 → 排序列”：`(tenant_id, status, created_at)` 前两列等值先缩小范围，再按 `created_at` 有序取前 20 行，不用额外排序。范围列放前面，后面的列就无法再用于定位；顺序由查询形态决定，不满足最左前缀的查询用不上它。
>
> **EN｜** Equality columns first, then the range, then the sort column: with `(tenant_id, status, created_at)` the two equality columns narrow the set, and `created_at` returns the first 20 rows already ordered, with no extra sort. Put the range column earlier and the following columns can no longer be used for seeking. The order follows the query shape; a query that does not hit the leftmost prefix cannot use the index.

- **哪些情况会让索引失效？（When does the database stop using an index?）**

> **→** 列上套函数或运算（`date(created_at)`）、隐式类型转换（字符串传数字）、`like '%x'` 前导通配、`or` 跨列可能无法有效利用单个索引（同列 OR/索引合并有时仍可用，要看优化器与 EXPLAIN）、不满足最左前缀，以及区分度太低导致优化器直接全表扫。修法是把条件改写成可索引的范围（`created_at >= ? and created_at < ?`）或加生成列索引，而不是靠 `force index`。
>
> **EN｜** Wrapping the column in a function (`date(created_at)`), an implicit type conversion such as passing a string for a numeric column, a leading wildcard `like '%x'`, `or` across different columns, a query that is not a leftmost prefix, or selectivity so low that the optimizer prefers a full scan. The fix is to rewrite the predicate as an indexable range (`created_at >= ? and created_at < ?`) or add a generated-column index — not to force the index.

- **千万级表怎么加索引/改字段？（How do you add an index or change a column on a 10M-row table?）**

> **→** 加二级索引用 online DDL（MySQL 8 `ALGORITHM=INPLACE, LOCK=NONE`，Oracle `ONLINE`），低峰执行、限速并盯主从延迟。改字段走 expand-contract：加新列 → 双写 → 按主键区间分批回填 → 切读 → 删旧列；直接 `alter` 重写表和锁表风险太大。
>
> **EN｜** For a secondary index, use online DDL — `ALGORITHM=INPLACE, LOCK=NONE` on MySQL 8, `ONLINE` on Oracle — run it at low traffic, throttle it and watch replication lag. For a column change, use expand-contract: add the new column, dual-write, backfill in primary-key batches, switch reads, then drop the old column. A plain `alter` rewrites and locks the table.

###### S-V2  复合索引：租户 + 状态过滤，按时间倒序取前 20

**题目**：`SELECT ... FROM policy WHERE tenant_id=? AND status=? ORDER BY created_at DESC LIMIT 20` 很慢。索引怎么设计？为什么不能只看“选择性”？

**English:** `SELECT ... FROM policy WHERE tenant_id=? AND status=? ORDER BY created_at DESC LIMIT 20` is slow. How would you design the index, and why can't you rely on "selectivity" alone?

**答题要点**

- 典型 B-tree 复合索引：`(tenant_id, status, created_at DESC)`；若数据库不支持降序键或优化器可反向扫描，`created_at` 升序索引也可用于倒序扫描。前两列是等值条件，排序列放其后可利用索引有序性，避免对大结果集 filesort 后再取 20 条。
- 等值列先后要考虑查询族：`tenant_id` 放最前通常选择性高，也能服务只按租户的查询；`status` 单独基数低，不适合作为独立索引或无条件放最前。若所有查询必须同时带两列，等值列的可交换性可以结合现有查询再评估。
- 若查询还需要几个小字段，可做覆盖索引（把字段放索引或 `INCLUDE`）减少回表；但索引越宽，写放大、存储和缓冲池占用越大。
- `LIMIT 20` 不等于只读 20 个索引项：若该租户下指定状态很稀少，可能要扫很多不匹配项。上线前看 `EXPLAIN ANALYZE`、扫描行数、回表次数和慢查询分布。

> **中**：我会建 `(tenant_id, status, created_at DESC)`，让等值过滤后用索引顺序直接取最近 20 条，避免全量排序；租户和状态的具体先后要结合全部查询，status 单独选择性太低。必要时做覆盖索引，但写放大和存储要付代价。还会用执行计划确认不是只看了 LIMIT。
>
> **EN**: I would add a composite index on `(tenant_id, status, created_at DESC)` so equality predicates are followed by index-ordered retrieval of the latest 20 rows without a big sort. Column order depends on the query family; a low-cardinality status column is a poor standalone index. A covering index can avoid table lookups but increases write and storage cost. I would verify with an execution plan rather than assuming LIMIT 20 means reading 20 entries.


#### D2 编码答案：R1 支付幂等 + S1 API 幂等 + S-V1

##### 2.6  R1  重复扣款 / 幂等（Duplicate charge / idempotency）· 修 bug

支付接口被客户端/网关重试时，同一笔订单生成了两条支付记录。你要先复现，再加幂等，最后补并发测试。

**开场问法（English）**

> “Here's a payment service. When clients retry after a timeout we get duplicate charges. Can you reproduce it and fix it?”
>
> **→** 先写一条失败测试：同 tenant/key 调两次应只有一条记录。接口已经接收并保存 `Idempotency-Key`，表上已有 `(tenant_id, idempotency_key)` 唯一约束，但服务层没有拿它查重，也没有处理撞键。修法是在服务层先按 tenant+key 查，命中就返回原记录（金额/orderId 不同返回 409）；未命中才在独立事务插入，撞已有唯一键后在新事务回查。
>
> **EN｜** First write a failing test: the same tenant and key used twice must produce one record. The API already accepts and stores `Idempotency-Key`; the service never uses it to deduplicate and never handles the unique-key violation. The table already has a unique constraint on `(tenant_id, idempotency_key)`. I pre-check by tenant and key, return the original record (409 if amount or orderId differs), and only insert in a separate transaction on a miss; a unique-key conflict is re-read in a new transaction.

##### 本日白板图 B6  支付幂等

```mermaid
flowchart TD
    C["Request or retry with same tenant and idempotency key"] --> A["Payment API"]
    A --> E{"Key already stored for tenant"}
    E -->|"yes, same fingerprint"| OK["Return original result"]
    E -->|"yes, different fingerprint"| CF["409 Conflict"]
    E -->|"no"| T["Transaction: insert payment row carrying idempotency key"]
    T --> U[("Unique tenant and idempotency key")]
    U -->|"insert wins"| OK
    U -->|"duplicate-key loser"| Q["Re-read stored winner, compare fingerprint"]
    Q -->|"same"| OK
    Q -->|"different"| CF
```

**口述**：客户端重试携带同一幂等键。服务端按租户+key 查已存记录，请求指纹相同返回原结果，指纹不同（金额或 orderId 等）返回 409；未命中时插入 payment 行（该行同时保存幂等键；本题复用 payment 表，独立幂等表/TTL 是通用扩展），用唯一约束处理并发。撞键输家回查赢家，不要在 rollback-only 外层事务里继续；记录保留到重试窗口结束。取舍是存储/查询开销换重试安全。

**现有代码（节选）**

**R1Before.java**

```java
package com.example.payments.service;

import com.example.payments.domain.Payment;
import com.example.payments.domain.PaymentStatus;
import com.example.payments.repo.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class PaymentService {

    private final PaymentRepository repo;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Payment charge(String tenantId, String orderId,
                          String idempotencyKey, BigDecimal amount) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key is required");
        }
        Payment payment = new Payment(tenantId, orderId, idempotencyKey,
                amount, PaymentStatus.SUCCESS);
        return repo.save(payment);
    }
}
```

**问题**

- 幂等键已经通过 header 传入并写入 `payment.idempotency_key`，但服务层只校验非空，完全没拿它查旧记录；客户端、网关或超时后的重试都会再插一条。
- `schema.sql` 已定义 `(tenant_id, idempotency_key)` 唯一约束，但服务层没有先查旧记录、也没有处理撞键；重试同 key 会直接触发 `DataIntegrityViolationException`，而不是返回原记录或 409。
- 同一 key 携带不同金额时没有 409 语义：当前实现根本不比较旧记录。
- 现有实现直接把新记录写成 `SUCCESS`。本题没有确认/回调流程，参考实现保持 `SUCCESS` 以兼容公开 API；若要做异步两阶段，应另加 `PENDING → SUCCESS` 状态推进，不能只改初始状态。

**最小修改**

先给仓储补查询方法（`PaymentRepository.java`）：

```java
package com.example.payments.repo;

import com.example.payments.domain.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByTenantIdAndIdempotencyKey(String tenantId, String idempotencyKey);
}
```

项目里的 `schema.sql` 已经带唯一约束，无需再改表；最后替换为完整的 `PaymentService.java`：

```java
package com.example.payments.service;

import com.example.payments.domain.Payment;
import com.example.payments.domain.PaymentStatus;
import com.example.payments.repo.PaymentRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;

@Service
public class PaymentService {

    private final PaymentRepository repo;
    private final TransactionTemplate tx;

    public PaymentService(PaymentRepository repo, TransactionTemplate tx) {
        this.repo = repo;
        this.tx = tx;
    }

    // 不在事务里：唯一键冲突后要开新事务回查
    public Payment charge(String tenantId, String orderId,
                          String idempotencyKey, BigDecimal amount) {
        if (tenantId == null || tenantId.isBlank()) {
            throw new IllegalArgumentException("X-Tenant-Id is required");
        }
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("orderId is required");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount is required");
        }
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key is required");
        }

        Payment existing = repo.findByTenantIdAndIdempotencyKey(tenantId, idempotencyKey)
                .orElse(null);
        if (existing != null) return sameOrConflict(existing, orderId, amount);

        try {
            return tx.execute(s -> repo.saveAndFlush(new Payment(
                    tenantId, orderId, idempotencyKey, amount, PaymentStatus.SUCCESS)));
        } catch (DataIntegrityViolationException e) {
            Payment raced = repo.findByTenantIdAndIdempotencyKey(tenantId, idempotencyKey)
                    .orElseThrow(() -> new IllegalStateException("conflict without a row", e));
            return sameOrConflict(raced, orderId, amount);
        }
    }

    private Payment sameOrConflict(Payment p, String orderId, BigDecimal amount) {
        boolean sameOrder = p.getOrderId().equals(orderId);
        boolean sameAmount = p.getAmount().compareTo(amount) == 0;
        if (!sameOrder || !sameAmount) {
            throw new ConflictException("Idempotency-Key reused with a different request payload");
        }
        return p;
    }
}
```

注意：`charge` 不再标 `@Transactional`。首次插入由 `TransactionTemplate` 开启并提交独立事务；如果把它放在一个外层事务里，唯一键冲突会把外层事务标记为 rollback-only，随后回查或返回都会失败。`PaymentService` 的单构造器由 Spring 自动注入 `PaymentRepository` 与 `TransactionTemplate`。

**HTTP 状态码映射**：`ConflictException` 已带 `@ResponseStatus(HttpStatus.CONFLICT)`，会映射为 **409**；`IllegalArgumentException` 本身默认可能变成 **500**，所以 Web 层应显式用 `@RestControllerAdvice` 映射为 **400 Bad Request**。例如：

```java
@RestControllerAdvice
class ApiExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    void badRequest(IllegalArgumentException e) {
        // 返回统一错误体 {code, message, traceId} 时在此封装
    }
}
```


**补测试**

- 同一 key 调两次：只有一条记录，返回同一个 paymentId。
- 同一 key 不同金额：返回 409（实现里比对金额或 request hash）。
- 并发 8 线程同 key：`CountDownLatch` 同时放行、`Future.get(15s)` 兜底，断言只有一条记录且所有请求返回同一个 id；线程池在 `finally` 里 `shutdownNow()`。
- 唯一索引：`uk_payment_idem (tenant_id, idempotency_key)`；并确认冲突回查发生在新事务里（否则 rollback-only）。

> **→** 根因是接口虽然收了 `Idempotency-Key` 并写入数据库，却没有用它查重，也没有处理唯一约束冲突；重试会撞上已有约束并抛异常，而不是返回原记录。修法是在服务层先查，命中就返回原记录；没有就开新事务插入并刷新，撞已有唯一键后回查赢家记录，同 key 不同金额或 orderId 返回 409。
>
> **EN｜** The API already accepts and persists `Idempotency-Key`, but the service never uses it to detect duplicates or handle the existing unique constraint, so a retry fails with a constraint exception instead of returning the original row. The table already has a unique constraint on `(tenant_id, idempotency_key)`; I add the service-level pre-check and conflict handling: a retry returns the existing row, a new request inserts and flushes in its own transaction, and a duplicate-key conflict is re-read outside that failed transaction. A replayed key with a different amount or orderId returns 409.

**补测试代码（并发用例）**

需要 import：`java.util.concurrent.*`、`java.util.List/ArrayList`。

```java
@Test
void concurrentRetriesCreateOnePayment() throws Exception {
    int threads = 8;
    ExecutorService pool = Executors.newFixedThreadPool(threads);
    CountDownLatch start = new CountDownLatch(1);
    List<Future<Payment>> futures = new ArrayList<>();

    try {
        for (int i = 0; i < threads; i++) {
            futures.add(pool.submit(() -> {
                start.await();                       // 所有线程在门口等
                return service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
            }));
        }
        start.countDown();                           // 同时放行

        Long firstId = null;
        for (Future<Payment> future : futures) {
            Payment payment = future.get(15, TimeUnit.SECONDS);   // 卡死也要失败
            if (firstId == null) firstId = payment.getId();
            assertThat(payment.getId()).isEqualTo(firstId);       // 拿到同一条
        }

        assertThat(repo.count()).isEqualTo(1);       // 库里只有一条
    } finally {
        pool.shutdownNow();
    }
}
```

要点：`CountDownLatch` 把 8 个线程同时放行，最大化竞态窗口；断言只写“count == 1 且 id 相同”，不猜哪个线程赢；`Future.get(15s)` 防止挂死；`finally` 里关线程池，断言失败也不泄漏。

**口述（60 秒）**

> **中**：失败测试重试同一个 key，期望一条记录却得到两条；根因是接口虽收了幂等键却没有查重，也没有处理已有唯一约束冲突。表上已有 `(tenant_id, idempotency_key)` 唯一约束，修法是在服务层先查，命中返回原记录，未命中用独立事务插入并立即 flush，撞键后回查赢家；同 key 不同金额或 orderId 返回 409。用 8 线程测试验证。取舍是正常路径多一次查询、唯一索引增加写入开销；更高吞吐可把幂等记录拆到带 TTL 的独立表，但本题最小修复复用支付表。
>
> **EN**：The failing test retries the same key and expects one row but gets a duplicate-key failure instead. The key is already stored and the table already has a unique constraint, but the service never checks it or handles conflicts. I add a service-level check first and return the existing row, otherwise insert and flush in a separate transaction and re-read the winner on conflict; a different amount or orderId returns 409. Verified with an 8-thread test. The trade-off is one extra lookup plus index write overhead; at higher throughput a separate idempotency table with TTL could be used, but this minimal fix reuses the payment table.

##### 1.2  S1  API design & idempotency（API 设计与幂等）

设计一组可被重试、可分页、可演进的 API。

**开场问法（English）**

> “Let's say we're building a payments API for external partners, and they retry when a call times out. How would you design the endpoint so a retry doesn't charge the customer twice?”

##### 本日白板图 B1  REST 服务

```mermaid
flowchart LR
    C["Client"] -->|"HTTPS request"| G["Load balancer / API gateway"]
    G --> A1["REST API instance 1"]
    G --> A2["REST API instance 2"]
    A1 --> DB[("Database")]
    A2 --> DB
```

**口述**：客户端经 HTTPS 到负载均衡/网关，再分发到无状态 API 实例，实例共享数据库；API 可水平扩展，数据库用索引/副本扩展。HTTP 语义给 2xx/4xx/5xx，写接口加幂等键；网关做认证、限流，健康检查摘除坏实例。

**3 分钟答法（中文）**

1. 澄清调用方、读写比例、幂等要求、分页方式、版本策略。
2. 资源建模：`POST /payments`、`GET /payments/{id}`、`GET /payments?cursor=&limit=&status=`。
3. 幂等：`Idempotency-Key` + 唯一索引；相同 key 返回同一结果，冲突用 409。
4. 分页：默认 limit、上限、cursor（keyset）优于 offset，返回 nextCursor。
5. 错误模型：`{code,message,traceId}`；限流返回 429 + Retry-After。

**3 分钟口述（English）**

> First I clarify callers, retry semantics, pagination and versioning. I model `POST /payments` with an `Idempotency-Key`, `GET` by id, and cursor pagination. The key is persisted with a unique index, so a replay returns the same payment and a different amount returns 409. The trade-off is that keyset cannot jump pages, and idempotency costs a TTL table.

**加分点与易错点**

- 状态码要有语义，不要把业务错误都塞进 200。
- 分页必须稳定排序（如 `created_at, id`），否则会漏/重。
- 版本兼容：新增字段不破坏旧客户端；破坏性变更开 v2。
- 鉴权、限流、日志尽量在网关/过滤器统一做。

**追问（基于开场题深挖）**

- **重试时如何保证不重复扣款？（How do you prevent duplicate charges on retries?）**

> **→** `Idempotency-Key` 落库 + 唯一索引 `(tenant_id, idempotency_key)`：先查，已成功就返回同一个 `paymentId`；没查到就插 PENDING 再扣款；插入撞唯一键说明是并发重试，回查已有记录返回。先查只是少写一次，正确性靠唯一索引兜底——并发下两个请求都可能查不到，最终靠撞键回查收敛；代价是多一次回查和一张带 TTL 的幂等表。
>
> **EN｜** Store the client's `Idempotency-Key` and put a unique index on `(tenant_id, idempotency_key)`. If the record already succeeded, return the same `paymentId`; otherwise insert a PENDING row and charge; if the insert hits the unique key, another retry won the race — read that row and return it. A pre-check only saves a write; the unique index is the real guard — under concurrency both requests can miss, and the duplicate-key re-read is what converges. The cost is one extra lookup plus a TTL table of idempotency records.

- **offset 分页为什么慢？keyset 怎么实现？（Why is offset pagination slow, and how does keyset work?）**

> **→** `offset 100000` 要先扫描并丢弃前 10 万行，越翻越慢，并发写入还会漏页/重页。keyset 改成 `where (created_at, id) < (:createdAt, :id) order by created_at desc, id desc limit :n`，靠 `(created_at, id)` 复合索引直接定位起点。代价是不能跳到第 N 页，只能上一页/下一页。
>
> **EN｜** `OFFSET 100000` makes the database scan and throw away a hundred thousand rows, and concurrent inserts cause skipped or duplicated pages. Keyset pagination filters `where (created_at, id) < (:createdAt, :id)` with `order by created_at desc, id desc limit :n`, so the `(created_at, id)` index seeks straight to the start. The trade-off is that you cannot jump to page N — only next and previous.

- **如何升级 API 而不破坏老客户端？（How do you version an API without breaking old clients?）**

> **→** 只做增量：新增字段、可选参数、新端点，不改变旧语义；破坏性变更开 `/v2` 或按 header 版本并存，统计旧版本调用量再下线。数据库配合 expand-contract：先加列双写、再读新列、最后删旧列，任意时刻可回滚。
>
> **EN｜** Additive changes only: new fields, optional parameters, new endpoints, with existing semantics unchanged. For breaking changes expose `/v2` or a header-based version next to the old one, watch per-version traffic, then retire it. On the data side use expand-contract: add the column, dual-write, read the new column, then drop the old one, so a rollback is always possible.

###### S-V1  幂等重试：金额冲突与缺失 key

**题目**：支付已经成功但响应超时。客户端重试时：① 同一 `Idempotency-Key` 却带了不同金额；② 没带 key；③ 同一 key 同一请求并发到达。服务端分别怎么处理？

**English:** The payment succeeded but the response timed out. The client retries in three cases: (1) it sends the same `Idempotency-Key` with a different amount; (2) it sends no key; (3) the same key and the same request arrive concurrently. How should the server handle each case?

**答题要点**

- 幂等键只在同一租户、同一操作内有效；除 key 外还要保存请求指纹（金额、币种、关键参数）和最终结果/状态，不能只存 key。
- 同 key、同指纹：直接返回第一次成功的结果或资源 ID，不重复扣款。不同金额/指纹：返回 `409 Conflict`，不能覆盖第一次请求，也不能执行第二笔。
- 缺失或空白 key：在进入业务前返回 `400 Bad Request`（或项目约定的客户端错误），不能自动生成新 key，否则重试会变成新请求。
- 原子性：业务写入与幂等记录放在同一数据库事务，并用 `(tenant_id, idempotency_key)` 唯一约束兜住并发。撞键的输家回查赢家，再比较指纹；不要让失败事务处于 rollback-only。
- TTL：幂等记录至少覆盖客户端/网关可能重试的窗口，过期清理不能早于业务上仍允许重试的时间。

> **中**：我会把 key、请求指纹和结果一起持久化。同 key 同指纹返回原结果；同 key 不同请求指纹（金额或 orderId 等）返回 409；缺 key 返回 400，不能临时生成。业务写入和幂等记录同事务加唯一约束，并发输家回查赢家；记录保留到重试窗口结束。取舍是额外存储和查询，换来重试安全。
>
> **EN**: Persist the idempotency key with a request fingerprint and final result. The same key and payload returns the original response; the same key with a different amount returns 409; a missing key is rejected with 400, never generated silently. The business write and idempotency record commit in one transaction with a unique constraint, and the loser of a race re-reads the winner. Keep records for the retry window. The trade-off is extra storage and a lookup for retry safety.


#### D2 语言题答案

**Q11 `ArrayList` 和 `LinkedList` 怎么选？常见集合如何取舍？**

**English:** How do you choose between `ArrayList` and `LinkedList`, and how do you choose among common collection types?

**口述要点**：`ArrayList` 是动态数组，随机访问 O(1)，尾部追加摊还 O(1)，中间插入删除需要移动 O(n)，缓存局部性好。`LinkedList` 是双向链表，已知节点插入删除 O(1)，按下标访问 O(n)，每节点额外对象开销且缓存不友好。实际业务绝大多数用 `ArrayList`；需要队列/栈优先 `ArrayDeque`，不要用 `LinkedList` 做队列。`ArrayList` 扩容有拷贝成本，已知规模可给初始容量；`subList` 是视图，修改互相影响。

**English cue:** `ArrayList` is the default for its cache locality and O(1) random access; use `ArrayDeque` for queues and stacks.

**Q12 `HashMap` 的基本结构和工作原理？它线程安全吗？**

**English:** How is `HashMap` structured internally, and is it thread-safe?

**口述要点**：Java 17 `HashMap` 是数组 + 链表（冲突严重时红黑树）的哈希表；通过扰动哈希散布高位，按表长取模定位桶，默认负载因子 0.75，元素数超阈值扩容并重新分布。查找先用 `hashCode` 定位桶，再用 `equals` 比较 key，平均 O(1)、最坏 O(n)，正常情况下树化桶可 O(log n)。无序、允许一个 null key 和多个 null value，不是线程安全；并发写可能丢更新或结构损坏。并发场景可用 `ConcurrentHashMap`。

**陷阱**：遍历顺序不可依赖；迭代中结构修改会 fail-fast；key 入表后可变会破坏定位；指定大初始容量要考虑负载因子与扩容；不要为“安全”对每次访问手工包 `synchronized(map)` 却对复合操作加锁不一致。

**English cue:** `HashMap` resolves collisions with buckets and `equals`, is average O(1), unordered and not thread-safe.

**P8 Map 的 merge 与 get**

**English:** Map `merge` and `get`

```java
Map<String, Integer> counts = new HashMap<>();
for (String word : List.of("a", "b", "a")) {
    counts.merge(word, 1, Integer::sum);
}
System.out.println(counts.get("a") + " " + counts.get("c") + " " + counts.getOrDefault("c", 0));
```

<details>
<summary>答案与原因</summary>

`2 null 0`。`merge` 在 key 不存在时放入给定值 1，存在时用 `Integer::sum` 合并；不存在的 key `get` 返回 null，`getOrDefault` 返回给定默认值。字符串拼接把 null 转成 `"null"`。遍历结果顺序不应依赖。
</details>



## D3 · 12-23 周三（上班）

**主题：check-then-act 并发 → 消息至少一次/幂等 → 一致性的取舍。**

| 时间 | 分段题目 | 完成标准 |
|---|---|---|
| 21:00–21:30 | **B：S4 异步消息 + S5 事务一致性** | 各先 60–90 秒口述再看骨架（有余力再展开到 2–3 分钟）：S4 至少一次+消费幂等、分区内顺序、DLQ/积压、outbox；S5 优先本地事务、outbox、saga 补偿、T+1 对账、为什么不用 XA。有余力把 S-V4“已处理未 ack 崩溃”口述一遍。**只记关键词，不逐字背** |
| 21:30–21:40 | 休息 | 离开屏幕 |
| 21:40–22:10 | **A：R5 EntryExitTracker 并发**：[r5-entry-exit](problems/r5-entry-exit/README.md) 限时 30 min | 复现并发 `enter` 只能一个 true；说出 check-then-act 与锁/原子 map 操作；回归 exit 同样原子。只复习当天 R5，不引用其他日期的未学内容 |
| 22:10–22:25 | **C：Quickfire** `Q13–Q16` + `P11`；写错题卡 | 说出 HashSet/LinkedHashSet/TreeSet 顺序与复杂度；fail-fast 用迭代器/removeIf；P11 能解释移除后下一轮 `ConcurrentModificationException` 与为何“删最后一个可能不抛” |
| 22:25 后 | 收尾休息 | 不补新题 |

**R5 前置 3 分钟**：并发只针对同一 employeeId；锁或原子 `putIfAbsent/remove` 保护“检查→写入”整个状态转换；不同员工互不阻塞。Q22/Q24 在后续 D5/D6 再展开，今天先建立这个最小模型。

**穿插点**：今天 R5 的并发、S4 的消息重试和 D2 R1 幂等都围绕“同一操作重复发生”。幂等键、唯一约束、锁分别防什么——并入开头“记忆回路” D3 结束 5 分钟，不再另加时。

**本日实际题目（已直接拆到本段；完整题面/答案在 README 对应标题）**：
- **语言口述 **：Q13 `HashSet`、`LinkedHashSet`、`TreeSet` 有什么区别；Q15 什么是类型擦除？泛型有哪些限制；Q16 泛型通配符 PECS 是什么？泛型数组和数组协变有何区别；Q14 什么是 fail-fast？增强 for 中删除元素为什么会 `ConcurrentModificationException`。
- **输出预测 **：P11 增强 for 中删除元素的结果（小代码先写输出，再展开答案）。

---

### D3 · 本日题目完整答案、要写代码与口述

> 先只按上面的时间和题面独立作答；完成后读这里。答案与代码都属于今天，不需要翻其他章节。

#### D3 Breadth 主题答案：S4 消息 + S5 一致性 + S-V4

##### 1.5  S4  Async & messaging（异步与消息队列）

用消息队列解耦、削峰，并处理重复、顺序和积压。

**开场问法（English）**

> “We're moving policy issuance to an asynchronous flow with a queue. How do you handle duplicate messages, ordering and a backlog?”

##### 本日白板图 B3  消息队列

```mermaid
flowchart LR
    P["Producer / API"] -->|"publish event"| Q["Queue / topic"]
    Q --> C1["Consumer instance 1"]
    Q --> C2["Consumer instance 2"]
    C1 --> D[("Consumer DB")]
    C2 --> D
```

**口述**：生产者把事件发到队列解耦并削峰，多个消费者实例按分区/竞争消费；同一分区内有序，跨分区不保证全局顺序。业务事务与事件用 outbox 保证不丢，消费者用唯一事件 ID 幂等，业务提交后再 ack；失败重试 + DLQ 并监控积压。语义是至少一次，不假设 broker 只投一次。

**3 分钟答法（中文）**

1. 澄清业务事件、吞吐、延迟、顺序、可丢失性。
2. 选型：队列（点对点）vs pub/sub；用 partition key 保证局部顺序。
3. 投递：至少一次 + 消费端幂等（业务唯一键/去重表）。
4. 失败：有限重试 + DLQ + 告警；监控积压与消费速率。
5. 一致性：outbox（本地事务 + 发消息）或 CDC。

**3 分钟口述（English）**

> First I clarify the delivery guarantee and ordering requirements. I publish through an outbox in the same transaction as the write, and make the consumer idempotent with a dedupe key. Poison messages go to a DLQ after bounded retries. The trade-off is extra latency and storage versus losing or duplicating events.

**加分点与易错点**

- DLQ 要有人处理，不能只存着。
- 消息体要版本化，兼容旧消费者。

**追问（基于开场题深挖）**

- **如何避免重复消费？（How do you avoid duplicate consumption?）**

> **→** 按 at-least-once 设计：消费端用 `event_id` 或业务唯一键建去重表/唯一索引，与业务写入放在同一本地事务；或用状态机条件更新（`update ... where status = 'PENDING'`）保证只推进一次。Redis `setnx` 只能当尽力而为的挡板——它和业务写入不在同一事务，Redis 重启、主从切换或内存淘汰后可能丢键，不能替代持久化去重。
>
> **EN｜** Design for at-least-once: the consumer keeps a dedup table or unique index keyed by `event_id` or the business key, written in the same local transaction as the business change; or it uses a state machine with a conditional update (`update ... where status = 'PENDING'`) so it only advances once. A Redis `setnx` is a best-effort first line of defence — it is not in the same transaction as the business write, so a restart, failover or eviction can lose the key; it cannot replace durable deduplication.

- **消息积压怎么办？（What do you do when the queue backs up?）**

> **→** 先分生产突增还是消费变慢：看消费速率、P99、分区数。能并行就扩消费者和分区（并行度上限是分区数），批量拉取、把慢逻辑（外部调用、大事务）挪走；毒消息转 DLQ，别堵队头。扩容后确认下游 DB/依赖没被打爆，并补积压告警阈值。
>
> **EN｜** First separate a producer burst from slow consumption: look at consume rate, P99 and partition count. If it can go parallel, add consumers and partitions — parallelism is capped by partitions — batch the fetch, and move slow work such as external calls and big transactions off the consume path; park poison messages in a DLQ so they do not block the head of the queue. Then confirm the database and downstream are not saturated, and add a backlog alert.

- **如何保证 DB 与消息一致？（How do you keep the DB and the message consistent?）**

> **→** 本地事务 + outbox：业务表和 outbox 记录在同一事务提交，relay 扫表或 CDC 发消息，消费端幂等；绝不“先写库再发消息”。反向（消费后写库）靠去重表 + 事务；再加 T+1 对账比对发送表与业务表，兜住漏发和重发。
>
> **EN｜** A local transaction plus an outbox: the business row and the outbox row commit together, a relay or CDC publishes from the outbox, and consumers are idempotent — never write the database and then publish. The other direction, a consumer writing the database, uses deduplication plus a transaction; a T+1 reconciliation between outbox and business tables catches missed and duplicated publishes.

##### 1.6  S5  Transactions & consistency（事务与一致性）

跨服务/跨存储时，如何保证最终一致。

**开场问法（English）**

> “Application and policy live in two services. How do you guarantee they end up consistent, and what happens when a step fails?”

**3 分钟答法（中文）**

1. 澄清一致性要求、事务边界、失败补偿、对账方式。
2. 单库：ACID + 合适隔离级别；避免长事务。
3. 跨服务：outbox + 事件；saga（编排/协同）+ 补偿。
4. 幂等：业务唯一键、状态机、去重表。
5. 对账：T+1 对账、差异修复、告警。

**3 分钟口述（English）**

> First I clarify which operations must be atomic and which can be eventually consistent. I keep the local write and an outbox in one transaction, then let a saga compensate or a reconciliation job repair drift. I do not use 2PC because it couples availability across services. The trade-off is temporary inconsistency in exchange for availability.

**加分点与易错点**

- 优先本地事务；不要为了“微服务”硬拆事务。
- 补偿操作也要幂等、可重试。
- 状态机限制非法流转，避免重复处理。
- 资金类要保留流水与审计。

**追问（基于开场题深挖）**

- **为什么不用 2PC/XA？（Why not use 2PC/XA?）**

> **→** XA 的提交阶段要求协调者和所有参与者同时可用，一个参与者挂起就长时间持锁阻塞，延迟和运维成本都高。多数业务用“本地事务 + outbox + saga 补偿 + 对账”换可用性。只有资金强一致且无法补偿的环节，才考虑 XA，或干脆把边界收进同一个库。
>
> **EN｜** In XA the commit phase needs the coordinator and every participant available at once; one hung participant blocks the rest while it holds locks, and both latency and operational cost are high. Most systems trade that for local transactions plus an outbox, saga compensation and reconciliation. Use XA only for money-critical steps that cannot be compensated, or better, keep them inside one database.

- **saga 补偿失败怎么办？（What if a saga compensation fails?）**

> **→** 补偿本身要幂等可重试，但必须有限：超限进人工工单，状态机置 `COMPENSATION_FAILED` 且禁止继续推进；对账任务定时扫中间态差异并告警。设计上尽量把补偿做成可逆冲正（写反向流水）而不是删数据，保留审计轨迹。
>
> **EN｜** Compensation must be idempotent and retryable but bounded: after the retry cap, park the case on a manual queue, set the state machine to `COMPENSATION_FAILED` and stop advancing it; a reconciliation job sweeps stuck states and alerts. Design the compensation as a reversible posting — write a reversal entry — rather than a delete, so the audit trail survives.

- **如何做对账与差异修复？（How do you reconcile and repair mismatches?）**

> **→** 日切后拉上游流水/对账单，按业务号 join 本地流水，把差异分类：我方有他方无、金额不符、状态不符；可幂等重放的差异自动修复，大额或可疑差异转人工。差异率和账龄进看板；前提是每笔操作都有唯一业务号且可重放。
>
> **EN｜** After the cut-off, pull the upstream ledger and join it to local transactions by business key, then classify the differences: we have it and they do not, amount mismatch, status mismatch. Idempotent differences are replayed automatically; large or suspicious ones go to a human. Diff rate and age go on a dashboard; the prerequisite is a unique business id on every operation and replayable processing.

###### S-V4  消息：消费者已处理但还没 ack 就崩溃

**题目**：消费者完成扣款后、提交 offset/ack 前崩溃，消息会被重投。怎么保证不重复处理？为什么不能直接在数据库事务里发消息？

**English:** A consumer completes the debit but crashes before committing its offset/ack, so the message is redelivered. How do you guarantee it is not processed twice? Why can't you simply publish the message inside the database transaction?

**答题要点**

- 主流语义是 at-least-once：消息可能重复，所以效果必须是 effectively-once / 幂等处理，而不是假设 broker 绝不重投。
- 消费事务内用唯一约束记录 `messageId`/业务幂等键，并在同一本地事务完成业务更新和去重标记；重复消息撞唯一键就跳过并 ack。提交成功后再 ack；提交前崩溃则业务和去重一起回滚，重投后可正常处理一次。
- 顺序只保证到分区/队列：以 `paymentId` 等业务键做分区键，同一实体进同一分区；全局顺序要付很大代价。
- 不能在数据库事务内直接发消息：数据库与 broker 没有共同事务，可能出现“消息发出但 DB 回滚”（消费者处理了不存在的事）或“DB 提交但发送失败”（丢事件）。还可能拉长事务持锁。
- 用 transactional outbox：业务更新和待发事件同库同事务，提交后中继至少一次投递到 broker；消费端再接幂等去重。

> **中**：消息系统通常至少一次，所以消费者在同一个本地事务里写业务变更和消息去重记录，靠唯一约束保证重复消息只生效一次，提交后再 ack；崩溃重投会看到已处理。事务里直接发消息是双写，两边无法同时成功或回滚，容易丢事件或发幽灵事件，应用 outbox 解决。
>
> **EN**: Messaging is usually at-least-once, so the consumer records the processed message ID with its business update in one local transaction, using a unique constraint to make redelivery a no-op, then acks after commit. Directly publishing inside the database transaction is a dual write: one side can succeed while the other fails, producing lost or phantom events. I would use a transactional outbox and drive delivery from committed data.


#### D3 编码答案：R5 进出记录器并发

##### 2.10  R5  进出记录器并发（Entry/exit concurrency）· 修 bug

Entry/Exit Tracker 在并发刷卡时出现重复 IN 被接受、状态被覆盖。现有实现是 check-then-act。

**开场问法（English）**

> “Two requests hit the same badge reader at once and we end up with an entry that has no unlock. Where's the race, and how do you fix it?”
>
> **→** `check-then-act` 不是原子操作；用 `ConcurrentHashMap.putIfAbsent/remove` 或 DB 唯一约束，让状态流转一步完成。
>
> **EN｜** It is a check-then-act race. Replace it with atomic `putIfAbsent`/`remove` on a concurrent map, or a database unique constraint, so the state transition happens in one step.

**现有代码（节选）**

**R5Before.java**

```java
package com.example.access;

import java.util.HashMap;
import java.util.Map;

/**
 * Tracks whether an employee is currently inside the office.
 * IN is accepted only when the employee is outside; OUT only when inside.
 */
public class EntryExitTracker {

    private final Map<String, Boolean> inside;

    public EntryExitTracker() {
        this(new HashMap<>());
    }

    EntryExitTracker(Map<String, Boolean> inside) {
        this.inside = inside;
    }

    public boolean enter(String employeeId) {
        if (Boolean.TRUE.equals(inside.get(employeeId))) {
            return false;
        }
        inside.put(employeeId, true);
        return true;
    }

    public boolean exit(String employeeId) {
        if (!Boolean.TRUE.equals(inside.get(employeeId))) {
            return false;
        }
        inside.put(employeeId, false);
        return true;
    }

    public boolean isInside(String employeeId) {
        return Boolean.TRUE.equals(inside.get(employeeId));
    }
}
```

**问题**

- `if (inside) ... put` 不是原子操作；两个并发 IN 都可能看到 false。
- `HashMap` 不是线程安全的；并发写可能丢数据/死循环（JDK 8 前）。
- 同一员工的状态更新没有顺序保证。
- 只有内存状态，进程重启会丢；审计需要另存日志。

**最小修改**

**R5After.java**

```java
package com.example.access;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EntryExitTracker {

    private final Map<String, Boolean> inside;

    public EntryExitTracker() {
        this.inside = new ConcurrentHashMap<>();
    }

    // 保留测试注入入口：复制到并发 Map，避免调用方持有/传入非线程安全 Map。
    EntryExitTracker(Map<String, Boolean> inside) {
        this.inside = new ConcurrentHashMap<>(inside);
    }

    public boolean enter(String employeeId) {
        return inside.putIfAbsent(employeeId, Boolean.TRUE) == null;
    }

    public boolean exit(String employeeId) {
        return inside.remove(employeeId, Boolean.TRUE);
    }

    public boolean isInside(String employeeId) {
        return Boolean.TRUE.equals(inside.get(employeeId));
    }
}
```

这里的包级构造器必须保留：`EntryExitTrackerTest` 用一个在 `get()` 后短暂 sleep 的 Map 注入并放大竞态，删掉会导致测试无法编译。After 不能直接保存传入的 `HashMap`：它本身不是线程安全的，而且该测试的延迟只发生在外部 Map 的 `get()` 上；复制进 `ConcurrentHashMap` 后，`putIfAbsent`/`remove(key, value)` 才真正原子。JDK 的 `HashMap.putIfAbsent` 也不是可直接依赖的并发原子操作；不要依赖 `Map` 默认方法提供的 get+put。生产路径的无参构造器也使用 `ConcurrentHashMap`。

**补测试**

- 10 个线程同时 IN：只有 1 个返回 true。
- 未 IN 就 OUT：返回 false；IN→OUT→IN 正常。
- 并发 IN/OUT 交替：状态不丢、不出现负数。
- 重启恢复：需要 DB/审计日志重建（追问）。

> **→** 这是 check-then-act 竞态：两个并发 IN 都可能读到“不在里面”。修法是用 `ConcurrentHashMap.putIfAbsent` 做进入、`remove(key, value)` 做离开，让状态流转一步完成，不依赖外部锁。
>
> **EN｜** It is a check-then-act race: two concurrent entries can both read "outside". I make the transition atomic with `putIfAbsent` for enter and `remove(key, value)` for exit, so no external lock is needed.

**口述（60 秒）**

> **中**：并发测试里两个进入都成功；根因是 check-then-act。修法是用 putIfAbsent 做进入、remove(key, value) 做离开，让判断和写入成为一次原子操作。
>
> **EN**：Two concurrent entries both succeed — that is check-then-act. I make enter a putIfAbsent and exit a remove(key, value), so the check and the write are one atomic operation.


#### D3 语言题答案

**Q13 `HashSet`、`LinkedHashSet`、`TreeSet` 有什么区别？**

**English:** What are the differences among `HashSet`, `LinkedHashSet`, and `TreeSet`?

**口述要点**：`HashSet` 基于哈希，平均 O(1) 增删查，不保证顺序；`LinkedHashSet` 额外维护双向链表，保留插入顺序，仍平均 O(1)；`TreeSet` 基于红黑树，按自然顺序或 Comparator 排序，增删查 O(log n)，可做范围/最值查询，元素必须可比较且不能用 `equals` 判定唯一，而由比较器结果 0 决定。对应 Map 为 `HashMap`、`LinkedHashMap`、`TreeMap`。需要确定性输出时可用 `LinkedHashSet` 或显式排序。

**English cue:** Hash sets trade ordering for expected O(1); linked-hash sets preserve insertion order; tree sets keep sorted order at O(log n).

**Q14 什么是 fail-fast？增强 for 中删除元素为什么会 `ConcurrentModificationException`？**

**English:** What is fail-fast, and why does removing an element in an enhanced `for` loop throw `ConcurrentModificationException`?

**口述要点**：`ArrayList`、`HashMap` 等常见集合的迭代器用修改计数检测结构性修改，发现迭代器之外修改就抛 `ConcurrentModificationException`，叫 fail-fast，不是线程安全保证。增强 for 底层用迭代器，遍历时直接 `list.remove(x)` 会让下一轮 `next()` 检测到。单线程可用 `iterator.remove()`、`removeIf`、Stream 生成新集合或收集后批量删；并发可用 `ConcurrentHashMap`（弱一致迭代器、不抛 CME，但也不提供快照）。

**陷阱**：CME 不等于一定有并发线程，也可能是单线程遍历中修改；`CopyOnWriteArrayList` 适合读多写少，迭代看旧快照，写代价大。

**English cue:** Fail-fast iterators detect structural changes and throw `ConcurrentModificationException`; remove through the iterator or `removeIf`.

**Q15 什么是类型擦除？泛型有哪些限制？**

**English:** What is type erasure, and what are the limitations of generics?

**口述要点**：Java 泛型主要用于编译期类型检查，字节码中类型参数大多被擦除为其上界或 `Object`，并在需要处插入转换/桥方法。因此运行时 `new ArrayList<String>()` 和 `new ArrayList<Integer>()` 是同一个原始类型；不能 `new T()`、`new T[]`、`instanceof List<String>`，不能用类型参数创建静态字段/数组，也可能因擦除后签名冲突无法重载。需要运行时类型令牌可传 `Class<T>`，需要数组可用 `(T[]) new Object[]` 配合封装并谨慎处理，或用集合/工厂。

**English cue:** Generics are checked at compile time and mostly erased at runtime, which is why `new T()` and parameterized `instanceof` are illegal.

**Q16 泛型通配符 PECS 是什么？泛型数组和数组协变有何区别？**

**English:** What is the PECS rule for generic wildcards, and how do generic arrays differ from covariant arrays?

**口述要点**：PECS：Producer Extends，Consumer Super。`List<? extends Number>` 是数字生产者，可以读出为 Number，但不能写入具体子类型（只能写 null）；`List<? super Integer>` 是整数消费者，可以加入 Integer，读出来只能当 Object。`List<Object>` 与 `List<?>` 不同：后者几乎只读。Java 数组协变，`String[]` 是 `Object[]` 子类，存入 Integer 运行时 `ArrayStoreException`；泛型不变，编译期即阻止，所以更安全。比较器 `Comparator<? super T>` 正是消费者例子。

**English cue:** Use `extends` for producers you read from and `super` for consumers you write to; arrays are covariant but generics are invariant.

---

#### D3 输出预测：P11 增强 for 中删除元素

**P11 增强 for 中删除元素的结果**

**English:** Removing elements from an enhanced `for` loop

```java
List<Integer> values = new ArrayList<>(List.of(1, 2, 3));
for (Integer value : values) {
    if (value == 1) {
        values.remove(value);
    }
}
System.out.println(values);
```

<details>
<summary>答案与原因</summary>

不会打印出最终列表，而是在移除 1 后的下一次迭代抛出 `ConcurrentModificationException`。增强 for 使用迭代器，`values.remove` 修改了结构计数；注意若移除的是最后一个元素可能来不及触发异常，所以“有时不抛”不代表正确。正确写法为 `values.removeIf(value -> value == 1)` 或使用迭代器的 `remove()`；结果 `[2, 3]`。
</details>



## D4 · 12-24 周四（上班 · 补课：Account Ledger + Quickfire A）

**目标**：把错过的 T1 纯 Java 渐进题与语言对象基础补回来；先做 Quickfire A（含 BigDecimal 要点），再做 AccountLedger。原恢复日 S8/S-V7、Q17–Q19 本轮不排，主线下一天直接进入 D5。

| 时间 | 分段题目 | 完成标准 |
|---|---|---|
| 21:00–21:35 | **A · Quickfire A（T1 语言，补课）**：`Q1–Q6` + `P1/P2/P5` | 对象相等/hashCode/String 常量池/final/finally/值传递/不可变；P1、P2、P5 先写输出再对解析（答案见本日 D4 下方）。先看 BigDecimal scale/compareTo 再进入代码 |
| 21:35–21:45 | 休息 | 离开屏幕 |
| 21:45–22:25 | **B · D1 Account Ledger（T1，补课）**：[d1-account-ledger](problems/d1-account-ledger/README.md)，40 min | 基线 6 条绿；取款边界 `>` 修复、本账户 DEPOSIT 均值、幂等/原子/不超扣 transfer 三阶段；Starter 已有 record/Stream，可先读懂或改用循环，不因语法卡住（答案见本日 D4 下方） |
| 22:25 后 | 休息 | 写错题卡；S8 是本轮未排选读，不在今天预习、不额外加时 |

**本日实际题目（完整题面/答案就在本日下方）**：
- D1 Account Ledger 三阶段：取款边界、只统计本账户 DEPOSIT 的均值、幂等/原子 transfer。
- Q1–Q6 与 P1/P2/P5，完整内容见本日 D4 答案段。

### D4 · 本日题目完整答案、要写代码与口述

> 先只按上面的时间和题面独立作答；完成后读这里。答案与代码都属于今天，不需要翻其他章节。

#### D4 语言题答案：Quickfire A

**Q1 `==` 和 `equals` 有什么区别？**

**English:** What is the difference between `==` and `equals`?

**口述要点**：`==` 对基本类型比较值，对引用比较是否指向同一个对象；`equals` 是方法，默认 `Object.equals` 也是引用比较，类可以按业务状态重写。`String`、包装类型和 `record` 重写了值语义。比较业务值时用 `equals`，需要“是否为同一实例”才用 `==`；判空用 `Objects.equals(a, b)` 或先查 null。

**陷阱**：`new String("a") == "a"` 为 false；包装类型 `==` 在缓存范围外为 false；枚举本应用 `==`；重写 `equals` 必须同时重写 `hashCode`。

**English cue:** `==` compares primitive values or reference identity; `equals` compares logical equality and should be used for value objects.

**Q2 `equals` / `hashCode` 的契约是什么？为什么可变 key 危险？**

**English:** What is the `equals`/`hashCode` contract, and why are mutable keys dangerous?

**口述要点**：`equals` 要满足自反、对称、传递、一致；对任何非 null 的 x，`x.equals(null)` 必须返回 false；若 `a.equals(b)` 为 true，则 `a.hashCode() == b.hashCode()`；哈希相同不要求相等，碰撞由 `equals` 区分。`HashMap`/`HashSet` 先用哈希定位桶，再用 `equals` 找 key。如果 key 入桶后修改了参与 `equals`/`hashCode` 的字段，哈希或比较结果变化，就可能查不到、删不掉或出现重复。

**陷阱**：只重写 `equals` 不重写 `hashCode`，相等对象可能进不同桶；用可变 `List` 或可变业务对象做 key；`equals` 参数类型错写成自定义类导致重载而非重写，应加 `@Override`。`record` 会按全部组件生成两者，是好的值对象起点。

**English cue:** Equal objects must have equal hash codes, and hash-map keys must stay stable while they are in the map.

**Q3 为什么 String 不可变？字符串常量池是什么？**

**English:** Why is `String` immutable, and what is the string constant pool?

**口述要点**：`String` 是 final 类，内部存储不对外暴露修改途径；`substring`、`concat`、`replace`、`trim` 等返回新对象。不可变带来可安全共享、可作为 HashMap key、多线程无需同步、可缓存哈希和常量池复用。字面量 `"java"` 在常量池复用，编译期常量拼接会被折叠；`new String(...)` 创建新的堆对象，运行时拼接也产生新字符串，内容相等但 `==` 未必相同。

**陷阱**：`==` 比较 String 看的是引用，内容比较用 `equals`；循环里 `s += x` 会反复创建对象，用 `StringBuilder`；不可变不代表无内存开销。`final` 引用仍可指向可变对象。

**English cue:** Strings are immutable and literals are interned, so compare their contents with `equals`, not `==`.

**Q4 `final`、`finally`、`finalize` 分别是什么？**

**English:** What are `final`, `finally`, and `finalize`?

**口述要点**：`final` 是修饰符：变量不可再次赋值、方法不可重写、类不可继承；`final` 引用只固定指向谁，不代表对象内部不可变。`finally` 是异常处理块，用于清理，通常总会执行；但 `try-with-resources` 更安全地管理可关闭资源。`finalize` 是旧的 GC 回收前钩子，已废弃、不保证及时或一定执行，不应依赖。`finally` 中写 `return`/`throw` 会覆盖原返回值或吞掉原异常，应避免。

**English cue:** `final` restricts reassignment, overriding or inheritance; `finally` is for cleanup; `finalize` is deprecated and must not be relied on.

**Q5 Java 是值传递还是引用传递？**

**English:** Does Java pass arguments by value or by reference?

**口述要点**：Java 永远是值传递。基本类型传值副本；对象参数传的是引用副本。方法内给参数重新赋值只改变局部副本，不影响调用者变量指向；但通过这个引用修改对象状态，调用者能看到，因为两边指向同一对象。`String`、包装类型不可变，所以看起来像“不改原值”。

**陷阱**：想用方法交换两个对象引用，Java 做不到通过简单 `swap(a,b)` 实现；需要交换容器内容、返回封装结果或数组。说“对象是引用传递”不准确，正确表述是“引用按值传递”。

**English cue:** Java is always pass-by-value; for objects, the copied value is the reference, so mutating the object is visible but reassigning the parameter is not.

**Q6 如何设计不可变对象？`List.copyOf`、`unmodifiableList` 与 `Stream.toList()` 有何区别？**

**English:** How do you design an immutable object, and how do `List.copyOf`, `unmodifiableList`, and `Stream.toList()` differ?

**口述要点**：类设为 final 或限制继承，字段 private final，不提供修改器，构造时完成防御性拷贝，getter 不泄漏内部可变集合/数组，必要时返回副本。`Collections.unmodifiableList(list)` 是不可修改的**视图**，原 list 变化会反映出来；`List.copyOf(list)` 拍不可变快照，不随后续改动变化，且拒绝 null 元素；Java 16+ `stream.toList()` 返回不可修改列表，但允许 null 元素。不可变对象天然线程安全、适合做 key 和共享，代价是每次修改要新建。

**陷阱**：`final` 只保证引用不变；`record` 只做浅层不可变，若组件是可变的 `List`/数组仍可能被改，应在紧凑构造器拷贝；`Arrays.asList` 大小固定但元素可 set；`List.of` 不可变且拒绝 null。

**English cue:** Immutability requires final references plus defensive copies; an unmodifiable view is not the same as an immutable snapshot.

---

###### D4 输出预测：P1 / P2 / P5

**P1 包装类型缓存**

**English:** Primitive wrapper caching

```java
Integer a = 127, b = 127;
Integer c = 128, d = 128;
System.out.println((a == b) + " " + (c == d) + " " + (c.intValue() == d.intValue()));
```

<details>
<summary>答案与原因</summary>

`true false true`。自动装箱对 `byte` 范围的整数使用缓存 `-128..127`，所以 `a == b` 为同一缓存对象；128 超出范围通常各建一个对象，引用不等；拆箱后比较基本值相等。
</details>

**P2 字符串引用**

**English:** String references

```java
String a = "java";
String b = "ja" + "va";
String c = new String("java");
String d = "ja";
d = d + "va";
System.out.println((a == b) + " " + (a == c) + " " + (a == d) + " " + a.equals(d));
```

<details>
<summary>答案与原因</summary>

`true false false true`。`a` 与编译期常量折叠的 `b` 指向常量池同一对象；`new String` 和运行时拼接的 `d` 不是那个对象；`equals` 比内容所以最后为真。
</details>

**P5 BigDecimal 的 equals 与 compareTo**

**English:** BigDecimal `equals` vs. `compareTo`

```java
BigDecimal a = new BigDecimal("1.0");
BigDecimal b = new BigDecimal("1.00");
System.out.println(a.equals(b));
System.out.println(a.compareTo(b));
```

<details>
<summary>答案与原因</summary>

`false` 和 `0`。`BigDecimal.equals` 同时比较数值和 scale，`1.0` 与 `1.00` 数值同但 scale 不同；`compareTo` 只比数值。因此测试金额时想忽略 scale 用 `compareTo`/AssertJ `isEqualByComparingTo`，但 D1 的返回接口故意约定 scale 为 2，就应同时验证规范格式。
</details>


#### D4 编码答案：D1 Account Ledger 完整复盘与参考源码

**English ticket:** Complete three work items on `AccountLedger` while preserving existing behavior: (1) fix withdrawals so the full available balance can be withdrawn and an overdraw is rejected without changing state; (2) implement `averageDepositCents(accountId)` as the average of that account's `DEPOSIT` entries only, rounded to two decimal places with `HALF_UP`, returning `0.00` when there are none; (3) implement `transfer(transferId, fromAccountId, toAccountId, amountCents)` with the documented validation order, idempotent replay and conflict checks, immutable receipts, ordered `TRANSFER_OUT` then `TRANSFER_IN` entries, and all-or-nothing failure semantics. Failed calls must not reserve IDs; existing signatures and behavior must stay compatible.

###### 2. D1 · Account Ledger

**Stage 1：取款边界**

根因在 `withdraw` 的余额比较：

```java
// 起始：余额正好等于取款额也被当成透支
if (amountCents >= available) {
    throw new IllegalArgumentException("Insufficient funds");
}

// 修复：只有取款额严格大于可用余额才拒绝
if (amountCents > available) {
    throw new IllegalArgumentException("Insufficient funds");
}
```

为什么不能写成 `available - amountCents >= 0` 之类再判断？在当前 `long` 取值范围和“正金额、不允许透支”的约束下结果等价，但直接比较意图更清楚，也避免先做减法再解释负余额。更一般的整数溢出风险应在解析金额或 `Math.subtractExact` 层处理。

取款成功后再追加 `WITHDRAWAL` 流水；`balanceCents` 通过 `signedAmountCents()` 汇总：`DEPOSIT`、`TRANSFER_IN` 为正，`WITHDRAWAL`、`TRANSFER_OUT` 为负。因此取到 0 后余额自然为零，后续任何正金额取款都会被拒绝，其他账户不受影响。

**回归重点**：超额取款失败后余额和流水不变；失败的 `entryId` 没有写入，之后可以重新使用；全绿不等于只改 Stage1 文件，基线六条必须一直绿。

**Stage 2：`averageDepositCents`**

参考做法分三步：

1. `getAccount(accountId)` 先验证存在性。
2. 在同一轮 Stream 中同时过滤 `accountId` 和 `entry.type() == DEPOSIT`，得到本次统计的精确集合。
3. 空集合返回 `BigDecimal.ZERO.setScale(2)`；否则把每笔整数分转成 `BigDecimal.valueOf(long)`，求和后除以笔数，`scale = 2`、`RoundingMode.HALF_UP`。

```java
BigDecimal total = deposits.stream()
        .map(entry -> BigDecimal.valueOf(entry.amountCents()))
        .reduce(BigDecimal.ZERO, BigDecimal::add);
return total.divide(BigDecimal.valueOf(deposits.size()), 2, RoundingMode.HALF_UP);
```

**易错点**：

- 先对全账本求平均再按账户过滤，或分母用了该账户全部流水笔数，会把取款、转账也当分母。
- `mapToLong(...).average().orElse(0)` 得到 `double`，二进制浮点无法精确表示所有十进制金额，不适合这里的金额契约。
- `BigDecimal.ROUND_HALF_EVEN` 会把 `100.005` 舍成 `100.00`；这里业务明确要 `HALF_UP → 100.01`。测试用 200 笔合计 20,001 分专门区分两者。
- 只返回 `BigDecimal.ZERO` 虽数值相等，但 scale 是 0；本契约要求 `0.00`。测试用 `isEqualTo(new BigDecimal("0.00"))` 同时检查数值和 scale。
- 只返回该账户存款的平均值：A 的三笔存款和 B 的大额存款互不影响。转账款属于其他类型，也不应进入分母。

**Stage 3：幂等、原子的 `transfer`**

参考实现的检查顺序很重要：

```text
1. 基本输入合法性（transferId/from/to 非空白，amount > 0）
2. transfersById 命中？
   ├─ 命中且三元组完全相同：return 原回执（不再查余额、不再写流水）
   └─ 命中但 payload 不同：抛 IllegalStateException
3. 仅新 transferId：源、目标存在；不得同账户；余额充足
4. 在写入任何一边之前验证目标账户 credit 不溢出
5. 追加源 TRANSFER_OUT，再追加目标 TRANSFER_IN
6. 保存并返回不可变 TransferReceipt
```

**为什么先查幂等记录再查余额？**

假设初始 100.00，成功转出 60.00，之后源账户又把剩余 40.00 花掉。网络重试同一个成功请求时，源余额已经是 0。如果先查“余额够不够”，就会把原本已经成功的转账回报为失败，客户端可能误以为没转；正确语义是返回第一次成功的结果，不产生第二次资金移动。这与 F1 “退款后余额已为 0，重试同一退款仍成功返回原记录”是同一个幂等原则。

**为什么冲突检查也先于账户、余额校验？**

基本格式和正金额先校验，随后一个已占用的 `transferId` 只能代表原来的请求。若改金额、改目标、反向转或换源账户，即使用新 payload 看起来合法或余额也够，仍是客户端错误重用幂等键，应 `IllegalStateException`；不能因为新 payload 余额不足就变成另一种错误。参考实现和验收测试都固定了这个顺序。

**失败原子性与 ID**：

- 先完成全部校验，再调用 `appendEntry` 写第一条；两账户余额不足、同账户等失败都不会走到写入。
- `Math.addExact(balanceCents(toAccountId), amountCents)` 的结果虽未保存，目的是在写入前触发可能的 `ArithmeticException`，避免只有源扣款而目标入账溢出。
- 自动流水 ID 用递增序号 `auto:1`、`auto:2`……；若调用者已经用了同名 entryId，就循环跳过，故不会覆盖外来流水，也不会产生重复键。测试不依赖具体格式，只通过回执读 ID。
- `TransferReceipt` 的紧凑构造器执行 `entries = List.copyOf(entries)`；`List.of(out, in)` 已按源出、目标入固定顺序。
- 失败的新 `transferId` 不会写入 `transfersById`，因此不占位。只有两条流水都追加成功后才存回执。

**并发延伸口述**：当前练习单线程。生产中要让幂等检查与余额扣减处于同一原子边界：数据库事务中用唯一约束 `(tenant/from, transfer_id)` 或幂等表防并发重复，用条件更新 `UPDATE ... WHERE balance >= ?`、行锁或乐观版本防超扣；两账户按固定顺序加锁避免死锁；提交后再返回。进程内锁只对单实例有效。

**D1 常见错误清单**

- 把余额比较写成 `<=` 导致超额一分钱被允许，或仍保留 `>=`。
- 均值分母取“所有存款总数”而不是该账户存款笔数；空存款返回 `null` 或抛除零。
- `transferId` 只在目标账户范围去重，或成功后未持久记住回执导致第二次重试无法判断 payload。
- 先写源扣款再检查目标是否合法/余额是否足够，失败留下单边账。
- 把 `TRANSFER_IN` 当作 `DEPOSIT` 参与均值；或让幂等重试再追加一对流水。
- 用可变 `List` 暴露回执；用 `==` 比较金额以外的引用对象；用 `double` 记账。

**D1 60 秒中文口述**

> 我先跑了基线测试，Stage 1 的问题是取款用 `>=` 判断余额，导致全额取款被误判为透支；改成只拒绝严格大于余额的取款，并回归旧测试。Stage 2 先确认账户存在，再只筛该账户的 `DEPOSIT`，空集合返回两位小数的零，非空用 `BigDecimal` 求和后按两位 `HALF_UP` 相除；取款和转账不进分子分母。Stage 3 先做基本校验，再查转账 ID：相同 payload 直接返回原回执，即使源余额已不足；不同 payload 抛冲突。新转账验证双账户、不同账户和余额后，先写源出账再写目标入账，最后保存不可变回执；任何失败都不留半条流水。当前单线程，生产上需要事务、唯一幂等键、条件更新和固定加锁顺序。

**D1 60-second English version**

> I started by running the baseline suite. Stage 1 had an off-by-one boundary: withdrawals used `>=`, so withdrawing the exact available balance was rejected as an overdraft. I changed it to reject only amounts strictly greater than the balance and kept all old tests green. For Stage 2, I first validate the account, then count only that account's `DEPOSIT` entries. An empty set returns zero with scale two; otherwise I sum with `BigDecimal` and divide by the number of deposits using scale two and `HALF_UP`. Withdrawals and transfers never enter the numerator or denominator. For Stage 3, I validate inputs, then look up the transfer ID. The same payload returns the original receipt even if the source is now short; a different payload is a conflict. A new transfer checks both accounts, rejects self-transfer and insufficient funds, then appends one outgoing and one incoming entry before saving an immutable receipt. Failed calls leave no partial state. The drill is single-threaded; in production I would use a transaction, a unique idempotency key, conditional balance updates, and a consistent lock order.

---

###### 5.5.1  D1 参考源码：`AccountLedger.java`

以下是已通过全部 16 条验收测试的参考实现；只在独立完成或卡住后对照。

```java
package com.example.ledger;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * In-memory account ledger supporting balances, deposit averages and
 * idempotent transfers.
 */
public final class AccountLedger {

    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private final Map<String, LedgerEntry> entriesById = new LinkedHashMap<>();
    private final Map<String, TransferReceipt> transfersById = new LinkedHashMap<>();
    private long nextGeneratedEntryNumber = 1;

    public Account openAccount(Account account) {
        Objects.requireNonNull(account, "account");
        if (accounts.containsKey(account.accountId())) {
            throw new IllegalArgumentException("Account already exists: " + account.accountId());
        }
        accounts.put(account.accountId(), account);
        return account;
    }

    public Account getAccount(String accountId) {
        Objects.requireNonNull(accountId, "accountId");
        Account account = accounts.get(accountId);
        if (account == null) {
            throw new NoSuchElementException("Unknown account: " + accountId);
        }
        return account;
    }

    public LedgerEntry deposit(String entryId, String accountId, long amountCents) {
        return postCallerEntry(entryId, accountId, EntryType.DEPOSIT, amountCents);
    }

    public LedgerEntry withdraw(String entryId, String accountId, long amountCents) {
        if (entryId == null || entryId.isBlank()) {
            throw new IllegalArgumentException("entryId is required");
        }
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents must be positive");
        }
        getAccount(accountId);
        if (entriesById.containsKey(entryId)) {
            throw new IllegalArgumentException("Entry already exists: " + entryId);
        }
        long available = balanceCents(accountId);
        // Only an amount strictly greater than the available balance is an overdraft.
        if (amountCents > available) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        return appendEntry(entryId, accountId, EntryType.WITHDRAWAL, amountCents);
    }

    public long balanceCents(String accountId) {
        getAccount(accountId);
        long balance = 0;
        for (LedgerEntry entry : entriesById.values()) {
            if (entry.accountId().equals(accountId)) {
                balance = Math.addExact(balance, entry.signedAmountCents());
            }
        }
        return balance;
    }

    public List<LedgerEntry> entriesFor(String accountId) {
        getAccount(accountId);
        return entriesById.values().stream()
                .filter(entry -> entry.accountId().equals(accountId))
                .toList();
    }

    public BigDecimal averageDepositCents(String accountId) {
        getAccount(accountId);
        List<LedgerEntry> deposits = entriesById.values().stream()
                .filter(entry -> entry.accountId().equals(accountId))
                .filter(entry -> entry.type() == EntryType.DEPOSIT)
                .toList();
        if (deposits.isEmpty()) {
            return BigDecimal.ZERO.setScale(2);
        }
        BigDecimal total = deposits.stream()
                .map(entry -> BigDecimal.valueOf(entry.amountCents()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return total.divide(BigDecimal.valueOf(deposits.size()), 2, RoundingMode.HALF_UP);
    }

    public TransferReceipt transfer(String transferId, String fromAccountId,
                                    String toAccountId, long amountCents) {
        if (transferId == null || transferId.isBlank()) {
            throw new IllegalArgumentException("transferId is required");
        }
        if (fromAccountId == null || fromAccountId.isBlank()) {
            throw new IllegalArgumentException("fromAccountId is required");
        }
        if (toAccountId == null || toAccountId.isBlank()) {
            throw new IllegalArgumentException("toAccountId is required");
        }
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents must be positive");
        }

        // A retry is checked before affordability: the original success stays a success
        // even if later activity has reduced the source balance.
        TransferReceipt existing = transfersById.get(transferId);
        if (existing != null) {
            boolean samePayload = existing.fromAccountId().equals(fromAccountId)
                    && existing.toAccountId().equals(toAccountId)
                    && existing.amountCents() == amountCents;
            if (samePayload) {
                return existing;
            }
            throw new IllegalStateException(
                    "Transfer ID already used with a different payload: " + transferId);
        }

        getAccount(fromAccountId);
        getAccount(toAccountId);
        if (fromAccountId.equals(toAccountId)) {
            throw new IllegalArgumentException("Source and destination accounts must differ");
        }
        long available = balanceCents(fromAccountId);
        if (amountCents > available) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        // Check credit overflow before writing either side so a failed call cannot leave
        // only half of the transfer in the ledger.
        Math.addExact(balanceCents(toAccountId), amountCents);

        LedgerEntry out = appendEntry(nextGeneratedEntryId(), fromAccountId,
                EntryType.TRANSFER_OUT, amountCents);
        LedgerEntry in = appendEntry(nextGeneratedEntryId(), toAccountId,
                EntryType.TRANSFER_IN, amountCents);
        TransferReceipt receipt = new TransferReceipt(
                transferId, fromAccountId, toAccountId, amountCents, List.of(out, in));
        transfersById.put(transferId, receipt);
        return receipt;
    }

    private String nextGeneratedEntryId() {
        String candidate;
        do {
            candidate = "auto:" + nextGeneratedEntryNumber++;
        } while (entriesById.containsKey(candidate));
        return candidate;
    }

    private LedgerEntry postCallerEntry(String entryId, String accountId,
                                        EntryType type, long amountCents) {
        if (entryId == null || entryId.isBlank()) {
            throw new IllegalArgumentException("entryId is required");
        }
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents must be positive");
        }
        getAccount(accountId);
        if (entriesById.containsKey(entryId)) {
            throw new IllegalArgumentException("Entry already exists: " + entryId);
        }
        return appendEntry(entryId, accountId, type, amountCents);
    }

    private LedgerEntry appendEntry(String entryId, String accountId,
                                    EntryType type, long amountCents) {
        LedgerEntry entry = new LedgerEntry(entryId, accountId, type, amountCents);
        entriesById.put(entryId, entry);
        return entry;
    }
}
```


#### D4 选读（本轮未排）：S8 安全 + S-V7

##### 1.9  S8  Auth & security（认证与安全）

认证、授权、数据保护和审计。

**开场问法（English）**

> “How would you authenticate and authorize partners calling this API, and how do you revoke access quickly?”

**3 分钟答法（中文）**

1. 澄清调用方是用户、服务/机器还是租户，以及会话、权限模型、合规要求。
2. 认证：机器对机器用 OAuth2 client credentials 发短时 access token（通常不发 refresh token）或 mTLS；用户侧用 OIDC/session/JWT，并设计过期、刷新、撤销。
3. 授权：RBAC/ABAC；资源级权限；最小权限。
4. 数据：TLS、PII 加密/脱敏、审计日志、密钥管理。
5. 防护：输入校验、限流、CSRF/XSS、越权测试。

**3 分钟口述（English）**

> First I clarify who calls the API — users, machines or partner tenants — and what they may access. For machine-to-machine calls I use OAuth2 client credentials with short-lived access tokens and no refresh token, or mTLS when stronger client authentication is required. For user-facing flows I use short-lived JWTs with refresh tokens. Authorization is enforced on the server with scopes or RBAC, and tenant scoping is applied in the query itself. To revoke access quickly, I keep a `jti` denylist entry that expires with the token, or bump a per-user `token_version` on logout or password change. PII is encrypted at rest and masked in logs. The trade-off is stateless scalability versus immediate revocation and operational complexity.

**加分点与易错点**

- 日志不要打印 PII/token。
- 审计日志要不可篡改、可检索。

**追问（基于开场题深挖）**

- **JWT 如何撤销？（How do you revoke a JWT?）**

> **→** 短 TTL（5–15 min）+ refresh token；撤销时把 `jti` 写入 Redis 黑名单（TTL 到 token 过期），或在用户维度维护 `token_version`，改密/登出时 +1，校验时比对。黑名单是有状态的，但只存短窗口；安全要求高就用不透明 token + 服务端 session。
>
> **EN｜** Short TTLs of 5–15 minutes plus a refresh token. To revoke, put the `jti` on a Redis denylist with a TTL equal to the token's remaining life, or keep a per-user `token_version` and bump it on password change or logout, checking it on every request. A denylist is stateful, but only for a short window; if that is too much, use opaque tokens with server-side sessions.

- **如何防止越权？（How do you prevent broken access control?）**

> **→** 每个查询强制带归属条件：`where id = :id and tenant_id = :tenantId`，在 DAO/Repository 层统一加，不能只靠前端隐藏或网关判断。角色/属性权限在服务端判定，敏感操作二次校验；测试用不同租户、不同角色的 token 跑越权用例，ID 用不可枚举的 UUID。
>
> **EN｜** Every query carries ownership explicitly — `where id = :id and tenant_id = :tenantId` — enforced in the DAO or repository layer, not by hiding buttons in the UI or trusting the gateway. Role and attribute checks run on the server, with a second check for sensitive operations; test with tokens from other tenants and roles, and use non-enumerable UUIDs for ids.

- **敏感数据如何加密/脱敏？（How do you encrypt or mask sensitive data?）**

> **→** 传输用 TLS；存储对 PII 做应用层字段加密（KMS 管密钥、AES-GCM，密文带版本号便于轮换），或列级 TDE。日志与响应默认脱敏（`138****0000`、卡号后四位），只对必要角色展示明文；密钥轮换、访问审计，PII 不进日志和测试数据。
>
> **EN｜** TLS in transit; for PII at rest, application-level field encryption with keys in KMS and AES-GCM, storing a key version for rotation, or column-level TDE. Logs and responses are masked by default (`138****0000`, last four digits of a card), and plaintext is shown only to roles that need it. Rotate keys, audit access, and keep PII out of logs and test data.

###### S-V7  JWT：未过期但用户登出或令牌被盗

**题目**：JWT 无状态，访问令牌一小时后过期。用户登出或令牌泄露后，在过期前如何让令牌失效？

**English:** A stateless JWT access token expires in one hour. After a user logs out or a token is stolen, how can you revoke it before it expires?

**答题要点**

- 纯无状态 JWT 一旦签发，在 `exp` 前无法靠“删除客户端 token”让被盗副本失效；必须引入状态或缩短窗口。
- 常见做法：短 TTL access token（如 5–15 分钟）+ 服务端可撤销的 refresh token（存哈希、轮换、检测重用）；登出撤销 refresh 会话，访问令牌最多再存活一个短窗口。
- 需要立即撤销时维护拒绝名单（`jti`）或用户 `tokenVersion`/session epoch，缓存/数据库校验；denylist 条目只需保留到原 token 过期，规模随短 TTL 受控。每次请求查状态会牺牲部分无状态性和延迟。
- 密码重置、改角色、发现异常时提升用户版本或撤销全部会话；HTTPS、密钥保护、audience/issuer 校验是基础。已泄露并使用的 token 还要审计、限权、轮换凭证。

> **中**：无状态 JWT 在过期前本身撤不掉，所以我用短寿命 access token 加可撤销的 refresh token 轮换。登出撤销 refresh；要立即踢掉 access token，就查 jti 黑名单或用户 token 版本，只保留到过期。代价是部分有状态查询和延迟，换来及时撤销；密码重置或角色变化会提升版本撤销全部会话。
>
> **EN**: A stateless JWT cannot be revoked before expiry by itself. I would issue short-lived access tokens plus rotating, server-revocable refresh tokens. Logout revokes the refresh session; when immediate access-token revocation is required, check a `jti` denylist or per-user token version with an expiry equal to the token lifetime. That adds state and latency in exchange for timely revocation. Password reset or role changes bump the version to invalidate all sessions.


#### D4 选读（本轮未排）：Q17–Q19 / P9

**Q17 `record` 是什么？自动生成了什么，有哪些边界？**

**English:** What is a `record`, what does it generate automatically, and what are its limitations?

**口述要点**：`record` 是透明承载不可变数据的类，隐式 final、继承 `java.lang.Record`；组件生成 private final 字段、同名访问器（如 `item.sku()`，不是 `getSku()`）、按全部组件的 `equals`/`hashCode`/`toString` 和规范构造器。可在紧凑构造器里做校验，可加方法、静态字段/方法、实现接口，也可显式覆写访问器/equals 等，但不能继承其他类或声明实例字段。适合 DTO、值对象、回执如 `Payment`、`TransferReceipt`、`Booking`。它是浅层不可变：组件若是可变 List/数组，仍需防御性拷贝。

**陷阱**：数组组件在自动 `equals`/`hashCode` 中不会做内容深比较；可变对象组件还能被外部改；record 不是 JavaBean，很多框架默认按 getter 推断，需确认框架对 record 的支持。

**English cue:** Records are concise final data carriers with generated accessors and value-based `equals`/`hashCode`; their immutability is only shallow.

**Q18 接口的 default 方法解决什么问题？函数式接口是什么？**

**English:** What problem do interface `default` methods solve, and what is a functional interface?

**口述要点**：接口可声明 `default` 实例方法，为已有接口增加方法而不破坏所有实现类，例如 `Collection.removeIf`、`Iterable.forEach`；若多个接口提供同签名 default，实现类需显式覆写或用 `Interface.super.m()` 选择。接口还可有 static、private（Java 9+）方法；抽象类可持有状态和构造器，接口用于能力契约。函数式接口是只有一个抽象方法的接口，如 `Function`、`Predicate`、`Supplier`、`Consumer`，可用 lambda/方法引用实现；`@FunctionalInterface` 让编译器检查。

**English cue:** Default methods evolve interfaces without breaking implementors; a functional interface has a single abstract method and can be implemented by a lambda.

**Q19 Stream 是惰性的吗？`map`/`filter`/`sorted`/`toList` 怎么工作？**

**English:** Are Streams lazy, and how do `map`, `filter`, `sorted`, and `toList` work?

**口述要点**：Stream 是声明式、单次消费的数据处理管道；`filter`、`map`、`peek`、`sorted` 等中间操作通常惰性，只有 `collect`、`toList`、`reduce`、`forEach`、`count` 等终止操作才触发；遇到 `limit`/`findFirst`/`anyMatch` 可短路。`sorted`、`distinct` 是有状态操作可能需要缓冲。Stream 不能重复用；lambda 捕获的局部变量须 effectively final；`toList()` 返回不可变列表，`Collectors.toList()` 常可变且允许 null，`List.of` 拒绝 null。并行流不等于更快，小数据、IO、阻塞、顺序敏感或共享可变状态都不适合。

**陷阱**：流里修改外部集合/计数器是副作用，并行时会出错；`peek` 是调试用途，不应依赖它执行业务更新；`map` 后忘记终止操作什么也不会发生；用 `reduce` 处理可变容器不如 `collect`。

**English cue:** Streams are lazy, single-use pipelines that run when a terminal operation executes; avoid side effects and unnecessary parallel streams.

**P9 Stream 的惰性与短路**

**English:** Stream laziness and short-circuiting

```java
List<Integer> result = Stream.of(1, 2, 3, 4, 5)
        .peek(n -> System.out.print("p" + n + " "))
        .filter(n -> n % 2 == 0)
        .limit(2)
        .toList();
System.out.println(result);
```

<details>
<summary>答案与原因</summary>

输出 `p1 p2 p3 p4 [2, 4]`。`peek` 是中间操作，不先遍历全部；终止 `toList` 拉取元素，遇到 1 被过滤但已 peek，2 通过，3 被过滤但已 peek，4 成为第二个通过者，`limit(2)` 已满足便短路，不再消费 5。
</details>



## D5 · 12-25 周五（上班）

**主题：正常基线加功能；扩展/分片与限流。**

| 时间 | 分段题目 | 完成标准 |
|---|---|---|
| 21:00–21:30 | **B：S6 扩展分片 + S7 限流** | S6：先找瓶颈→无状态水平扩→读副本/缓存→写多才分片→高基数均匀分片键→预分片/一致哈希/双写迁移；S7：令牌桶/滑动窗口/漏桶、Redis+Lua 原子、429+Retry-After、本地+集中两层。每题先 60–90 秒口述，时间有余再展开；只补“加分/易错点” |
| 21:30–21:40 | 休息 | 离开屏幕 |
| 21:40–22:10 | **A：F2 商品目录过滤 + 键集分页**：[f2-catalog-search](problems/f2-catalog-search/README.md) 限时 30 min | 先写/口述验收：active、category 忽略大小写、价格双闭区间、SKU 升序、afterSku 排他、limit 1–100、只有还有下一条才返回 cursor；`CatalogPage` 不可变；22:10 到点即收，不占 Quickfire/记忆回路时间 |
| 22:10–22:25 | **C：Quickfire** `Q20/Q21` + `Q22`；写错题卡 | Optional：`orElse` 会先求值 vs `orElseGet` 惰性、Optional 用于返回值；Java17 instanceof 模式/switch 表达式/sealed；并发原子性/可见性/有序性、synchronized vs volatile vs Atomic |
| 22:25 后 | 收尾休息 | 23:00 前睡 |

**穿插点**：F2 的稳定排序/游标边界与 S6 的深分页/跨分片归并是同一问题；口述时主动连起来，但不要主动跑题。

**本日实际题目（已直接拆到本段；完整题面/答案在 README 对应标题）**：
- **语言口述 **：Q20 `Optional` 的正确用途是什么？`orElse` 和 `orElseGet` 有什么区别；Q21 Java 17 常考的现代语法有哪些；Q22 并发三大问题是什么？`synchronized`、`volatile`、`Atomic` 各解决什么。

---

### D5 · 本日题目完整答案、要写代码与口述

> 先只按上面的时间和题面独立作答；完成后读这里。答案与代码都属于今天，不需要翻其他章节。

#### D5 Breadth 主题答案：S6 扩展分片 + S7 限流 + S-V6

##### 1.7  S6  Scaling & sharding（扩容与分片）

数据/流量涨 10 倍时，怎么扩。

**开场问法（English）**

> “Traffic grows tenfold. Where's your bottleneck, and what do you scale first?”

##### 本日白板图 B4  主从复制（读写分离）

```mermaid
flowchart LR
    A["Application"] -->|"writes and strong reads"| P[("Primary DB")]
    A -->|"eventual reads"| R["Read router / LB"]
    R --> R1[("Replica 1")]
    R --> R2[("Replica 2")]
    P -.->|"async replication with lag"| R1
    P -.->|"async replication with lag"| R2
```

**口述**：写和必须读到最新数据的请求走主库，普通读分到只读副本；主库异步复制到副本会有延迟，对“读到自己刚写”按用户路由主库或按版本等待。副本故障摘除降级，主库故障需要选主与切换并接受一定 RPO；副本扩读不扩写。

**3 分钟答法（中文）**

1. 澄清瓶颈：CPU、IO、连接数、锁、热点。
2. 无状态服务水平扩容；连接池、超时、背压。
3. 读多：缓存 + 读副本；写多：分片。
4. 分片键：高基数、均匀、查询常带；避免热点。
5. 扩容：一致性哈希/预分片；双写迁移、可回滚。

**3 分钟口述（English）**

> First I identify the bottleneck — reads, writes or a hot key. I add read replicas for reads, choose a shard key with even distribution, and keep cross-shard queries rare. I plan resharding with dual writes or a shadow table. The trade-off is that cross-shard joins and transactions become expensive.

**加分点与易错点**

- 先优化慢查询/索引，再谈分片。
- 尽量避免跨分片事务与聚合。
- 热点 key/租户要单独处理。

**追问（基于开场题深挖）**

- **分片键怎么选？（How do you choose a shard key?）**

> **→** 高基数、分布均匀、查询必带、写入不集中。保险场景若按 `tenant_id` 哈希分片，可让同一租户数据落同一分片；把完整 `(tenant_id, policy_id)` 一起哈希会把同租户拆散，只有 `policy_id` 作为片内排序/子分区键时才保留租户局部性。`status` 做哈希仍可能因低基数集中，`created_at` 做范围分片会把新写入集中到最新片；若哈希 `created_at` 则写入较均匀，但时间范围查询会 fan-out。代价是跨租户报表要汇总层/异步聚合，且分片键定下后很难改，要预留预分片。
>
> **EN｜** High cardinality, even distribution, present in most queries, no write hotspot. For insurance, hashing by `tenant_id` keeps one tenant on one shard; hashing the full `(tenant_id, policy_id)` pair would spread a tenant across shards, so policy ID should only be an in-shard partition/sort key. A low-cardinality `status` hash may still concentrate load; range-sharding by `created_at` sends new writes to the newest shard, while hashing `created_at` spreads writes but causes time-range fan-out. The cost is that cross-tenant reporting needs an aggregation layer, and the shard key is hard to change later, so pre-shard from day one.

- **跨分片分页/聚合怎么做？（How do you paginate or aggregate across shards?）**

> **→** 优先让查询带分片键，避免跨片；必须跨片时，每片取 top N 再归并（只取需要的那一页），深分页用 cursor + 全局排序键。聚合别实时 fan-out 到所有分片：走汇总表、数仓或 ES 异步预计算，极端情况用独立查询服务。
>
> **EN｜** Prefer queries that carry the shard key so you do not fan out. If you must, take the top N from each shard and merge, returning only the requested page, and use a cursor plus a global sort key for deep paging. Never aggregate by fanning out on every request: precompute into a summary table, a warehouse or Elasticsearch, and for extreme cases put a dedicated query service in front.

- **扩容时如何不停机？（How do you reshard without downtime?）**

> **→** 预分片（逻辑分片数远大于节点数）+ 一致性哈希，扩容只搬部分数据；或双写 + 全量回填 + 增量追平 + 校验（行数、checksum）后灰度切读，保留回滚开关。全程盯延迟、错误率和复制延迟，按比例放量而不是一次切完。
>
> **EN｜** Pre-shard — far more logical shards than nodes — and use consistent hashing so expansion moves only part of the data; or dual-write, backfill, catch up on the delta, verify row counts and checksums, then shift reads gradually with a rollback switch. Watch latency, error rate and replication lag throughout, and ramp traffic by percentage instead of cutting over at once.

##### 1.8  S7  Rate limiting（限流）

保护系统，限制每用户/租户/接口的请求速率。

**开场问法（English）**

> “Partners are hammering the API. How would you rate-limit them per tenant, and what do you return when they're over the limit?”

##### 本日白板图 B5  分布式限流

```mermaid
flowchart LR
    C1["Client"] --> G1["Gateway 1"]
    C2["Client"] --> G2["Gateway 2"]
    G1 -->|"atomic Lua"| R[("Shared Redis quota")]
    G2 -->|"atomic Lua"| R
    R -->|"allow / deny"| G1
    R -->|"allow / deny"| G2
```

**口述**：多个网关不能各放本地桶，否则总额度被实例数放大。按用户+接口+窗口把令牌桶/滑窗状态放 Redis，Lua 脚本原子完成补充、扣减、过期，用服务端时间避免时钟漂移。拒绝返回 429 + Retry-After；Redis 故障时按业务选 fail-open 保守放行或 fail-closed 保护，并监控误限。

**3 分钟答法（中文）**

1. 澄清维度（IP/user/tenant/API）、阈值、突发、是否分布式。
2. 算法：令牌桶（允许突发）、滑动窗口计数（近似；滑动日志精确）、漏桶（平滑）。
3. 分布式：Redis + Lua 原子；本地 + 集中两级。
4. 返回 429 + Retry-After；区分限流与熔断。
5. 监控：拒绝率、热点租户、误伤。

**3 分钟口述（English）**

> First I clarify the limit per tenant, burst size and what a 429 should tell the client. I implement a token bucket in Redis with a Lua script so the check-and-decrement is atomic across instances, and return `429` with `Retry-After`. The trade-off is a Redis round trip per request versus exact global limits.

**加分点与易错点**

- 限流要分层：网关 + 服务 + 依赖。
- 阈值要可配置、可动态调整。
- 限流不等于计费配额。

**追问（基于开场题深挖）**

- **令牌桶和滑动窗口区别？（Token bucket vs sliding window — what is the difference?）**

> **→** 令牌桶按固定速率放令牌、桶容量决定允许的突发，实现简单；滑动窗口计数按时间片近似（滑动日志才精确），边界比固定窗口平滑但有状态、存储更重。固定窗口在临界点会放过 2 倍流量。网关限流常用令牌桶/漏桶，计费配额用滑动窗口更准。
>
> **EN｜** A token bucket refills at a fixed rate and the bucket size sets the burst you allow — simple to implement. A sliding window counts over real time and is more accurate at the boundary, but it is stateful and heavier to store, and a fixed window can let through twice the limit around a boundary. Gateways usually run token or leaky buckets; billing quotas want a sliding window.

- **分布式限流如何原子？（How do you make distributed rate limiting atomic?）**

> **→** 把“取计数 → 判断 → 写回”放进一个 Redis Lua 脚本原子执行，避免 `get`/`set` 竞态；滑动窗口用 `ZSET` 或分片计数，令牌桶存 tokens 和上次刷新时间。Redis 是新增单点，所以本地再放一层兜底限流，Redis 故障时降级而不是全放行。
>
> **EN｜** Put read-counter, decide and write-back into one Redis Lua script so it runs atomically with no get/set race; keep the sliding window in a `ZSET` or in sharded counters, and the token bucket as tokens plus a last-refill timestamp. Redis then becomes a new single point, so keep a local limiter as a fallback that degrades gracefully instead of letting everything through.

- **被限流后客户端应该怎么做？（What should the client do after a 429?）**

> **→** 读 429 和 `Retry-After`，按指示指数退避 + jitter 打散重试，不要原速立刻重试。请求要有幂等键，重试才安全；区分可重试（429/5xx/超时）与不可重试（4xx 业务错误）。客户端侧排队削峰，并监控 429 比例防止重试风暴。
>
> **EN｜** Honour the 429 and `Retry-After`, back off exponentially with jitter instead of retrying at the same rate. The request needs an idempotency key for retries to be safe, and the client should separate retryable errors (429/5xx/timeout) from non-retryable ones (4xx business errors). Queue and smooth on the client side, and alert on the 429 ratio so retries do not turn into a storm.

###### S-V6  分布式限流：多实例共享每用户 100 次/分钟

**题目**：四个网关实例，每用户每分钟最多 100 次请求。每台机器各放一个本地令牌桶可以吗？共享配额怎么实现？

**English:** There are four gateway instances, and each user may make at most 100 requests per minute. Is a local token bucket on each machine acceptable? How do you implement a shared quota?

**答题要点**

- 不行：每实例各放行 100，总放行可能到 400，配额被放大；流量倾斜时也不准。
- 用集中式原子计数：Redis 中按 `userId + scope + 时间窗/令牌桶键` 保存状态，用 Lua 脚本或原子命令一次完成取令牌、时间计算、更新和 TTL 设置，避免 GET 后 SET 的竞态。或用集中限流服务。
- 时间：用 Redis 服务端时间或可信统一时钟，避免网关时钟漂移；固定窗口有边界双倍突发，滑动窗口计数近似，滑动日志精确但内存大，令牌桶允许可控突发。
- 返回 `429` 和 `Retry-After`；Redis 故障时按业务选择 fail-closed（安全优先）或 fail-open（可用性优先）/本地保守兜底，并监控误限。

> **中**：不能用四个独立本地桶，那样总配额会变成 400。应把状态放 Redis，用 Lua 原子完成令牌补充、扣减、过期，键按用户和接口/窗口区分，并用服务端时间避免漂移。超限返回 429 和 Retry-After；Redis 故障时明确选择拒绝保护还是本地保守放行，这是可用性和严格限流的取舍。
>
> **EN**: Independent local buckets would allow up to 400 requests. I would keep the quota in Redis and use an atomic Lua script to refill, consume and expire tokens per user and scope, using Redis time to avoid clock skew. Reject with 429 and Retry-After. On Redis failure, decide explicitly between fail-closed protection and a conservative local fallback, trading availability against strict enforcement.


#### D5 编码答案：F2 目录搜索

##### 2.20  功能扩展练习：F2 商品目录过滤与键集分页

**English ticket:** Implement `ProductCatalog.search(category, minPriceCents, maxPriceCents, afterSku, limit)` for filtered, cursor-based browsing of active products. A null filter means no restriction; category matching ignores case; price bounds are inclusive; results are in natural SKU order and start strictly after `afterSku` when supplied; `limit` accepts 1 through `MAX_PAGE_SIZE` (100). Throw `IllegalArgumentException` without changing the catalog when a non-null category or `afterSku` is blank, a price bound is negative, `minPriceCents > maxPriceCents`, or `limit` is out of range. Return at most `limit` items, and set `nextCursor` to the last returned SKU only when another match exists; otherwise return `null`. The cursor is a plain SKU, not Base64 or an offset. Keep `listActive()` and existing behavior compatible.

第二道自编功能扩展题是 [F2 商品目录过滤与键集分页](problems/f2-catalog-search/README.md)，同样从测试全绿的健康基线出发，不属于原始面经编号，也不代表正式考题。

- **起点**：`problems/f2-catalog-search/` 已有可用的商品新增、按 SKU 查找和 `listActive()`；已有 JUnit 测试全绿。只有 `ProductCatalog.search(...)` 尚未实现。
- **任务**：为已有目录读路径增加按分类、价格区间过滤和按 SKU 的键集分页；保持旧接口不变，并正确处理游标排他、稳定排序、最后一页 `nextCursor == null` 与非法参数。
- **怎么练**：先跑 `mvn test` 确认基线全绿，列出查询语义与边界，先为新功能写 failing tests，再用最小改动实现；最后跑全量并口述为什么键集分页比 offset 分页更适合稳定翻页，以及数据库里如何设计索引。
- **建议时限**：30 分钟；这道题更贴近真实后端 API 与数据访问，和 F1 的领域规则/幂等训练互补。

**现有代码（节选）**

`ProductCatalog` 已有 `productsBySku`、按 SKU 排序的 `BY_SKU`、`MAX_PAGE_SIZE = 100`，读路径 `find` / `listActive` 和不可变结果类型 `CatalogPage(items, nextCursor)` 都能工作。起始代码只缺查询入口：

```java
public CatalogPage search(String category, Long minPriceCents, Long maxPriceCents,
                          String afterSku, int limit) {
    throw new UnsupportedOperationException("Filtered catalog search is not implemented yet");
}
```

**实现思路**

1. **先校验全部参数**：非 null 的 `category` / `afterSku` 不能是空白；非 null 的价格边界不能为负；上下界同时存在时 `minPriceCents <= maxPriceCents`；`limit` 必须在 `1..100`。失败即 `IllegalArgumentException`，查询本身无副作用。
2. **过滤**：从 `productsBySku.values()` 取数据，依次保留 `active`、分类匹配（`equalsIgnoreCase`）、`priceCents >= minPriceCents`、`priceCents <= maxPriceCents`、`sku.compareTo(afterSku) > 0` 的商品。null 的可选参数跳过对应过滤；所有条件取 AND。
3. **排序**：按 `BY_SKU`（自然字符串顺序）升序排序，保证分页边界稳定。
4. **多取一条判断是否还有下一页**：最多取 `limit + 1` 条。若实际拿到 `limit + 1` 条，说明还有更多：本页返回前 `limit` 条，`nextCursor` 是本页最后一条的 `sku`。否则本页就是最后一页，全部返回且 `nextCursor == null`。
5. **返回不可变结果**：交给已有 `CatalogPage` 构造器复制 `items`；不修改原 Map 或 `listActive()`。

**参考实现（替换起始 stub 及其上方已不适用的 `UnsupportedOperationException` 注释；其余代码保持不变）**

```java
public CatalogPage search(String category, Long minPriceCents, Long maxPriceCents,
                          String afterSku, int limit) {
    if (category != null && category.isBlank()) {
        throw new IllegalArgumentException("category must not be blank");
    }
    if (minPriceCents != null && minPriceCents < 0) {
        throw new IllegalArgumentException("minPriceCents must not be negative");
    }
    if (maxPriceCents != null && maxPriceCents < 0) {
        throw new IllegalArgumentException("maxPriceCents must not be negative");
    }
    if (minPriceCents != null && maxPriceCents != null && minPriceCents > maxPriceCents) {
        throw new IllegalArgumentException("minPriceCents must not exceed maxPriceCents");
    }
    if (afterSku != null && afterSku.isBlank()) {
        throw new IllegalArgumentException("afterSku must not be blank");
    }
    if (limit < 1 || limit > MAX_PAGE_SIZE) {
        throw new IllegalArgumentException("limit must be between 1 and " + MAX_PAGE_SIZE);
    }

    List<Product> candidates = productsBySku.values().stream()
            .filter(Product::active)
            .filter(product -> category == null || product.category().equalsIgnoreCase(category))
            .filter(product -> minPriceCents == null || product.priceCents() >= minPriceCents)
            .filter(product -> maxPriceCents == null || product.priceCents() <= maxPriceCents)
            .filter(product -> afterSku == null || product.sku().compareTo(afterSku) > 0)
            .sorted(BY_SKU)
            .limit((long) limit + 1)
            .toList();

    boolean hasMore = candidates.size() > limit;
    List<Product> items = hasMore ? candidates.subList(0, limit) : candidates;
    String nextCursor = hasMore ? items.get(items.size() - 1).sku() : null;
    return new CatalogPage(items, nextCursor);
}
```

**为什么这样写**

- **过滤条件用 AND 组合**：缺少 category 或价格边界时只跳过该条件；`Long` 用 null 表示无边界，不能用 0 代替（0 是合法的价格下界）。
- **排他游标而非 offset**：`sku.compareTo(afterSku) > 0` 保证上一页最后一条不会重复；游标只是一个排序键边界，所以即使那条商品后来下架或不存在，也不会造成丢行或重复。若用 offset，前页新增/删除会让后续页偏移。
- **`limit + 1` 的前瞻技巧**：判断有没有下一页不需要额外全量扫描或猜“本页满了就还有”；恰好取完最后一页时不会返回一个指向空页的假游标。
- **不修改 `Product` 或原列表**：分类只做比较，不改变存储值；结果顺序确定，`CatalogPage` 构造器已做防御性复制。
- **复杂度**：设商品数为 `N`，过滤并排序的时间 `O(N log N)`、额外空间 `O(N)`；`limit` 最多 100，但排序仍在截断前完成。生产数据库应按真实 `ORDER BY` 设计索引：若要求自然 SKU 顺序，等值过滤列（规范化后的 active、category）之后应接 `sku`，使 `sku > afterSku` 能沿索引定位，价格只作 residual 过滤或 `INCLUDE`，此时可争取接近 `O(log N + limit)`（还要看选择性和回表）。`(active, category, price_cents, sku)` 只适合按价格再按 SKU 排序的 V5 查询，不能声称同时满足全局 SKU 排序；`equalsIgnoreCase` 也需规范化列或合适 collation 才能利用普通 B-tree。

**补测试（完整验收测试）**

把下面的完整文件放到 `problems/f2-catalog-search/src/test/java/com/example/catalog/SearchAcceptanceTest.java`，保留原 `ProductCatalogTest` 不改。参考实现下应有 **13 个测试全绿**（原有 6 + 新增 7）。

```java
package com.example.catalog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SearchAcceptanceTest {

    private ProductCatalog catalog;
    private Product sku1;
    private Product sku2;
    private Product sku4;
    private Product sku5;

    @BeforeEach
    void setUp() {
        catalog = new ProductCatalog();
        sku1 = new Product("SKU-001", "Mouse", "Electronics", 2_500, true);
        sku2 = new Product("SKU-002", "Laptop", "electronics", 129_900, true);
        Product inactive = new Product("SKU-003", "Old mouse", "electronics", 1_000, false);
        sku4 = new Product("SKU-004", "Desk", "office", 49_900, true);
        sku5 = new Product("SKU-005", "Pen", "office", 500, true);
        catalog.add(sku5);
        catalog.add(sku2);
        catalog.add(inactive);
        catalog.add(sku1);
        catalog.add(sku4);
    }

    @Test
    void walksAllPagesWithoutDuplicatesOrGaps() {
        CatalogPage first = catalog.search(null, null, null, null, 2);
        assertThat(first.items()).containsExactly(sku1, sku2);
        assertThat(first.nextCursor()).isEqualTo("SKU-002");

        CatalogPage second = catalog.search(null, null, null, first.nextCursor(), 2);
        assertThat(second.items()).containsExactly(sku4, sku5);
        assertThat(second.nextCursor()).isNull();

        List<String> visited = new ArrayList<>();
        String cursor = null;
        do {
            CatalogPage page = catalog.search(null, null, null, cursor, 2);
            page.items().forEach(product -> visited.add(product.sku()));
            cursor = page.nextCursor();
        } while (cursor != null);
        assertThat(visited).containsExactly("SKU-001", "SKU-002", "SKU-004", "SKU-005");
    }

    @Test
    void exactFitLastPageDoesNotReturnCursorAndEmptyResultIsEmpty() {
        CatalogPage page = catalog.search("office", null, null, null, 2);
        assertThat(page.items()).containsExactly(sku4, sku5);
        assertThat(page.nextCursor()).isNull();

        CatalogPage empty = catalog.search(null, null, null, "SKU-999", 10);
        assertThat(empty.items()).isEmpty();
        assertThat(empty.nextCursor()).isNull();

        CatalogPage emptyFiltered = catalog.search("missing", null, null, null, 1);
        assertThat(emptyFiltered.items()).isEmpty();
        assertThat(emptyFiltered.nextCursor()).isNull();
    }

    @Test
    void combinesCategoryAndInclusivePriceFiltersCaseInsensitively() {
        CatalogPage electronics = catalog.search("ELECTRONICS", null, null, null, 10);
        assertThat(electronics.items()).containsExactly(sku1, sku2);

        CatalogPage officeUnderOrEqualDesk = catalog.search("OFFICE", 500L, 49_900L, null, 10);
        assertThat(officeUnderOrEqualDesk.items()).containsExactly(sku4, sku5);

        CatalogPage officeMiddle = catalog.search("office", 501L, 49_899L, null, 10);
        assertThat(officeMiddle.items()).isEmpty();

        CatalogPage exactElectronics = catalog.search("electronics", 2_500L, 2_500L, null, 10);
        assertThat(exactElectronics.items()).containsExactly(sku1);
    }

    @Test
    void afterSkuIsExclusiveAndNeedNotExist() {
        assertThat(catalog.search(null, null, null, "SKU-002", 10).items()).containsExactly(sku4, sku5);
        assertThat(catalog.search(null, null, null, "SKU-003", 10).items()).containsExactly(sku4, sku5);
        assertThat(catalog.search(null, null, null, "SKU-003A", 10).items()).containsExactly(sku4, sku5);
        assertThat(catalog.search(null, null, null, "SKU-0019", 10).items()).containsExactly(sku2, sku4, sku5);
        assertThat(catalog.search(null, null, null, "SKU-000", 1).nextCursor()).isEqualTo("SKU-001");
    }

    @Test
    void filtersAndCursorCombineWithLookaheadOnlyForMoreMatches() {
        CatalogPage first = catalog.search("electronics", 1_000L, null, null, 1);
        assertThat(first.items()).containsExactly(sku1);
        assertThat(first.nextCursor()).isEqualTo("SKU-001");

        CatalogPage second = catalog.search("electronics", 1_000L, null, first.nextCursor(), 1);
        assertThat(second.items()).containsExactly(sku2);
        assertThat(second.nextCursor()).isNull();

        CatalogPage officeFirst = catalog.search("office", null, null, "SKU-004", 1);
        assertThat(officeFirst.items()).containsExactly(sku5);
        assertThat(officeFirst.nextCursor()).isNull();
    }

    @Test
    void rejectsInvalidInputs() {
        assertThatThrownBy(() -> catalog.search(" ", null, null, null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, -1L, null, null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, -1L, null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, 100L, 99L, null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, null, " ", 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, null, null, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, null, null, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.search(null, null, null, null, 101)).isInstanceOf(IllegalArgumentException.class);
        assertThat(catalog.listActive()).containsExactly(sku1, sku2, sku4, sku5);
    }

    @Test
    void acceptsBoundaryLimitZeroPriceAndDefensiveCopies() {
        Product free = new Product("SKU-000", "Free sample", "promo", 0, true);
        Product next = new Product("SKU-006", "Demo", "promo", 100, true);
        catalog.add(free);
        catalog.add(next);

        CatalogPage page = catalog.search(null, 0L, 0L, null, 100);
        assertThat(page.items()).containsExactly(free);
        assertThat(page.nextCursor()).isNull();
        assertThatThrownBy(() -> page.items().add(free)).isInstanceOf(UnsupportedOperationException.class);

        CatalogPage boundary = catalog.search(null, null, null, null, 100);
        assertThat(boundary.items()).hasSize(6);
        assertThat(boundary.nextCursor()).isNull();

        CatalogPage afterBoundary = catalog.search(null, null, null, "SKU-001", 100);
        assertThat(afterBoundary.items()).extracting(Product::sku)
                .containsExactly("SKU-002", "SKU-004", "SKU-005", "SKU-006");
        assertThat(catalog.listActive()).containsExactly(free, sku1, sku2, sku4, sku5, next);
        assertThat(catalog.find("SKU-003")).isPresent();
    }
}
```

**口述（60 秒）**

> **中**：F2 的旧 `listActive` 和新商品/查询都能用，旧测试全绿；我只实现 `search`。先校验可选参数：空白分类或游标、负价格、min 大于 max、limit 不在 1–100 都抛 `IllegalArgumentException`。然后对 active 商品按分类忽略大小写、价格上下界包含、`sku > afterSku` 排他过滤，按 SKU 升序排序。为了判断下一页，我最多取 `limit + 1` 条：多出一条才截断并返回本页最后 SKU 作为 `nextCursor`，否则返回全部且 cursor 为 null，所以不会出现指向空页的假游标。结果不可变且不改目录。内存版排序 O(N log N)；生产用合适的复合索引和键集分页。
>
> **EN**: Existing add/find/listActive behaviour and baseline tests are already green; I implement only `search`. First I validate optional inputs: blank category or cursor, negative bounds, min greater than max, and limits outside 1–100 throw `IllegalArgumentException`. Then I keep active products matching category case-insensitively, inclusive price bounds, and the exclusive `sku > afterSku` boundary, sorted by SKU ascending. I fetch at most `limit + 1` matches as lookahead: only if an extra match exists do I trim to `limit` and return the last returned SKU as `nextCursor`; otherwise I return everything with a null cursor, so a full exact-fit last page never yields a fake cursor. Results are immutable and the catalog is unchanged. The in-memory version sorts in O(N log N); production would use a suitable composite index with keyset pagination.

###### V5 选练变形：价格升序 + SKU 复合游标（自编）

**English ticket:** Do not change `search(...)`; add `CatalogPage searchByPrice(String category, Long minPriceCents, Long maxPriceCents, String afterCursor, int limit)` to `ProductCatalog`. Apply the same validation and filtering as F2, but sort by `priceCents` ascending and then `sku` ascending. The cursor is opaque to callers and must encode both the last `(priceCents, sku)` pair so pagination continues strictly after it; equal-price products may cross a page boundary but must not be duplicated or skipped. Reject malformed, blank, negative-price, or missing-SKU cursors with `IllegalArgumentException`. Return a non-null `nextCursor` only when another matching product exists; an exact-fit final page or an empty tail returns `null`. This implementation encodes the cursor as `"<priceCents>:<sku>"`. Keep `listActive()` behavior and result immutability unchanged.

**题目（在 F2 原实现全绿之后）**：保留 `search(...)` 不变，在 `ProductCatalog` 新增：

```java
public CatalogPage searchByPrice(String category, Long minPriceCents, Long maxPriceCents,
                                 String afterCursor, int limit)
```

过滤、参数校验和不可变结果同 F2：只返回 active；分类忽略大小写；价格上下界包含；`limit` 为 1–100；非法输入抛 `IllegalArgumentException`。区别是排序改为 `priceCents` 升序，同价再按 `sku` 自然升序；游标是不透明值，客户端只把上次返回的 `nextCursor` 原样传回。它必须同时保存上次最后一个 `(priceCents, sku)`，下一页严格从该键对之后继续：同价商品可以跨页，但不能重复或遗漏；没有更多匹配时 `nextCursor == null`。本实现约定游标载体为 `"<priceCents>:<sku>"`，解析时只按第一个冒号拆价格与 SKU，所以 SKU 自身含冒号也能往返；调用方仍应视为不透明字符串。

**参考实现**（加入 F2 参考 `ProductCatalog`，不改原 `search` 与 `listActive`；现有 `BY_SKU`、`MAX_PAGE_SIZE`、`productsBySku` 可复用，不需要新增 import）：

```java
public CatalogPage searchByPrice(String category, Long minPriceCents, Long maxPriceCents,
                                 String afterCursor, int limit) {
    if (category != null && category.isBlank()) {
        throw new IllegalArgumentException("category must not be blank");
    }
    if (minPriceCents != null && minPriceCents < 0) {
        throw new IllegalArgumentException("minPriceCents must not be negative");
    }
    if (maxPriceCents != null && maxPriceCents < 0) {
        throw new IllegalArgumentException("maxPriceCents must not be negative");
    }
    if (minPriceCents != null && maxPriceCents != null && minPriceCents > maxPriceCents) {
        throw new IllegalArgumentException("minPriceCents must not exceed maxPriceCents");
    }
    if (limit < 1 || limit > MAX_PAGE_SIZE) {
        throw new IllegalArgumentException("limit must be between 1 and " + MAX_PAGE_SIZE);
    }

    Long boundPrice = null;
    String boundSku = null;
    if (afterCursor != null) {
        if (afterCursor.isBlank()) {
            throw new IllegalArgumentException("afterCursor must not be blank");
        }
        int separator = afterCursor.indexOf(':');
        if (separator <= 0 || separator == afterCursor.length() - 1) {
            throw new IllegalArgumentException("Malformed afterCursor");
        }
        try {
            boundPrice = Long.parseLong(afterCursor.substring(0, separator));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed price in afterCursor", e);
        }
        if (boundPrice < 0) {
            throw new IllegalArgumentException("Cursor price must not be negative");
        }
        boundSku = afterCursor.substring(separator + 1);
        if (boundSku.isBlank()) {
            throw new IllegalArgumentException("Cursor SKU is required");
        }
    }

    final Long priceBound = boundPrice;
    final String skuBound = boundSku;
    Comparator<Product> byPriceThenSku = Comparator.comparingLong(Product::priceCents)
            .thenComparing(Product::sku);
    List<Product> candidates = productsBySku.values().stream()
            .filter(Product::active)
            .filter(product -> category == null || product.category().equalsIgnoreCase(category))
            .filter(product -> minPriceCents == null || product.priceCents() >= minPriceCents)
            .filter(product -> maxPriceCents == null || product.priceCents() <= maxPriceCents)
            .filter(product -> priceBound == null
                    || product.priceCents() > priceBound
                    || (product.priceCents() == priceBound && product.sku().compareTo(skuBound) > 0))
            .sorted(byPriceThenSku)
            .limit((long) limit + 1)
            .toList();

    boolean hasMore = candidates.size() > limit;
    List<Product> items = hasMore ? candidates.subList(0, limit) : candidates;
    String nextCursor = hasMore ? cursorOf(items.get(items.size() - 1)) : null;
    return new CatalogPage(items, nextCursor);
}

private static String cursorOf(Product product) {
    return product.priceCents() + ":" + product.sku();
}
```

**完整验收测试**（`src/test/java/com/example/catalog/V5AcceptanceTest.java`，原 `ProductCatalogTest` 保留；它只测新增方法，不依赖原始 `search` 是否已实现）：

```java
package com.example.catalog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V5AcceptanceTest {

    private ProductCatalog catalog;

    @BeforeEach
    void setUp() {
        catalog = new ProductCatalog();
        // Insertion order is deliberately unrelated to (price, SKU) order.
        catalog.add(new Product("SKU-105", "Lamp", "office", 500, true));
        catalog.add(new Product("SKU-103", "Pen", "office", 250, true));
        catalog.add(new Product("SKU-000", "Retired", "office", 1, false));
        catalog.add(new Product("SKU-106", "Sticker", "office", 250, true));
        catalog.add(new Product("SKU-102", "Mouse", "electronics", 500, true));
        catalog.add(new Product("SKU-104", "Monitor", "electronics", 900, true));
        catalog.add(new Product("SKU-101", "Notebook", "office", 500, true));
    }

    private static List<String> skus(CatalogPage page) {
        return page.items().stream().map(Product::sku).toList();
    }

    @Test
    void walksAllPagesByPriceThenSkuWithoutDuplicatesOrGaps() {
        List<String> visited = new ArrayList<>();
        String cursor = null;
        do {
            CatalogPage page = catalog.searchByPrice(null, null, null, cursor, 2);
            page.items().forEach(product -> visited.add(product.sku()));
            cursor = page.nextCursor();
        } while (cursor != null);

        assertThat(visited).containsExactly(
                "SKU-103", "SKU-106",   // 250 cents, SKU ascending
                "SKU-101", "SKU-102",   // 500 cents: split across pages below too
                "SKU-105", "SKU-104");  // SKU-105 shares 500 with the previous page
    }

    @Test
    void equalPriceTieContinuesAcrossPageBoundary() {
        CatalogPage first = catalog.searchByPrice(null, 500L, 500L, null, 2);
        assertThat(skus(first)).containsExactly("SKU-101", "SKU-102");
        assertThat(first.nextCursor()).isNotBlank();

        CatalogPage second = catalog.searchByPrice(null, 500L, 500L, first.nextCursor(), 2);
        assertThat(skus(second)).containsExactly("SKU-105");
        assertThat(second.nextCursor()).isNull();
    }

    @Test
    void filtersAndActiveFlagApplyBeforeCompositePagination() {
        CatalogPage page = catalog.searchByPrice("OFFICE", 250L, 500L, null, 10);
        assertThat(skus(page)).containsExactly("SKU-103", "SKU-106", "SKU-101", "SKU-105");
        assertThat(page.nextCursor()).isNull();

        CatalogPage exactFit = catalog.searchByPrice("office", 500L, 500L, null, 2);
        assertThat(skus(exactFit)).containsExactly("SKU-101", "SKU-105");
        assertThat(exactFit.nextCursor()).isNull();

        CatalogPage electronics = catalog.searchByPrice("ELECTRONICS", null, null, null, 10);
        assertThat(skus(electronics)).containsExactly("SKU-102", "SKU-104");
    }

    @Test
    void compositeCursorRoundTripsWhenSkuContainsColon() {
        ProductCatalog local = new ProductCatalog();
        local.add(new Product("A:2", "Alpha two", "special", 100, true));
        local.add(new Product("A:3", "Alpha three", "special", 100, true));
        local.add(new Product("A:1", "Alpha one", "special", 100, true));

        CatalogPage first = local.searchByPrice("SPECIAL", null, null, null, 2);
        assertThat(skus(first)).containsExactly("A:1", "A:2");
        assertThat(first.nextCursor()).isNotBlank();

        CatalogPage second = local.searchByPrice("special", null, null, first.nextCursor(), 2);
        assertThat(skus(second)).containsExactly("A:3");
        assertThat(second.nextCursor()).isNull();
    }

    @Test
    void rejectsMalformedCursorsAndInvalidParameters() {
        for (String cursor : List.of(" ", "500", ":SKU-101", "500:", "500: ", "abc:SKU-101", "-1:SKU-101", " 500:SKU-101")) {
            assertThatThrownBy(() -> catalog.searchByPrice(null, null, null, cursor, 10))
                    .as("cursor=%s", cursor)
                    .isInstanceOf(IllegalArgumentException.class);
        }
        assertThatThrownBy(() -> catalog.searchByPrice(" ", null, null, null, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, -1L, null, null, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, null, -1L, null, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, 101L, 100L, null, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, null, null, null, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> catalog.searchByPrice(null, null, null, null, 101)).isInstanceOf(IllegalArgumentException.class);
        assertThat(catalog.listActive()).hasSize(6);
    }
}
```

**为什么这样写 / 取舍**：单列 SKU 或单列价格游标都不够——若只记价格，会跳过或重复同价商品；只记 SKU 又无法按价格排序。复合键对的严格后继条件是 `price > cursor.price OR (price = cursor.price AND sku > cursor.sku)`，与 SQL 中 `(price_cents, sku) > (?, ?)` 的键集分页同构，适合已有 `(active, price_cents, sku)` 类复合索引的场景。内存实现仍在截断前排序，时间 `O(N log N)`、空间 `O(N)`；生产大目录应按过滤与排序形态设计复合索引，避免 offset 的分页漂移与深翻页成本。游标实际可用 Base64/签名编码，本题直接明文便于观察但客户端应视为不透明。

**口述（60 秒）**

> **中**：V5 的坑是排序键变成价格后还允许同价，所以游标必须包含上一页最后的 `(priceCents, sku)`。我只返回键对严格大于它的商品：价格更大，或价格相同但 SKU 更大。这样同价商品跨页也不会重或漏。实现上先做和 F2 相同的 active、分类、包含式价格和 limit 校验，再按价格、SKU 双键排序，取 limit+1 前瞻，只有还有更多才返回 `"price:sku"` 游标；解析按第一个冒号拆，SKU 含冒号也能用。最后一页 cursor 为 null，旧 search 不变。权衡是复合游标略长，但比 offset 稳定；数据库可配 `(active, price_cents, sku)` 复合索引。
>
> **EN**: The trap in V5 is that sorting by price allows ties, so the cursor must carry the last returned `(priceCents, sku)` pair. I include products whose pair is strictly greater: higher price, or equal price with a lexicographically greater SKU. That prevents duplicates and gaps when equal-price products cross a page boundary. I apply the same active, category, inclusive price and limit validation as F2, sort by price then SKU, take `limit + 1` for lookahead, and return a `"price:sku"` cursor only when more matches exist. Parsing splits at the first colon, so colons inside SKUs still round-trip. The last page has a null cursor and the original search is unchanged. The trade-off is a slightly larger composite cursor for stable keyset pagination; a database index such as `(active, price_cents, sku)` supports the equivalent row-value comparison.

---


#### D5 语言题答案

**Q20 `Optional` 的正确用途是什么？`orElse` 和 `orElseGet` 有什么区别？**

**English:** What is the correct use of `Optional`, and what is the difference between `orElse` and `orElseGet`?

**口述要点**：`Optional<T>` 是可能缺失的返回值容器，用于替代易忘判空的返回 null，不适合普遍用作字段、方法参数或集合元素，也不应嵌套或包 null。`orElse(default)` 无论值是否存在都会先求值参数；`orElseGet(supplier)` 仅在为空时惰性调用，所以默认值计算昂贵或带副作用时用它。`orElseThrow()` 显式抛异常；`map`/`flatMap`/`filter` 链式处理存在值；记录/转账回执应返回 `Optional.empty()` 表达不存在，而不是 null。

**English cue:** Optional communicates an optional return value; use `orElseGet` for lazy fallbacks and avoid calling `get` blindly.

**Q21 Java 17 常考的现代语法有哪些？**

**English:** Which modern Java 17 language features are commonly asked about?

**口述要点**：Lambda/方法引用实现函数式接口，局部变量捕获需 effectively final；`instanceof` 模式匹配 `if (obj instanceof String s)` 可直接用 s；`switch` 表达式用 `->` 无穿透，可作为值/配合 `yield`，编译器检查枚举等穷尽性；三引号文本块适合多行字面量；`sealed interface` + `permits` 限制可继承者，常与模式匹配一起建模业务类型。垃圾回收与 API 现代化不是同一概念：`java.net.http.HttpClient`、新的日期时间 API `java.time` 等也是常用 Java 17 基础。

**English cue:** Java 17 includes lambdas, records, switch expressions, pattern matching for `instanceof`, text blocks and sealed hierarchies.

---

###### E. 并发、线程池与 JVM

**Q22 并发三大问题是什么？`synchronized`、`volatile`、`Atomic` 各解决什么？**

**English:** What are the three core concurrency problems, and what do `synchronized`, `volatile`, and `Atomic` each solve?

**口述要点**：原子性（复合操作被打断）、可见性（一个线程写入何时被另一个看到）、有序性（编译器/CPU/内存重排）。`synchronized` 提供互斥和可见性（释放锁 happens-before 后续获取同一锁），可保护“检查再操作”；`volatile` 保证可见性与一定有序性，读/写有 happens-before，但不保证 `count++` 这类读改写原子；`AtomicInteger`/`AtomicReference` 用 CAS 保证单个变量的原子更新，高竞争会自旋，复杂多变量不变量仍要锁或事务。`final` 正确构造后的字段有安全初始化保证。

**代码场景**：`if (!inside.get(id)) inside.put(id,true)` 两个线程可能都通过检查再都写，是 check-then-act；用同一监视器包住检查与写、`ConcurrentHashMap.compute` 原子映射操作或 `AtomicBoolean.compareAndSet`。

**English cue:** `synchronized` gives mutual exclusion and visibility; `volatile` gives visibility but not compound atomicity; atomics give CAS on one variable.



## D6 · 12-26 周六（上午补课 + S3，晚间轻主课）

**目标**：上午补回错过的 Breadth 高3 + R2/V1，并完成 S3/S-V3；M1 本轮取消。晚上完成 S9/S10、R7 与 Quickfire D；其余时间休息，为 D7 两套模拟保留精力。

| 时间 | 内容 | 完成标准 |
|---|---|---|
| 09:00–09:35 | **A · Breadth 补课：EST-2 → REV-2 → OPS-1** | 每题先口述再看骨架：惊群→抖动/缓冲；大小+哈希+不可变 blob/引用计数；按正确性优先切旧版/限流/隔离/回放（答案见本日 D6 下方） |
| 09:35–09:45 | 休息 | 离开屏幕 |
| 09:45–10:15 | **B · R2 交易均值（补课）**：[r2-transactions-average](problems/r2-transactions-average/README.md)，限时 30 min | 修按客户求平均：全表→该客户、HALF_UP 2 位、空列表返回 0；只修代码不改测试（答案见本日 D6 下方） |
| 10:15–10:25 | 休息 | 走动、补水 |
| 10:25–10:55 | **C · V1 仅统计成功交易（补课）**：[v1-completed-average](problems/v1-completed-average/README.md)，限时 30 min | 只有该客户 COMPLETED 计入分子和分母，无成功交易返回 0；验证与 R2 的口径差异（答案见本日 D6 下方） |
| 10:55–11:05 | 休息 | 离开屏幕 |
| 11:05–11:35 | **Breadth：S3 缓存 + S-V3 删缓存失败** | S3 先 60–90 秒口述 cache-aside/穿透/击穿/雪崩/TTL；有余力再展开 S-V3（DB 提交后删缓存失败：TTL/重试/outbox/CDC/回填竞态）（答案见本日 D6 下方） |
| 11:35–20:50 | 午饭、午休、运动、晚饭 | 至少 2 小时真正离屏，不补新题 |
| 21:00–21:30 | **B：S9 可观测性 + S10 容错** | S9：SLO→日志/traceId→RED/USE→追踪→告警/runbook；S10：超时层层小于上游、有界重试+退避抖动、熔断、舱壁、降级 |
| 21:30–21:40 | 休息 | 离开屏幕 |
| 21:40–22:10 | **A：R7 报价重试**：[r7-pricing-retries](problems/r7-pricing-retries/README.md)，限时 30 min | 只重试 `TransientException`；总尝试最多 3 次含首次；`BusinessException` 原样直抛；其他非瞬态异常立即包装 `IllegalStateException(cause)` 一次；成功立即返回 |
| 22:10–22:25 | **C：Quickfire** `Q23/Q24` + `P4`；写错题卡 | synchronized vs ReentrantLock、wait 需 while；ConcurrentHashMap 复合操作原子、无 null；P4 输出 `-2147483648 2147483648` |
| 22:25 后 | 收尾休息 | 不再熬夜，保护周日两套模拟的精力 |

**穿插点**：R7 的“只重试瞬态”在 D3 S4 消费重试、明天 M3 再次出现；尝试次数=含首次，不要说过 3 次重试。

**本日实际题目（已直接拆到本段；完整题面/答案在 README 对应标题）**：
- **语言口述 **：Q23 `synchronized` 和 `ReentrantLock` 怎么选？`wait/notify` 为什么通常要配循环；Q24 `Collections.synchronizedMap` 与 `ConcurrentHashMap` 有何区别？`computeIfAbsent` 为什么有用。
- **输出预测 **：P4 整数溢出与类型提升（小代码先写输出，再展开答案）。

### D6 · 本日题目完整答案、要写代码与口述

> 先只按上面的时间和题面独立作答；完成后读这里。答案与代码都属于今天，不需要翻其他章节。

#### D6 Breadth 场景题答案：EST-2

###### EST-2 五十万台终端的午夜上报

**场景**：50 万台门店终端每天都要在 00:00:00 整点上报约 1 KB 的日终汇总。若都在午夜第一分钟到达，平均写入约多少？若随机打散到两小时呢？只算容量够不够判断设计？

**Scenario (English)**: Five hundred thousand store terminals report an approximately 1 KB end-of-day summary at exactly 00:00:00 every day. If all reports arrive during the first minute after midnight, what is the average write rate? What if they are spread randomly over two hours? Is a capacity calculation alone enough to judge the design?

**60 秒骨架**

- **数字**：全部挤在一分钟：500,000÷60≈**8,300 次/秒**；打散到 7,200 秒：≈**69 次/秒**。一天总量 500,000×1 KB≈500 MB，**存储很小，问题在瞬时并发、连接数和下游批任务**。
- **风险**：固定整点是惊群/重试同步；集中写库可能打满连接池、锁或 IO；失败后客户端同时重试会二次放大。
- **改法**：在可接受的 2 小时窗口随机抖动；边缘网关/消息队列缓冲削峰并限速；写入幂等（deviceId + 业务日期）防重；消费端批量入库、背压；报表读取落库或流式数据。
- **取舍**：数据新鲜度由实时变为最多延迟一个窗口；换取平滑负载和可预测成本。窗口长度要与门店对账时点确认。

**易错/追问**：看到数据量小就认为没问题；只说“上 Kafka”却不做上报打散，入口仍可能被打爆；忽略上游失败重试。

**English cue:** The payload is tiny, but the synchronized spike is the problem; jitter the reporting window and buffer writes, trading freshness for smooth load.

**完整英文示范（约 70 秒）**

> Five hundred thousand devices reporting one kilobyte each is only about five hundred megabytes a day, so storage is not the main issue. If every device sends at exactly midnight within one minute, that is more than eight thousand writes per second, and retries can make the spike worse. If we spread reports randomly over a two-hour window, the average is only about seventy per second. I would randomize the reporting time inside a business-approved window, accept reports through a rate-limited gateway or queue, and make ingestion idempotent on device ID plus business date. Consumers would batch writes into the database with backpressure. The trade-off is that reporting visibility becomes delayed by up to the jitter window instead of being instantaneous at midnight, so I would choose the window with the finance and operations teams and monitor queue lag and database saturation.

**复习映射**：S11、S4、S7、S-V6；也可作为 REV/EST 混合题。


#### D6 Breadth 场景题答案：REV-2

###### REV-2 按大小再逐字节比较，然后建符号链接去重

**场景**：上传存储服务先按文件大小找候选，发现大小相同就**逐字节比较内容**；相同则只保留原文件，并让新文件变成指向已有文件的符号链接以节省空间。请审查性能、正确性和运维风险。

**Scenario (English)**: An upload storage service first finds candidates by file size; when the sizes match, it **compares the contents byte by byte**. If they are identical, it keeps only the original file and turns the new file into a symlink to the existing file to save space. Review its performance, correctness, and operational risks.

**60 秒骨架**

- **性能**：每次上传同步读两个大文件逐字节比较，延迟和 IO 随文件大小线性增长；同大小文件多时要尝试多个候选；高并发上传更糟。
- **正确性/生命周期**：比较完到建链接之间原文件可能被改/删（TOCTOU）；原文件删除会产生悬空链接；若可修改原文件，内容去重后改一处会影响其他“副本”；并发上传两相同文件可能都判新。
- **改法**：上传流式计算强哈希（如 SHA-256），大小只是粗筛，哈希索引定位候选；加密哈希碰撞概率极低但严格正确性可再校验字节；内容写不可变 blob，元数据原子登记引用计数，逻辑删除减引用、归零后 GC；不让用户可见路径依赖别人的文件。
- **取舍**：哈希消耗 CPU、引用计数和 GC 增加复杂度；省存储并降低重复上传成本。加密/多租户、备份恢复、安全链接解析也要考虑。

**易错/追问**：只说“用 MD5”不说碰撞与校验策略；只按大小或哈希直接判重不处理生命周期；忽略符号链接遍历/权限和对象存储通常不支持真正硬/软链接。

**完整英文示范（约 75 秒）**

> The design makes upload latency depend on reading and comparing whole files. If many files share a size, one upload may be compared with several candidates, and files can change or disappear between the comparison and symlink creation. A symlink can also dangle when the original is deleted, and backups and access controls become harder. I would move deduplication off the synchronous upload path: stream the upload while computing a strong content hash such as SHA-256, use size as a cheap prefilter, and look up that hash in a metadata index. Because a collision is extremely unlikely but not impossible, I can verify bytes on a suspected match or use a content-addressed store that verifies on write. Stored content should be immutable and reference-counted, with the deduplication metadata inserted atomically; deleting a logical file decrements the reference, and garbage collection removes a blob only at zero. The trade-off is hashing CPU plus metadata and GC complexity for lower storage and upload latency, and for strict correctness I would keep exact-byte verification before trusting a match.

**复习映射**：R11 文件去重、S-X7 文件上传、S-V3 缓存/一致性思想可迁移到引用计数。


#### D6 Breadth 场景题答案：OPS-1

###### OPS-1 CPU 很重的新服务还有难查的 bug

**场景**：新建的实时定价/风控引擎 CPU 占用很高，偶发在特殊输入下算错结果；根因可能要几天才能定位，但业务不能停。你如何临时保障服务，同时修复？

**Scenario (English)**: A new real-time pricing/risk engine has high CPU usage and occasionally computes wrong results on unusual inputs. Finding the root cause may take days, but the business cannot stop. How would you temporarily protect the service while you fix it?

**60 秒骨架**

- **先保护正确性**：会算错价/风险的路径优先用 feature flag/kill switch 切回旧稳定版本或确定性简单兜底，暂停新路径全量放量；不要只加并发让错误结果更多更快。
- **有限继续服务**：若只有部分输入出错，可精准拦截/转人工或只让已知安全流量进入新引擎；限制并发与队列、隔离 worker 池，超出部分走旧版/降级，保留业务连续性。绝不能静默返回未验证新结果。
- **并行定位**：保存失败输入、版本、模型/规则参数用于重放；CPU profile、线程 dump、日志/指标定位热点或竞争；补最小回归与性质测试。
- **恢复与取舍**：修复在 flag 后灰度、canary，比较新旧结果/错误率再放量。暂时旧版能力较弱或吞吐较低，是用质量/功能换正确性与可用性。

**易错/追问**：把 workaround 说成“重启机器/加线程”；在未确认安全前继续扩大流量；修好后不保留开关与回放；忽略错误结果已经写出的数据需对账/修正。

**完整英文示范（约 75 秒）**

> First I would separate stopping the harm from finding the root cause. If the new engine is producing incorrect results, correctness wins: I would use a feature flag or traffic switch to route affected workloads back to the previous stable version or a simpler deterministic fallback, and pause rollout of the new path. I would not just add more threads, because if the code is CPU-bound that makes contention worse and spreads bad outputs. To keep as much service as possible, I would cap concurrency around the safe CPU budget, use a bounded queue with backpressure, and isolate these workers from critical request threads. If the bug only affects certain inputs, I could temporarily reject or route those cases while keeping known-good traffic. In parallel I would capture failing inputs, logs, thread dumps and CPU profiles, reproduce the bug, add a regression test, then release behind the flag with canary metrics. The trade-off is temporarily lower quality or throughput and possible business delay, but we keep serving safely without corrupting results.

**复习映射**：S10 容错、S12 发布、S6、R7 分类。



#### D6 编码答案：R2 交易均值 + V1 仅统计成功交易

##### 2.7  R2  交易 API：均值（Transaction API: average）· 修 bug

平均交易额用错了分母：接口把全表交易都算了进去。适合练“先写测试复现、再改查询”。

**开场问法（English）**

> “This transactions endpoint returns the whole table, and the average looks wrong. Fix the average.”
>
> **→** 根因是 `customerId` 没进查询，分子分母都是全表。改成按 `customerId` 查、空列表返回 0、`HALF_UP` 保留 2 位。
>
> **EN｜** The bug is that `customerId` never reaches the query: both the sum and the count are global. I query by customer, return zero for an empty list, and round `HALF_UP` to two decimals.

**现有代码（节选）**

**R2Before.java**

```java
package com.example.transactions.service;

import com.example.transactions.domain.Transaction;
import com.example.transactions.repo.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<Transaction> list() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public BigDecimal averagePerCustomer(String customerId) {
        List<Transaction> all = repo.findAll();
        if (all.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal sum = all.stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(all.size()), 2, RoundingMode.HALF_UP);
    }
}
```

**问题**

- `customerId` 根本没进查询：分子和分母都是全表，分母还不是该客户的交易数。
- 起始代码对整张表为空的情况已有 `all.isEmpty()` 保护，不会除零；但当某个客户没有交易、其他客户有交易时，`all` 并不为空，接口会错误地返回全表均值，而不是 `0`。
- 列表没有分页/过滤，数据量大时内存和响应都不可控。
- 均值没有按交易状态过滤（`FAILED` 是否计入未定义）。

**最小修改**

**R2After.java**

```java
// TransactionRepository
List<Transaction> findByCustomerId(String customerId);

// TransactionService
public BigDecimal averagePerCustomer(String customerId) {
    List<Transaction> list = repo.findByCustomerId(customerId);
    if (list.isEmpty()) {
        return BigDecimal.ZERO;
    }
    BigDecimal sum = list.stream()
            .map(Transaction::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    return sum.divide(BigDecimal.valueOf(list.size()), 2, RoundingMode.HALF_UP);
}
```

**补测试**

- A 三笔 10/20/15：均值 15.00；B 一笔 5：均值 5.00。
- 空客户：返回 0，不抛异常；除不尽：按 HALF_UP 保留 2 位。
- B 有交易时查 A：结果仍只基于 A 的交易，不受 B 影响。

> **→** 根因是 `customerId` 没有进查询：分子和分母都是全表，分母还不是该客户的交易数。修法是按 `customerId` 查交易，空列表返回 0，`HALF_UP` 保留 2 位；列表接口仍返回全表，分页是下一个迭代。
>
> **EN｜** The bug is that `customerId` never reaches the query: both the sum and the count are global. I query by customer, return zero for an empty result and round `HALF_UP` to two decimals. The list endpoint still returns everything; pagination is the next change.

**口述（60 秒）**

> **中**：测试期望 A 的均值 15.00，实际 12.50；根因是 customerId 没进查询，分子分母都是全表。修法是按客户查询、空值返回 0、HALF_UP 两位；取舍是 FAILED 是否计入需要业务定，并用测试固定。
>
> **EN**：The test expects 15.00 for customer A but gets 12.50 — customerId never reaches the query. I filter by customer, return zero for an empty result and round HALF_UP to two decimals. Whether FAILED counts is a business decision to pin with a test.

###### V1 变形题：只统计 `COMPLETED` 的交易（自编）

**English ticket:** Change `averagePerCustomer(customerId)` so only that customer's `COMPLETED` transactions count in both the numerator and the denominator, and return `0` when the customer has no completed transactions even if `FAILED` transactions exist. Keep `list()` and the `HALF_UP` rounding unchanged, and add a repository query by customer and status instead of loading all transactions.

**题目（在 R2 修复之后）**：业务确认平均交易额只统计该客户 `COMPLETED` 的交易，`FAILED` 不计入分子，也不计入分母。客户没有成功交易时返回 `0`；`list()` 和其他成功交易的计算保持不变。先定口径、先写测试，再改实现。

**相对 R2 的改动**

- 仓储增加按客户和状态查询；服务不再先查该客户全部交易再手动过滤。
- `TransactionRepository.java`：

```java
package com.example.transactions.repo;

import com.example.transactions.domain.Transaction;
import com.example.transactions.domain.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByCustomerId(String customerId);

    List<Transaction> findByCustomerIdAndStatus(String customerId, TransactionStatus status);
}
```

- `TransactionService.java` 的参考实现（保留 `list()` 与构造器不变）：

```java
package com.example.transactions.service;

import com.example.transactions.domain.Transaction;
import com.example.transactions.domain.TransactionStatus;
import com.example.transactions.repo.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<Transaction> list() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public BigDecimal averagePerCustomer(String customerId) {
        List<Transaction> completed =
                repo.findByCustomerIdAndStatus(customerId, TransactionStatus.COMPLETED);
        if (completed.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal sum = completed.stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(completed.size()), 2, RoundingMode.HALF_UP);
    }
}
```

**完整验收测试**（`src/test/java/com/example/transactions/V1AcceptanceTest.java`；原 `TransactionServiceTest` 继续保留）：

```java
package com.example.transactions;

import com.example.transactions.domain.Transaction;
import com.example.transactions.domain.TransactionStatus;
import com.example.transactions.repo.TransactionRepository;
import com.example.transactions.service.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class V1AcceptanceTest {

    @Autowired
    TransactionService service;

    @Autowired
    TransactionRepository repo;

    @BeforeEach
    void seed() {
        repo.deleteAll();
        repo.saveAll(List.of(
                new Transaction("A", new BigDecimal("10.00"), TransactionStatus.COMPLETED),
                new Transaction("A", new BigDecimal("20.00"), TransactionStatus.COMPLETED),
                new Transaction("A", new BigDecimal("91.00"), TransactionStatus.FAILED),
                new Transaction("B", new BigDecimal("7.00"), TransactionStatus.FAILED),
                new Transaction("C", new BigDecimal("5.00"), TransactionStatus.COMPLETED)));
    }

    @Test
    void failedTransactionsAreExcludedFromNumeratorAndDenominator() {
        // (10 + 20) / 2 = 15.00, not (10 + 20 + 91) / 3 = 40.33.
        assertThat(service.averagePerCustomer("A")).isEqualByComparingTo("15.00");
    }

    @Test
    void customerWithOnlyFailedTransactionsGetsZeroNotGlobalAverage() {
        assertThat(service.averagePerCustomer("B")).isEqualByComparingTo("0");
    }

    @Test
    void completedCustomerIsUnaffectedByOtherCustomersFailures() {
        assertThat(service.averagePerCustomer("C")).isEqualByComparingTo("5.00");
        assertThat(service.averagePerCustomer("Z")).isEqualByComparingTo("0");
        assertThat(service.list()).hasSize(5);
    }
}
```

**边界与取舍**：状态过滤先由业务确认并写入测试；数据库层按 `(customer_id, status)` 查询比取全量再过滤更稳，数据量大时可考虑相应复合索引。若以后要统计多种状态，应把允许的状态集合显式参数化，不能靠调用方记忆默认口径。

**口述（60 秒）**

> **中**：R2 修好后我先把“只统计成功交易”写进测试。A 有 10、20 两笔成功和 91 的失败，均值应是 15.00 而不是 40.33；B 只有失败交易时应返回 0，不能借用全表均值。实现改成 `findByCustomerIdAndStatus(..., COMPLETED)`，分子分母都只来自返回列表，空列表返回 0，仍两位 HALF_UP；`list()` 不变。取舍是状态口径必须由业务确认并测试固定，查询可借助客户和状态复合索引。
>
> **EN**: After fixing R2, I first pin the rule in tests: only completed transactions count. Customer A has completed amounts 10 and 20 plus a failed 91, so the average is 15.00, not 40.33; customer B with only failed rows must get zero, not a global average. I query by customer and `COMPLETED`, derive both numerator and count from that list, return zero for an empty result and keep two-decimal HALF_UP rounding. `list()` is unchanged. The business must confirm the status rule, and a customer/status composite index can support it.


#### D6 Breadth 主题答案：S3 Caching + S-V3

##### 1.4  S3  Caching（缓存）

用缓存降低读延迟，同时讲清一致性与失效。

**开场问法（English）**

> “Product configuration is read a hundred times more than it's written. How would you add a cache, and how do you keep it from serving stale data?”

##### 本日白板图 B2  缓存（cache-aside）

```mermaid
flowchart LR
    C["Client"] --> A["API service"]
    A -->|"1 read"| K["Cache"]
    K -->|"2a hit"| A
    K -->|"2b miss"| D[("Database")]
    D -->|"3 fill"| K
    D -->|"return result"| A
    A -.->|"write commit DB first"| D
    A -.->|"invalidate or retry with TTL"| K
```

**口述**：读先查缓存，命中返回；未命中读数据库再回填，Key 加 TTL。写先提交数据库再删缓存，删失败重试并用 TTL 限制陈旧；热点 key 防击穿，更新后用版本或延迟双删缓解旧读回填。取舍是延迟与数据库负载改善，但引入最终一致窗口。

**3 分钟答法（中文）**

1. 澄清读写比例、可接受陈旧时间、热点、缓存容量。
2. 模式：cache-aside（读未命中回源并回填，写后删缓存）或 write-through。
3. 失效：TTL + 主动删除；先更新 DB 再删缓存；必要时延迟双删/CDC。
4. 异常：穿透（空值缓存/布隆）、击穿（singleflight/互斥）、雪崩（TTL jitter）。
5. 指标：命中率、回源 QPS、延迟、脏读。

**3 分钟口述（English）**

> First I clarify the read/write ratio and how stale a read may be. I put a cache-aside layer in front with a TTL and explicit invalidation on writes. For a hot key I add single-flight or a short lock so only one request reloads. The trade-off is a bounded staleness window versus database load.

**加分点与易错点**

- 缓存不是数据库，必须能降级回源。
- 热 key 用本地缓存/分片；大 key 要拆分。
- 删缓存失败要有重试/消息补偿。
- 强一致场景不要用 cache-aside。

**追问（基于开场题深挖）**

- **先删缓存还是先更新 DB？（Delete the cache first or update the DB first?）**

> **→** 先更新 DB，再删缓存。若先删缓存，删完到事务提交之间有人回源，会把旧值写回并一直脏到 TTL。即便如此仍有“删缓存前读到旧值并回填”的窗口，可用延迟双删或订阅 binlog 删缓存兜底；代价是多一次删除和短暂不一致。
>
> **EN｜** Update the database first, then delete the cache. If you delete first, a reader between the delete and the commit can repopulate the cache with the old value, and it stays stale until the TTL expires. Even then a window remains, so add a delayed double-delete or a binlog-driven delete; the cost is one extra delete and a short period of inconsistency.

- **缓存击穿、穿透、雪崩分别怎么处理？（How do you handle cache breakdown, penetration and avalanche?）**

> **→** 穿透是查不存在的 key：空值缓存 + 布隆过滤器 + 参数校验。击穿是热点 key 过期瞬间回源：`singleflight`/互斥重建、逻辑过期 + 异步刷新。雪崩是大量 key 同时过期或缓存整体不可用：TTL 加随机抖动、本地缓存兜底、限流熔断后降级直读 DB。
>
> **EN｜** Penetration means lookups for keys that do not exist: cache the null result, add a Bloom filter, validate parameters. Stampede is a hot key expiring: use singleflight or a mutex to rebuild it, or logical expiry with an async refresh. Avalanche is many keys expiring together or the cache going down: jitter the TTLs, keep a local cache as fallback, and degrade to the database behind a circuit breaker.

- **如何保证缓存与 DB 最终一致？（How do you keep cache and DB eventually consistent?）**

> **→** 不追求强一致：写路径“更新 DB → 删缓存”，删除失败进消息重试；再用 CDC 订阅 binlog 异步删一遍兜底；读回源时带版本号，旧版本不回填。关键读（余额、保单状态）绕过缓存直读主库，其余接受秒级陈旧，并监控命中率与回源 QPS。
>
> **EN｜** I would not promise strong consistency: the write path is update-then-delete, a failed delete goes to a retry queue, and CDC on the binlog does a second delete as a safety net; values carry a version so a stale read cannot overwrite a newer one. Balance and policy-status reads bypass the cache, everything else tolerates a few seconds of staleness, and I would watch hit rate and origin QPS.

###### S-V3  缓存：数据库更新成功，但删除缓存失败

**题目**：cache-aside 写路径先更新数据库再删除缓存，但删除缓存这次失败了，下一次读会拿到旧值。怎么降低不一致时间？

**English:** The cache-aside write path updates the database and then deletes the cache entry, but this delete fails, so the next read returns a stale value. How can you reduce the inconsistency window?

**答题要点**

- 先承认这是可接受的短暂不一致还是必须强一致。强一致查询应绕过缓存或使用带版本/事务校验的方案；大多数场景接受最终一致并用 TTL 限制陈旧窗口。
- 简单方案：数据库提交后删除缓存失败要重试；设合理 TTL 兜底；写路径不要把已经提交的数据库回滚，响应可如实说明或记录指标。下次读回填前仍可能读到旧值，因此 TTL 是边界。
- 更可靠方案：更新数据库时同事务写 outbox 失效事件，提交后消费者/中继重试删除；或用 binlog/CDC 捕获变更再驱逐。删除操作应幂等，失败重试直到成功或告警。
- 经典竞态：读请求在写提交前读到旧值，写删缓存后读又把旧值回填。可用延迟双删降低概率，或缓存带数据库版本/更新时间，回填前校验；也可用互斥或版本化 value。没有银弹，都是延迟与复杂度换一致性。

> **中**：先把目标定成短暂最终一致：删除失败要重试，TTL 限制最坏陈旧时间；更稳的是同事务 outbox 或 binlog 驱动失效，消费端幂等重试。还要防旧读回填：用版本校验或延迟二次删除。代价是延迟和组件复杂度，强一致就读库或版本校验。
>
> **EN**: First decide whether brief eventual consistency is acceptable. On delete failure, retry and rely on a bounded TTL; a transactional outbox or binlog/CDC invalidation is more reliable, with idempotent retries. A stale read can refill after invalidation, so use delayed double delete or version checks. The trade-off is added latency and infrastructure; strong consistency means bypassing the cache or validating versions.


#### D6 Breadth 主题答案：S9 可观测性 + S10 容错

##### 1.10  S9  Observability（可观测性）

出问题时，怎么快速知道哪里坏了。

**开场问法（English）**

> “A customer says a page takes five seconds. How would you find where the time goes?”

**3 分钟答法（中文）**

1. 澄清 SLO、关键路径、告警对象。
2. 日志：结构化、traceId、级别、脱敏。
3. 指标：RED（rate/errors/duration）或 USE；业务指标。
4. Trace：跨服务传播、采样、慢调用。
5. 告警：症状告警、runbook、dashboard。

**3 分钟口述（English）**

> First I clarify the SLO and where the request spends its time. I correlate logs, metrics and traces by request id, then alert on symptoms that page a human, not on every metric. The trade-off is telemetry cost and cardinality versus visibility.

**加分点与易错点**

- 告警必须可执行，避免噪声。
- 业务指标比 CPU 更接近用户。
- 采样率可调，避免 tracing 拖垮系统。

**追问（基于开场题深挖）**

- **如何定位一个慢请求？（How do you find where a slow request spends its time?）**

> **→** 先看 trace：用 traceId 把网关 → 服务 → DB/缓存 的每一跳串起来，找耗时占比最大的 span；再看 RED 指标，判断是个例还是一批；最后用慢查询日志、GC 日志、线程 dump 佐证。没有 trace 时，用带时间戳的日志二分。
>
> **EN｜** Start from the trace: follow the traceId across gateway, service, DB and cache, and find the span that owns most of the latency. Then check RED metrics to tell a single slow request from a pattern, and corroborate with slow-query logs, GC logs or a thread dump. Without tracing, bisect using timestamped logs.

- **告警太多怎么办？（How do you fix alert fatigue?）**

> **→** 只对用户可感知的症状告警（错误率、P99、可用性），阈值从 SLO 的错误预算推出来；原因指标进看板，不下发告警；同一根因做聚合和抑制，分级（P1 电话、P2 工单）；定期退役从不触发的规则。标准：每条告警都能对应一个动作。
>
> **EN｜** Alert only on user-visible symptoms — error rate, P99, availability — with thresholds derived from the SLO's error budget; keep cause metrics on dashboards. Group and suppress by root cause, tier the alerts (P1 pages, P2 tickets), and retire rules that never fire. Every alert should map to an action.

- **如何做全链路 trace？（How do you implement end-to-end tracing?）**

> **→** 入口生成 traceId，通过 HTTP header 与 MQ 属性逐跳透传；每跳创建 span（父 span、耗时、标签）；异步和线程池要手动传上下文（MDC）；采样用头部采样 + 尾部采样保留慢请求和失败请求；traceId 打进日志，日志与 trace 互跳。
>
> **EN｜** Create a traceId at the edge and propagate it through HTTP headers and message attributes; each hop emits a span with parent id, timing and tags. Pass context manually across thread pools and async boundaries, sample with head plus tail sampling to keep slow and failed requests, and put the traceId in every log line so logs and traces link both ways.

##### 1.11  S10  Resilience（容错）

下游变慢/失败时，系统怎么不雪崩。

**开场问法（English）**

> “One dependency starts timing out and suddenly our whole service is down. How do you keep the blast radius small?”

**3 分钟答法（中文）**

1. 澄清依赖、SLA、失败影响、降级策略。
2. 超时：每层设置，且短于上游超时。
3. 重试：仅幂等调用，指数退避 + jitter，有上限。
4. 熔断：失败率/慢调用阈值；半开探测。
5. 隔离/降级：线程池/信号量、舱壁、兜底响应。

**3 分钟口述（English）**

> First I bound every call with a timeout smaller than the caller budget, retry only transient errors with jitter and a cap, and put a circuit breaker in front of a failing dependency. If it stays down, I degrade to a cheaper response. The trade-off is availability versus freshness or completeness.

**加分点与易错点**

- 重试会放大流量，必须配合熔断/限流。
- 降级方案要业务确认。
- 混沌演练验证。

**追问（基于开场题深挖）**

- **如何避免重试风暴？（How do you avoid a retry storm?）**

> **→** 重试要有上限、指数退避 + jitter，只对幂等操作评估重试瞬态错误：超时、部分可恢复的 5xx，以及遵守 `Retry-After`、有预算的 429；其余一般 4xx 不重试，501 等确定性 5xx 也不盲目重试；重试收敛到一层，别客户端和网关都重试做乘法；下游熔断时快速失败；用 retry budget 把总重试量和整体成功率挂钩。
>
> **EN｜** Bound retries with exponential backoff and jitter, retry only idempotent and retryable failures (timeouts, some transient 5xx, and an honorably-budgeted 429) and never most other 4xx, and collapse retries to one layer — client and gateway both retrying multiplies load. Fail fast when the dependency's circuit is open, and cap total retries with a retry budget tied to the success rate.

- **熔断和限流区别？（Circuit breaking vs rate limiting — what is the difference?）**

> **→** 限流在入口按速率挡，保护自己不过载，返回 429；熔断在出口按失败率挡，下游异常时快速失败，避免线程/连接被拖死，返回降级值。一个防过载、一个隔离故障，通常配合使用，熔断期间用本地限流兜底。
>
> **EN｜** Rate limiting protects the ingress by capping the request rate and returning 429; a circuit breaker protects the egress by failing fast when a dependency's error rate crosses a threshold, so threads and connections are not consumed. One prevents overload, the other isolates failure; they are usually combined.

- **降级方案怎么选？（How do you choose a degradation strategy?）**

> **→** 按业务可接受度排序：返回缓存/默认值 → 只读降级（关写/关非核心）→ 异步排队稍后处理 → 静态兜底页。选择看用户可见影响、一致性要求和能否补偿；用 feature flag 预演，并明确恢复条件（自动探测还是人工）。
>
> **EN｜** Rank degradations by business impact: cached or default values, then read-only mode, then queue-and-process-later, then a static fallback page. Choose based on user-visible impact, consistency needs and whether the action is compensable; rehearse behind a feature flag and define the recovery condition.


#### D6 编码答案：R7 重试（含 V3/V6）

##### 2.12  R7  下游重试 / 熔断（Downstream retry / circuit breaker）· 修 bug

报价服务依赖下游定价接口。现有代码在失败后不区分异常类型，最多连续尝试 3 次（含首次），且没有退避，反而会把下游打得更重。

**开场问法（English）**

> “When the pricing service gets slow, our retries make it worse. How do you bound the retries, and where does the circuit breaker go?”
>
> **→** 超时设短、重试有上限 + 退避 + jitter，只重试可重试错误；熔断放在调用方，半开探测恢复。
>
> **EN｜** Set a short timeout, cap retries with backoff and jitter, and retry only retryable failures. Put the circuit breaker on the caller side with a half-open probe to recover.

**现有代码（节选）**

**R7Before.java**

```java
package com.example.pricing;

/**
 * Fetches quotes from the pricing dependency, retrying up to 3 times.
 */
public class QuoteService {

    private static final int MAX_ATTEMPTS = 3;

    private final PricingClient client;

    public QuoteService(PricingClient client) {
        this.client = client;
    }

    public Quote fetchQuote(String id) {
        RuntimeException last = null;

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                return client.get(id);
            } catch (BusinessException e) {
                last = e;
            } catch (TransientException e) {
                last = e;
            } catch (Exception e) {
                last = new IllegalStateException(e);
            }
        }
        throw last;
    }
}
```

**问题**

- 没有超时；下游 hang 住会拖死线程池。
- 立即重试放大流量，可能引发重试风暴。
- 没有幂等保证；写操作重试可能重复。
- 没有熔断/降级，下游持续故障时仍然打满。

**最小修改**

**R7After.java**

```java
package com.example.pricing;

public class QuoteService {

    private static final int MAX_ATTEMPTS = 3;

    private final PricingClient client;

    public QuoteService(PricingClient client) {
        this.client = client;
    }

    public Quote fetchQuote(String id) {
        RuntimeException last = null;
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                return client.get(id);
            } catch (BusinessException e) {
                throw e;                    // 业务错误不重试
            } catch (TransientException e) {
                last = e;
            } catch (Exception e) {
                throw new IllegalStateException("Non-retryable failure", e);
            }
        }
        throw last;
    }
}
```

注：如果改用 Spring Retry / Resilience4j，两个注解的切面顺序才决定语义——重试在外、熔断在内；当前实现是手写重试循环，没有注解依赖。

**补测试**

- 下游持续抛 `TransientException`：总共尝试 3 次，最终抛出的仍是 `TransientException`。
- 先瞬态失败再恢复：在尝试次数预算内返回成功报价。
- `BusinessException`：直接抛出，调用次数为 1。
- 非瞬态的其他异常（例如 `PricingClient.get` 抛 `IOException`）：也立即包装成 `IllegalStateException` 抛出，调用次数为 1，不能进入下一轮。
- 超时、退避/jitter、熔断、降级是生产化的下一步，不在当前最小修复内；若要加入，应另写对应测试。

> **→** 根因是 `BusinessException` 被捕获后只记录不抛出，而且兜底的 `catch (Exception)` 也会进入下一轮，导致业务错误和其他非瞬态异常都被尝试三次。修法是只让 `TransientException` 继续循环；`BusinessException` 原样立即抛出，其他异常立即包装成 `IllegalStateException` 抛出。最多 3 次尝试保持不变；超时、退避和熔断是下一步。
>
> **EN｜** The loop catches `BusinessException` without rethrowing, and its generic `catch (Exception)` also continues the loop, so business errors and other non-transient failures are tried three times. I retry only `TransientException`, rethrow `BusinessException` immediately, and wrap any other exception in `IllegalStateException` and throw it at once. The bound of three total attempts stays; timeouts, backoff and a circuit breaker come next.

**口述（60 秒）**

> **中**：测试里业务错误被调用了三次；根因是 BusinessException 被吞掉后继续循环，泛化的 catch(Exception) 也会重试。修法是只让 TransientException 重试，业务异常原样立即抛，其他异常立即包装抛出；最多三次尝试。取舍是只修正异常分类，超时、退避和熔断下一步再做。
>
> **EN**：The test shows a business error invoked three times because it is swallowed and the loop continues; the generic catch retries other failures too. I retry only TransientException, rethrow BusinessException immediately, and wrap-and-throw anything else, keeping a cap of three attempts. Timeouts, backoff and a breaker are follow-up work.

###### V3 变形题：异常分类矩阵（自编验证变形）

**English ticket:** Do not add a production API. Add tests that prove the retry contract: at most three total attempts including the first; only `TransientException` is retryable; persistent transient failures propagate the original exception type; recovery after transient failures can succeed; `BusinessException` is rethrown immediately as the same instance; and any other checked exception causes exactly one call and is immediately wrapped in `IllegalStateException` with the original cause. Use the corrected R7 implementation.

**题目（在 R7 修复之后）**：不新增生产 API，用一组测试证明重试逻辑严格满足：最多尝试 3 次（含首次）；只有 `TransientException` 可以重试；持续瞬态失败最终保留原异常类型；瞬态失败后恢复可成功；`BusinessException` 原样立即抛出；其他受检异常只调用一次并立即包装为带原始 cause 的 `IllegalStateException`。

**参考实现**：如果做的是独立 `problems/v3-retry-matrix` 项目，先把它起始的 `QuoteService` 改成与下面一致的 **R7After**（该项目的起始类仍保留会重试异常的旧实现，验收测试会抓住）；如果是在 R7 项目上做 V3 变形，直接使用刚纠正的 **R7After**（`MAX_ATTEMPTS = 3`；`BusinessException` 直接 `throw e`；非瞬态的 `Exception` 用 `throw new IllegalStateException("Non-retryable failure", e)` 立即抛出；循环只因 `TransientException` 继续）。如果把 `catch (Exception)` 写回 `last = new IllegalStateException(e)`，下面的非瞬态测试会失败并显示调用次数为 3。

**完整验收测试**（`src/test/java/com/example/pricing/V3AcceptanceTest.java`，原 `QuoteServiceTest` 保留）：

```java
package com.example.pricing;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V3AcceptanceTest {

    @Test
    void persistentTransientFailureMakesThreeAttemptsAndPreservesType() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new TransientException("timeout");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(TransientException.class)
                .hasMessage("timeout");
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void transientFailuresOnFirstTwoAttemptsThenSuccessReturnsQuote() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            if (calls.incrementAndGet() <= 2) {
                throw new TransientException("temporary timeout");
            }
            return new Quote(id, new BigDecimal("42.00"));
        });

        Quote quote = service.fetchQuote("q1");

        assertThat(quote.price()).isEqualByComparingTo("42.00");
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void businessFailureIsRethrownImmediatelyWithOneCall() {
        AtomicInteger calls = new AtomicInteger();
        BusinessException original = new BusinessException("unknown product");
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw original;
        });

        assertThatThrownBy(() -> service.fetchQuote("q1")).isSameAs(original);
        assertThat(calls.get()).isEqualTo(1);
    }

    @Test
    void nonTransientCheckedExceptionIsWrappedAndNotRetried() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new IOException("bad payload");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Non-retryable failure")
                .hasCauseInstanceOf(IOException.class)
                .hasRootCauseMessage("bad payload");
        assertThat(calls.get()).isEqualTo(1);
    }
}
```

**口述（60 秒）**

> **中**：V3 用异常矩阵验证重试边界。持续瞬态失败最多调用 3 次，最终仍抛原 `TransientException`；前两次瞬态失败第三次成功就返回报价。业务异常必须原样立即抛出；`IOException` 等其他受检异常也只调用一次，立即包装成带 cause 的 `IllegalStateException`。关键是总共三次尝试而不是三次重试，而且不能再用过宽的 catch 把未知异常带进下一轮；补充这些测试不是给生产逻辑增加熔断。
>
> **EN**: V3 verifies the retry boundary with an exception matrix. A persistent transient failure is attempted exactly three times and still propagates as `TransientException`; transient failures on attempts one and two followed by success return the quote. A business failure is rethrown as the same instance immediately, and another checked exception such as `IOException` is wrapped in `IllegalStateException` with its cause after one call. The cap is three total attempts, and the broad catch must not send unknown failures into another iteration. These tests do not claim that a circuit breaker is implemented.

###### V6 变形题：可配置重试次数（自编，M3 第二阶段）

**English ticket:** Replace the hard-coded attempt budget with a configurable one while keeping existing callers compatible. Add `public QuoteService(PricingClient client, int maxAttempts)`; if `maxAttempts < 1`, throw `IllegalArgumentException` immediately with a message that mentions `maxAttempts`. Keep `public QuoteService(PricingClient client)` defaulting to three total attempts. Only `TransientException` consumes an attempt: a persistent transient failure makes exactly `maxAttempts` calls and propagates the original type; if the first `maxAttempts - 1` calls fail transiently and call `maxAttempts` succeeds, return the quote. `BusinessException` and other non-transient exceptions are attempted only once regardless of `maxAttempts`; non-transient checked exceptions are wrapped immediately with their cause. Existing fixed-three tests must stay green.

**题目（在 R7 正确分类重试、V3 异常矩阵通过之后）**：把总尝试次数从写死的 3 改成可配置，同时保持旧调用兼容。新增 `public QuoteService(PricingClient client, int maxAttempts)`：`maxAttempts < 1` 时构造器立即抛 `IllegalArgumentException`。保留 `public QuoteService(PricingClient client)`，默认仍为 3 次。仍然只重试 `TransientException`，其他异常一次都不能多试。

**完整参考实现（替换 `QuoteService.java`；旧单参数构造器保留）**

```java
package com.example.pricing;

public class QuoteService {

    private static final int DEFAULT_MAX_ATTEMPTS = 3;

    private final PricingClient client;
    private final int maxAttempts;

    public QuoteService(PricingClient client) {
        this(client, DEFAULT_MAX_ATTEMPTS);
    }

    public QuoteService(PricingClient client, int maxAttempts) {
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("maxAttempts must be at least 1");
        }
        this.client = client;
        this.maxAttempts = maxAttempts;
    }

    public Quote fetchQuote(String id) {
        RuntimeException last = null;
        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            try {
                return client.get(id);
            } catch (BusinessException e) {
                throw e;                    // 业务错误不重试
            } catch (TransientException e) {
                last = e;                   // 只有瞬态错误消耗剩余尝试次数
            } catch (Exception e) {
                throw new IllegalStateException("Non-retryable failure", e);
            }
        }
        throw last;
    }
}
```

**调用次数矩阵（N = `maxAttempts`，必须 ≥ 1）**

| 下游行为 | N=1 | N=3 | N=5 | 最终结果 |
|---|---:|---:|---:|---|
| 每次都抛 `TransientException` | 1 次 | 3 次 | 5 次 | 抛出最后一次的 `TransientException` |
| 前 N−1 次瞬态失败，第 N 次成功 | 1 次 | 3 次 | 5 次 | 返回报价，成功后不再调用 |
| 第一次就成功 | 1 次 | 1 次 | 1 次 | 返回报价 |
| 抛 `BusinessException` | 1 次 | 1 次 | 1 次 | 原异常实例立即抛出 |
| 抛 `IOException` 等非瞬态异常 | 1 次 | 1 次 | 1 次 | 立即包装为带 cause 的 `IllegalStateException` |

**完整验收测试**（`src/test/java/com/example/pricing/V6AcceptanceTest.java`，原 `QuoteServiceTest` 保留）：

```java
package com.example.pricing;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V6AcceptanceTest {

    @Test
    void rejectsNonPositiveMaxAttempts() {
        assertThatThrownBy(() -> new QuoteService(id -> null, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("maxAttempts");
        assertThatThrownBy(() -> new QuoteService(id -> null, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void oldSingleArgumentConstructorDefaultsToThreeAttempts() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new TransientException("timeout");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(TransientException.class)
                .hasMessage("timeout");
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void persistentTransientFailureUsesExactlyConfiguredBudget() {
        for (int maxAttempts : new int[]{1, 3, 5}) {
            AtomicInteger calls = new AtomicInteger();
            QuoteService service = new QuoteService(id -> {
                calls.incrementAndGet();
                throw new TransientException("timeout-" + id);
            }, maxAttempts);

            assertThatThrownBy(() -> service.fetchQuote("q1"))
                    .isInstanceOf(TransientException.class)
                    .hasMessage("timeout-q1");
            assertThat(calls.get()).as("maxAttempts=%s", maxAttempts).isEqualTo(maxAttempts);
        }
    }

    @Test
    void recoversOnFinalAllowedAttemptWithoutExtraCall() {
        int maxAttempts = 5;
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            if (calls.incrementAndGet() < maxAttempts) {
                throw new TransientException("still unavailable");
            }
            return new Quote(id, new BigDecimal("42.00"));
        }, maxAttempts);

        Quote quote = service.fetchQuote("q1");

        assertThat(quote.price()).isEqualByComparingTo("42.00");
        assertThat(calls.get()).isEqualTo(5);
    }

    @Test
    void nonRetryableFailuresIgnoreLargeBudget() {
        AtomicInteger businessCalls = new AtomicInteger();
        BusinessException business = new BusinessException("unknown product");
        QuoteService businessService = new QuoteService(id -> {
            businessCalls.incrementAndGet();
            throw business;
        }, 10);
        assertThatThrownBy(() -> businessService.fetchQuote("q1")).isSameAs(business);
        assertThat(businessCalls.get()).isEqualTo(1);

        AtomicInteger checkedCalls = new AtomicInteger();
        QuoteService checkedService = new QuoteService(id -> {
            checkedCalls.incrementAndGet();
            throw new IOException("bad payload");
        }, 10);
        assertThatThrownBy(() -> checkedService.fetchQuote("q1"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Non-retryable failure")
                .hasCauseInstanceOf(IOException.class)
                .hasRootCauseMessage("bad payload");
        assertThat(checkedCalls.get()).isEqualTo(1);
    }

    @Test
    void immediateSuccessMakesExactlyOneCall() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            return new Quote(id, new BigDecimal("7.50"));
        }, 5);

        assertThat(service.fetchQuote("q1").price()).isEqualByComparingTo("7.50");
        assertThat(calls.get()).isEqualTo(1);
    }
}
```

**边界与兼容性**：旧构造器只是委托给新构造器，不改变调用方源码或二进制签名；`maxAttempts=1` 表示不允许重试但仍会执行首次调用，所以循环后 `last` 必非空。非法上限在构造阶段失败，不会偷偷变成默认值或 0 次静默返回。生产化若要动态调整，应把配置作为显式依赖并在启动时校验，避免运行中随意变更造成不可预测流量。

**口述（60 秒）**

> **中**：V6 把重试次数变成依赖。旧单参数构造器委托新构造器并默认 3 次，保持兼容；新构造器先校验 `maxAttempts >= 1`，否则立即抛参数异常。`fetchQuote` 的循环上界改为实例字段 `maxAttempts`，仍然只让瞬态异常消耗次数：持续瞬态失败恰好调用 N 次并抛最后一次原异常，第 N 次成功就立即返回；业务异常原样立即抛，其他受检异常只调用一次并带 cause 包装，不受大预算影响。测试覆盖非法配置、默认值、1/3/5 次、最后一次恢复和一次成功。取舍是实例持有配置、每实例固定预算，动态变更留作生产扩展。
>
> **EN**: V6 makes the retry budget an explicit dependency. The old single-argument constructor delegates to the new one with a default of three, preserving compatibility; the new constructor rejects `maxAttempts < 1` with `IllegalArgumentException`. `fetchQuote` loops up to the instance field, and only transient failures consume attempts: a persistent transient failure makes exactly N calls and propagates the last original exception, while success on attempt N returns immediately. Business failures are rethrown unchanged, and other checked exceptions are wrapped with their cause after one call even with a large budget. Tests cover invalid values, the default, budgets 1/3/5, recovery on the final attempt and immediate success. The instance holds a fixed budget; dynamic configuration is a production follow-up.


#### D6 语言题答案

**Q23 `synchronized` 和 `ReentrantLock` 怎么选？`wait/notify` 为什么通常要配循环？**

**English:** How do you choose between `synchronized` and `ReentrantLock`, and why should `wait`/`notify` usually be used in a loop?

**口述要点**：两者都可重入，synchronized 是关键字、自动释放、简单；ReentrantLock 提供可中断/超时/tryLock、可选公平及多个 Condition，但必须 `lock()` 后 `try/finally unlock()`。`wait/notify/notifyAll` 必须先持有该对象监视器；wait 会释放锁并进入等待，被唤醒后要重新竞争锁，而且可能虚假唤醒或条件已被别人改变，所以必须在 `while (!condition) wait()` 循环检查。`notifyAll` 通常比单个 `notify` 安全，或改用 `Condition.signalAll`、阻塞队列。

**English cue:** Prefer `synchronized` for simple critical sections and `Lock` when you need timed or interruptible acquisition; guard `wait` with a `while` predicate.

**Q24 `Collections.synchronizedMap` 与 `ConcurrentHashMap` 有何区别？`computeIfAbsent` 为什么有用？**

**English:** What is the difference between `Collections.synchronizedMap` and `ConcurrentHashMap`, and why is `computeIfAbsent` useful?

**口述要点**：`Collections.synchronizedMap` 用同一把锁包每个基本方法，复合操作仍需外部同步；`ConcurrentHashMap` 面向并发设计，分段/CAS + 桶锁减少竞争，读通常不需锁，提供弱一致迭代器，不允许 null key/value。但 `if (!map.containsKey(k)) map.put(k,v)` 仍不是原子的，可能重复计算或覆盖；用 `putIfAbsent`、`computeIfAbsent`、`merge`、`replace` 等原子复合 API。映射函数要短且不能修改同一个 map，否则可能递归更新或阻塞。

**English cue:** `ConcurrentHashMap` offers fine-grained concurrency but check-then-act still needs its atomic methods such as `computeIfAbsent` and `merge`.

**P4 整数溢出与类型提升**

**English:** Integer overflow and type promotion

```java
int x = Integer.MAX_VALUE;
x++;
long y = Integer.MAX_VALUE;
y++;
System.out.println(x + " " + y);
```

<details>
<summary>答案与原因</summary>

`-2147483648 2147483648`。`int` 加一回绕到最小值，Java 整数运算默认不抛溢出；`y` 是 `long`，在 64 位范围继续加一。金额累计若可能超 `long` 应使用 `Math.addExact` 或与业务上限校验。
</details>



## D7 · 12-27 周日（两套模拟日）

**目标**：把零散知识压成 50 分钟完整输出；以两套模拟和复盘为主；S11/S12/S-V8 只读已有答案做轻量口述整理，不再扩展新课。中午和傍晚必须休息，不连续硬撑。

| 时间 | 分段题目 | 完成标准 |
|---|---|---|
| 09:00–09:50 | **M2 整场盲练：20 min Breadth + 30 min R6→V2**：先从已学独立主题随机抽 4–5 题（S4 消息、S6 分片、S7 限流、S10 容错等）口述；再用 [r6-city-autocomplete](problems/r6-city-autocomplete/README.md) 做 V2 | 20 min 独立 Breadth 每题先结论+2–3 点+tradeoff；30 min 编码先不看参考；测试覆盖旧前缀缓存、重复 add、remove、删后重加、空白输入 |
| 09:50–10:10 | 休息、走动 | 离开屏幕 |
| 10:10–11:00 | **M2 复盘**：M2 与 R6/V2 的答案就在本日下面 | 对照红转绿、是否清对缓存、返回不可变、删除不存在 false、非法输入不改状态；口述 60 秒取舍 |
| 11:00–14:00 | 午饭、午休、散步 | 至少 2 小时离屏休息 |
| 14:00–14:50 | **M3 整场盲练：20 min Breadth + 30 min R7→V3/V6**：先从已学独立主题抽 4–5 题（S1 幂等、S2 索引、S5 一致性、S9 可观测等）口述；再用 [r7-pricing-retries](problems/r7-pricing-retries/README.md) 做异常矩阵和可配置 maxAttempts | 20 min 独立 Breadth 口述；30 min 编码先盲练；注意旧单参构造器默认 3 次和非法 N 校验 |
| 14:50–15:05 | 休息 | 补水、伸展 |
| 15:05–15:55 | **M3 复盘**：V3/V6 与 M3 调用矩阵就在本日下面 | 画调用次数矩阵：持续瞬态=N 次；前 N-1 失败第 N 成功=N 次；业务/非瞬态=1 次；不额外调用；异常类型/cause 是否正确。对照自己 R7 的卡点 |
| 15:55–16:10 | 休息 | 不再写代码 |
| 16:10–16:50 | **Breadth：S11 容量估算 + S12 发布迁移 + S-V8** | S11 只背：QPS 公式、存储日增×保留×副本、带宽=QPS×响应、2–3 倍余量；S12：expand-contract、双写回填校验切读删旧、蓝绿/金丝雀、可回滚；S-V8 口述旧版本运行中改类型。可只读骨架和加分点 |
| 16:50–17:30 | 晚饭前休息/散步 | 不学习 |
| 17:30–19:30 | 晚饭、完全休息 | 不排任务 |
| 19:30–20:15 | **低强度语言 Consolidation** `E Q25–Q28` + `P7/P10` | 线程池核心参数/有界队列；CompletableFuture thenApply/thenCompose/thenCombine；死锁与 ThreadLocal remove；堆栈/GC/泄漏。P7 char 算术输出、P10 引用传值输出 AB。只口述+对答案，不写代码 |
| 20:15 后 | 休息 | 23:00 前睡 |

**如果今天精力明显下降**：保留 M2 + M2 复盘；M3 可改成仅做 V3/V6 两段编码不作完整设计，语言题只保留 1–2 个要点回顾或直接删减，不把新题移到次日；不要两套都熬到深夜。

**本日实际题目（已直接拆到本段；完整题面/答案在 README 对应标题）**：
- **语言口述 **：Q25 线程池核心参数是什么？为什么不应无脑用 `Executors` 的快捷工厂；Q26 `CompletableFuture` 的 `thenApply`、`thenCompose`、`thenCombine` 怎么区分；Q27 死锁如何产生和避免？`ThreadLocal` 有什么风险；Q28 JVM 内存和垃圾回收的最小必要认识是什么。
- **输出预测 **：P7 char 加法与字符串拼接；P10 引用按值传递（小代码先写输出，再展开答案）。

---

### D7 · 本日题目完整答案、要写代码与口述

> 先只按上面的时间和题面独立作答；完成后读这里。答案与代码都属于今天，不需要翻其他章节。

#### D7 Breadth 主题答案：S11 容量 + S12 发布迁移 + S-V8

##### 1.12  S11  Capacity estimation（容量估算）

面试里快速估算 QPS、存储、带宽。

**开场问法（English）**

> “We expect a hundred million daily users next year. Walk me through your capacity estimate.”

**3 分钟答法（中文）**

1. 澄清 DAU、峰值系数、读写比、单条大小、保留时间。
2. QPS = DAU × 人均请求 / 86400 × 峰值系数。
3. 存储 = 日增 × 保留天数 × 副本数（含索引）。
4. 带宽 = 峰值 QPS × 平均响应大小（如 70k × 2KB ≈ 140MB/s，压缩后更小）。
5. 留 2–3 倍余量，并说出瓶颈在哪。

**3 分钟口述（English）**

> First I clarify DAU, requests per user, peak factor, payload size and retention. Average QPS is DAU times requests per user divided by 86,400; applying a 3–5x peak factor to 100 million users at 20 requests gives about 23k average and roughly 70k–115k at peak. Storage is daily growth times retention times replicas, including indexes and overhead. Bandwidth is peak QPS times average response size — about 140 MB/s for 70k requests at 2 KB before compression. I leave 2–3x headroom and use the first bottleneck to decide whether I need caching, read replicas, asynchronous batching or sharding. The trade-off is over-provisioning for peaks versus cost; the estimate should change the design, not just produce a number.

**加分点与易错点**

- 用数量级，不追求精确。
- 峰值系数常用 2–5。
- 读写比决定缓存/读副本。
- 估算结果要能推出“是否需要分片”。

**追问（基于开场题深挖）**

- **1 亿 DAU 的 QPS 怎么估？（How do you estimate QPS for 100M DAU?）**

> **→** QPS = DAU × 人均请求 / 86400 × 峰值系数。先把假设写明（人均 20 次、峰值 3–5 倍），再拆读写：1e8 × 20 / 86400 ≈ 23k 平均，峰值 70k–115k；读靠缓存/副本扛，写才是分片依据。给区间而不是单点。
>
> **EN｜** QPS is DAU times requests per user over 86400, scaled by a peak factor. State the assumptions first — 20 requests per user, 3–5x peak — then split reads and writes: 100M × 20 / 86400 is about 23k average and 70–115k at peak; caching and replicas carry the reads, and writes decide sharding. Give a range, not a single number.

- **存储怎么估？（How do you estimate storage?）**

> **→** 单条大小 × 日增量 × 保留天数 × 副本数 × 膨胀系数（1.3–2）。日增量由写 QPS × 86400 估；热数据保留 90 天、冷数据归档；别忘 binlog、备份、索引。
>
> **EN｜** Row size times daily volume times retention, then replicas and an overhead factor around 1.3–2. Daily volume comes from write QPS × 86400; keep 90 days hot and archive the rest, and include binlogs, backups and indexes.

- **估算结果如何影响架构？（How does the estimate change the design?）**

> **→** 估算决定是否分片、缓存层级、写入要不要异步/批量、以及存储选型。QPS 远低于单机能力就保持简单；只有某个维度（连接数、写 QPS、存储、带宽）接近上限才拆，并针对第一个瓶颈设计。
>
> **EN｜** The estimate decides whether to shard, how many cache tiers, whether writes must be async or batched, and the datastore choice. Stay simple while QPS is far below a single node's capacity; shard only when a specific dimension is about to hit its ceiling, and design for that first bottleneck.

##### 1.13  S12  Deployment & migration（发布与迁移）

新版本怎么安全上线，表结构怎么改。

**开场问法（English）**

> “How would you add a column to a fifty-million-row table without downtime?”

**3 分钟答法（中文）**

1. 澄清停机窗口、回滚要求、兼容性。
2. 发布：蓝绿/金丝雀；feature flag；小流量。
3. DB 迁移：expand（加新列/双写）→ migrate → contract（删旧）。
4. 回滚：向前兼容；保留旧字段/开关。
5. 验证：指标、日志、对账、灰度。

**3 分钟口述（English）**

> First I make the change additive: add the column, dual-write, backfill in batches, then switch reads. I ship with blue-green or canary and watch error rate and latency before widening. Rollback means keeping the old column and the old code path until the new one is proven. The trade-off is speed versus safety.

**加分点与易错点**

- 双写要处理一致性和失败。
- Feature flag 要能快速关闭。
- 迁移脚本要可重入。

**追问（基于开场题深挖）**

- **千万级表怎么加字段/改类型？（How do you add a column or change a type on a 10M-row table?）**

> **→** 加列用 instant add（MySQL 8 `ALGORITHM=INSTANT`）或 online DDL，低峰执行并盯主从延迟；改类型走 expand-contract：加新列 → 双写 → 按主键区间分批回填 → 切读 → 删旧列。避免直接 `alter` 重写表。
>
> **EN｜** Add columns with instant add (`ALGORITHM=INSTANT`) or online DDL, at low traffic and with replication lag under watch; change types with expand-contract — new column, dual-write, key-range backfill, switch reads, drop the old one. Never let a plain alter rewrite the table.

- **蓝绿和金丝雀区别？（Blue-green vs canary — what is the difference?）**

> **→** 蓝绿是两套完整环境切流量，回滚快、成本翻倍，共享 DB 是难点；金丝雀是按 1%→5%→50% 逐步放量，观察真实指标，成本低但要求版本共存、流量可染色。两者都要求 schema/配置对两个版本兼容。
>
> **EN｜** Blue-green switches between two complete environments — instant rollback but double the cost, and the shared database is the hard part. Canary ramps 1%, 5%, 50% to watch real error rates and latency; cheaper, but versions must coexist and traffic must be routable. Both need schema and config compatible with both versions.

- **数据迁移如何回滚？（How do you roll back a data migration?）**

> **→** 迁移前双写并保留旧路径；回填期做影子读比对；切流用开关而不是改代码；回滚触发条件（错误率、差异率）提前写死；回滚 = 切回旧读写 + 新数据双向对齐，资金类用 T+1 对账兜底。
>
> **EN｜** Dual-write and keep the old path before migrating; shadow-read and compare during backfill; flip traffic with a flag, not a code change; define rollback triggers (error rate, diff rate) up front. Rolling back means switching reads and writes back with the new data kept aligned, and for money flows a T+1 reconciliation as the backstop.

###### S-V8  迁移：老版本仍在读写时改名并改类型

**题目**：要把 `amount` 列重命名并改为另一种数值类型，滚动发布期间新旧服务都还在运行。如何做到不停机、可回滚？

**English:** You need to rename the `amount` column and change it to another numeric type while both old and new service versions are running during a rolling deployment. How do you do this without downtime and with rollback support?

**答题要点**

- 不直接 rename/alter 后同时切代码：旧实例仍按旧列名/类型访问会立刻失败。用 expand-contract 分阶段兼容。
- **Expand**：新增目标列（可空或安全默认），旧列暂不动；先发应用版本同时写新旧两列、读仍以旧列为准。新列写入包含类型转换并处理精度/溢出。
- **Migrate**：后台分批回填旧数据到新列，限速观察锁/复制延迟，可断点续跑并校验行数、校验和、边界值。触发器或 CDC 处理回填期间旧实例仍写入的数据。
- **Switch reads**：回填并校验完成后部署读新列、双写继续保留一段回滚窗口；观察错误与指标再停写旧列。
- **Contract**：确认所有旧实例下线、数据备份/回滚方案就绪后再删除或重命名旧列。每一步都可回退：切读后仍可切回旧列，最终删列前保留备份。

> **中**：我会用 expand-contract：先加新列，应用双写但先读旧列；再后台分批回填、校验并处理旧实例新增数据；然后切读新列，继续双写留回滚窗口；确认旧版本全下线后再删旧列。不能直接 rename，因为老实例会立刻报错。代价是短期双写、回填资源和更长迁移周期，换来不停机与可回滚。
>
> **EN**: I would use expand-contract: add the new column, deploy dual writes while still reading the old one, backfill in throttled batches with validation and handling concurrent old-version writes, then switch reads to the new column while keeping dual writes for rollback. Only after all old instances are gone and backups are ready would I drop the old column. Renaming in place would immediately break old instances. The cost is temporary double writes, backfill load and a longer migration, buying zero-downtime and rollback safety.

---


#### D7 编码答案（M2）：R6 缓存失效 + V2；M3：R7/V3/V6（全文见本日下方）

##### 2.11  R6  城市补全缓存失效（City autocomplete cache invalidation）· 修 bug

城市自动补全加了本地缓存，但新增城市后搜索结果仍旧；缓存也没有上限和 TTL。

**开场问法（English）**

> “We added a city but autocomplete doesn't return it. Why — and how would you fix the invalidation?”
>
> **→** 写路径没失效缓存。最小修法是 `addCity` 后失效缓存，并用 `computeIfAbsent` 回源；返回不可变列表这一点起始代码已经由 `Stream.toList()` 做到。有界缓存、TTL 和并发保护留作下一迭代。
>
> **EN｜** The write path never invalidates the cache. The minimal fix invalidates on write and uses `computeIfAbsent`; the returned list is already immutable because the starter uses `Stream.toList()`. Bounds, TTL and concurrency protection are follow-ups.

**现有代码（节选）**

**R6Before.java**

```java
package com.example.cities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Prefix search over the city list, cached in memory.
 */
public class CityAutocomplete {

    private final List<String> cities = new ArrayList<>();
    private final Map<String, List<String>> cache = new HashMap<>();

    public List<String> search(String prefix) {
        if (cache.containsKey(prefix)) {
            return cache.get(prefix);
        }
        List<String> matches = cities.stream()
                .filter(city -> city.startsWith(prefix))
                .toList();
        cache.put(prefix, matches);
        return matches;
    }

    public void addCity(String city) {
        cities.add(city);
    }
}
```

**问题**

- 写路径不失效缓存，新增城市永远搜不到。
- `HashMap` 无上限、无 TTL，高基数查询下缓存条目会持续增长；加上 `HashMap` 非线程安全，并发 `search`/`addCity` 还可能出现数据竞争或重复回源。这些是生产化问题，最小修复只处理写后失效。
- 返回的 `List` 已由 `Stream.toList()` 保证不可变，调用方不能修改缓存值；这不是待修 bug，但重构时应保留该性质。

**最小修改**

**R6After.java**

```java
package com.example.cities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CityAutocomplete {

    private final List<String> cities = new ArrayList<>();
    private final Map<String, List<String>> cache = new HashMap<>();

    public List<String> search(String prefix) {
        return cache.computeIfAbsent(prefix, p -> cities.stream()
                .filter(city -> city.startsWith(p))
                .toList());
    }

    public void addCity(String city) {
        cities.add(city);
        cache.clear();          // 写后失效
    }
}
```

**补测试**

- 新增城市后 `search` 立即返回新城市。
- （下一迭代）TTL 到期后重新回源；命中率下降可观测。
- （下一迭代）并发 100 次同 prefix：只回源一次（或至少不雪崩）。

> **→** 写路径没有失效缓存，也没有 TTL，新增城市后搜索仍命中旧结果。修法是 `addCity` 时清空缓存（或按前缀失效），搜索走 `computeIfAbsent` 回源；有界缓存与 TTL 是下一步。
>
> **EN｜** The write path never invalidates the cache and there is no TTL, so a new city is hidden by a stale entry. I clear the cache on write (or invalidate by prefix) and populate it with `computeIfAbsent`; a bounded cache with TTL is the follow-up.

**口述（60 秒）**

> **中**：新增城市后搜索仍命中旧缓存；根因是写路径没有失效。修法是 addCity 时清空缓存、search 用 computeIfAbsent 回源；取舍是粗粒度失效，细粒度可按前缀。
>
> **EN**：A new city is hidden by a stale cache entry — the write path never invalidates. I clear the cache on addCity and populate it with computeIfAbsent; invalidation is coarse, per-prefix is the refinement.

###### V2 变形题：删除城市与幂等新增（自编）

**English ticket:** Extend `CityAutocomplete` while keeping the existing `search` and `addCity` signatures. Repeated `addCity(city)` calls for the same city must not create duplicates. Add `public boolean removeCity(String city)`, returning `true` when an existing city was removed and `false` when it was absent. Adds, duplicate adds, removals, and re-adding a removed city must be reflected immediately even when related prefixes are cached. `addCity` and `removeCity` must reject null or blank input with `IllegalArgumentException` without changing state. Search results remain unmodifiable, case-sensitive, and in stable insertion order. Acceptance is single-threaded; be ready to discuss what concurrency protection would be needed.

**题目（在 R6 修复之后）**：继续扩展现有 `CityAutocomplete`，保留 `search`、`addCity` 原签名：重复新增同一城市不能产生重复结果；新增 `public boolean removeCity(String city)`，存在并删除返回 `true`，不存在返回 `false`；新增、删除、删后重加后相关前缀立即正确；`addCity`/`removeCity` 收到 `null` 或空白字符串抛 `IllegalArgumentException` 且不改变状态；返回列表仍不可修改。功能正确性按单线程验收，并口述并发下还需要什么保护。

**参考实现（完整 `CityAutocomplete.java`）**

```java
package com.example.cities;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CityAutocomplete {

    // 源数据去重同时保留首次插入顺序；缓存仍可整体失效。
    private final Set<String> cities = new LinkedHashSet<>();
    private final Map<String, List<String>> cache = new HashMap<>();

    public List<String> search(String prefix) {
        return cache.computeIfAbsent(prefix, p -> cities.stream()
                .filter(city -> city.startsWith(p))
                .toList());
    }

    public void addCity(String city) {
        if (cities.add(requireCity(city))) {
            cache.clear();
        }
    }

    public boolean removeCity(String city) {
        boolean removed = cities.remove(requireCity(city));
        if (removed) {
            cache.clear();
        }
        return removed;
    }

    private static String requireCity(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("city is required");
        }
        return city;
    }
}
```

**完整验收测试**（`src/test/java/com/example/cities/V2AcceptanceTest.java`，原 `CityAutocompleteTest` 保留）：

```java
package com.example.cities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V2AcceptanceTest {

    private CityAutocomplete autocomplete;

    @BeforeEach
    void setUp() {
        autocomplete = new CityAutocomplete();
    }

    @Test
    void duplicateAddDoesNotDuplicateSearchResults() {
        autocomplete.addCity("Berlin");
        autocomplete.addCity("Berlin");

        assertThat(autocomplete.search("Ber")).containsExactly("Berlin");
    }

    @Test
    void removeCityInvalidatesWarmPrefixesAndOtherPrefixesStillWork() {
        autocomplete.addCity("Paris");
        autocomplete.addCity("Palermo");
        autocomplete.addCity("Berlin");
        assertThat(autocomplete.search("Pa")).containsExactly("Paris", "Palermo");
        assertThat(autocomplete.search("B")).containsExactly("Berlin");

        assertThat(autocomplete.removeCity("Paris")).isTrue();

        assertThat(autocomplete.search("Pa")).containsExactly("Palermo");
        assertThat(autocomplete.search("B")).containsExactly("Berlin");
        assertThat(autocomplete.removeCity("Paris")).isFalse();
    }

    @Test
    void removingAbsentCityReturnsFalseWithoutChangingState() {
        autocomplete.addCity("Bern");
        assertThat(autocomplete.search("Be")).containsExactly("Bern");

        assertThat(autocomplete.removeCity("Berlin")).isFalse();

        assertThat(autocomplete.search("Be")).containsExactly("Bern");
        assertThat(autocomplete.removeCity("Bern")).isTrue();
        assertThat(autocomplete.search("Be")).isEmpty();
    }

    @Test
    void removedCityCanBeAddedAgainImmediately() {
        autocomplete.addCity("Rome");
        assertThat(autocomplete.search("Ro")).containsExactly("Rome");
        assertThat(autocomplete.removeCity("Rome")).isTrue();
        assertThat(autocomplete.search("Ro")).isEmpty();

        autocomplete.addCity("Rome");

        assertThat(autocomplete.search("Ro")).containsExactly("Rome");
    }

    @Test
    void invalidWriteInputsAreRejectedWithoutMutation() {
        autocomplete.addCity("Paris");

        assertThatThrownBy(() -> autocomplete.addCity(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> autocomplete.addCity("  ")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> autocomplete.removeCity(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> autocomplete.removeCity("\t")).isInstanceOf(IllegalArgumentException.class);

        assertThat(autocomplete.search("P")).containsExactly("Paris");
    }
}
```

**为什么这样做 / 取舍**：`LinkedHashSet` 同时解决去重和稳定遍历顺序，`add`/`remove` 改变源数据时才清缓存，未改变的重复新增或删除不存在城市不制造无谓失效。整体清空最简单正确，写少读多时合适；写频繁时可按受影响前缀精细失效，但更易漏清。`Set` 与 `cache` 仍是单线程结构，生产多线程需要同步、`ConcurrentHashMap` 或封装锁，并考虑回源并发与缓存上限/TTL。

**口述（60 秒）**

> **中**：V2 在原缓存失效上扩写路径。我用 `LinkedHashSet` 保存城市，重复 `addCity` 不产生重复结果，新增成功才清缓存；`removeCity` 先校验非空，删除成功清缓存并返回 true，不存在返回 false，也不会破坏其他前缀。删后重加能立即搜到，非法写输入抛 `IllegalArgumentException` 不改状态。取舍是整体失效简单但写多时可细化；当前是单线程实现，多线程还需锁或并发结构。
>
> **EN**: V2 extends the cache-invalidation fix on the write path. I keep cities in a `LinkedHashSet`, so duplicate adds do not duplicate results and the cache is cleared only when the source changes. `removeCity` validates non-null/non-blank input, removes the city, clears the cache and returns true only when it existed; absent cities return false without affecting other prefixes. Re-adding after removal is visible immediately, and invalid writes throw `IllegalArgumentException` without mutation. Clearing everything is simple and correct; per-prefix invalidation may suit write-heavy workloads better but is harder to keep complete. This is single-threaded; concurrency needs a lock or concurrent structure.


#### D7 编码答案（M3）：R7 重试 + V3/V6（全文）

##### 2.12  R7  下游重试 / 熔断（Downstream retry / circuit breaker）· 修 bug

报价服务依赖下游定价接口。现有代码在失败后不区分异常类型，最多连续尝试 3 次（含首次），且没有退避，反而会把下游打得更重。

**开场问法（English）**

> “When the pricing service gets slow, our retries make it worse. How do you bound the retries, and where does the circuit breaker go?”
>
> **→** 超时设短、重试有上限 + 退避 + jitter，只重试可重试错误；熔断放在调用方，半开探测恢复。
>
> **EN｜** Set a short timeout, cap retries with backoff and jitter, and retry only retryable failures. Put the circuit breaker on the caller side with a half-open probe to recover.

**现有代码（节选）**

**R7Before.java**

```java
package com.example.pricing;

/**
 * Fetches quotes from the pricing dependency, retrying up to 3 times.
 */
public class QuoteService {

    private static final int MAX_ATTEMPTS = 3;

    private final PricingClient client;

    public QuoteService(PricingClient client) {
        this.client = client;
    }

    public Quote fetchQuote(String id) {
        RuntimeException last = null;

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                return client.get(id);
            } catch (BusinessException e) {
                last = e;
            } catch (TransientException e) {
                last = e;
            } catch (Exception e) {
                last = new IllegalStateException(e);
            }
        }
        throw last;
    }
}
```

**问题**

- 没有超时；下游 hang 住会拖死线程池。
- 立即重试放大流量，可能引发重试风暴。
- 没有幂等保证；写操作重试可能重复。
- 没有熔断/降级，下游持续故障时仍然打满。

**最小修改**

**R7After.java**

```java
package com.example.pricing;

public class QuoteService {

    private static final int MAX_ATTEMPTS = 3;

    private final PricingClient client;

    public QuoteService(PricingClient client) {
        this.client = client;
    }

    public Quote fetchQuote(String id) {
        RuntimeException last = null;
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                return client.get(id);
            } catch (BusinessException e) {
                throw e;                    // 业务错误不重试
            } catch (TransientException e) {
                last = e;
            } catch (Exception e) {
                throw new IllegalStateException("Non-retryable failure", e);
            }
        }
        throw last;
    }
}
```

注：如果改用 Spring Retry / Resilience4j，两个注解的切面顺序才决定语义——重试在外、熔断在内；当前实现是手写重试循环，没有注解依赖。

**补测试**

- 下游持续抛 `TransientException`：总共尝试 3 次，最终抛出的仍是 `TransientException`。
- 先瞬态失败再恢复：在尝试次数预算内返回成功报价。
- `BusinessException`：直接抛出，调用次数为 1。
- 非瞬态的其他异常（例如 `PricingClient.get` 抛 `IOException`）：也立即包装成 `IllegalStateException` 抛出，调用次数为 1，不能进入下一轮。
- 超时、退避/jitter、熔断、降级是生产化的下一步，不在当前最小修复内；若要加入，应另写对应测试。

> **→** 根因是 `BusinessException` 被捕获后只记录不抛出，而且兜底的 `catch (Exception)` 也会进入下一轮，导致业务错误和其他非瞬态异常都被尝试三次。修法是只让 `TransientException` 继续循环；`BusinessException` 原样立即抛出，其他异常立即包装成 `IllegalStateException` 抛出。最多 3 次尝试保持不变；超时、退避和熔断是下一步。
>
> **EN｜** The loop catches `BusinessException` without rethrowing, and its generic `catch (Exception)` also continues the loop, so business errors and other non-transient failures are tried three times. I retry only `TransientException`, rethrow `BusinessException` immediately, and wrap any other exception in `IllegalStateException` and throw it at once. The bound of three total attempts stays; timeouts, backoff and a circuit breaker come next.

**口述（60 秒）**

> **中**：测试里业务错误被调用了三次；根因是 BusinessException 被吞掉后继续循环，泛化的 catch(Exception) 也会重试。修法是只让 TransientException 重试，业务异常原样立即抛，其他异常立即包装抛出；最多三次尝试。取舍是只修正异常分类，超时、退避和熔断下一步再做。
>
> **EN**：The test shows a business error invoked three times because it is swallowed and the loop continues; the generic catch retries other failures too. I retry only TransientException, rethrow BusinessException immediately, and wrap-and-throw anything else, keeping a cap of three attempts. Timeouts, backoff and a breaker are follow-up work.

###### V3 变形题：异常分类矩阵（自编验证变形）

**English ticket:** Do not add a production API. Add tests that prove the retry contract: at most three total attempts including the first; only `TransientException` is retryable; persistent transient failures propagate the original exception type; recovery after transient failures can succeed; `BusinessException` is rethrown immediately as the same instance; and any other checked exception causes exactly one call and is immediately wrapped in `IllegalStateException` with the original cause. Use the corrected R7 implementation.

**题目（在 R7 修复之后）**：不新增生产 API，用一组测试证明重试逻辑严格满足：最多尝试 3 次（含首次）；只有 `TransientException` 可以重试；持续瞬态失败最终保留原异常类型；瞬态失败后恢复可成功；`BusinessException` 原样立即抛出；其他受检异常只调用一次并立即包装为带原始 cause 的 `IllegalStateException`。

**参考实现**：如果做的是独立 `problems/v3-retry-matrix` 项目，先把它起始的 `QuoteService` 改成与下面一致的 **R7After**（该项目的起始类仍保留会重试异常的旧实现，验收测试会抓住）；如果是在 R7 项目上做 V3 变形，直接使用刚纠正的 **R7After**（`MAX_ATTEMPTS = 3`；`BusinessException` 直接 `throw e`；非瞬态的 `Exception` 用 `throw new IllegalStateException("Non-retryable failure", e)` 立即抛出；循环只因 `TransientException` 继续）。如果把 `catch (Exception)` 写回 `last = new IllegalStateException(e)`，下面的非瞬态测试会失败并显示调用次数为 3。

**完整验收测试**（`src/test/java/com/example/pricing/V3AcceptanceTest.java`，原 `QuoteServiceTest` 保留）：

```java
package com.example.pricing;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V3AcceptanceTest {

    @Test
    void persistentTransientFailureMakesThreeAttemptsAndPreservesType() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new TransientException("timeout");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(TransientException.class)
                .hasMessage("timeout");
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void transientFailuresOnFirstTwoAttemptsThenSuccessReturnsQuote() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            if (calls.incrementAndGet() <= 2) {
                throw new TransientException("temporary timeout");
            }
            return new Quote(id, new BigDecimal("42.00"));
        });

        Quote quote = service.fetchQuote("q1");

        assertThat(quote.price()).isEqualByComparingTo("42.00");
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void businessFailureIsRethrownImmediatelyWithOneCall() {
        AtomicInteger calls = new AtomicInteger();
        BusinessException original = new BusinessException("unknown product");
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw original;
        });

        assertThatThrownBy(() -> service.fetchQuote("q1")).isSameAs(original);
        assertThat(calls.get()).isEqualTo(1);
    }

    @Test
    void nonTransientCheckedExceptionIsWrappedAndNotRetried() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new IOException("bad payload");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Non-retryable failure")
                .hasCauseInstanceOf(IOException.class)
                .hasRootCauseMessage("bad payload");
        assertThat(calls.get()).isEqualTo(1);
    }
}
```

**口述（60 秒）**

> **中**：V3 用异常矩阵验证重试边界。持续瞬态失败最多调用 3 次，最终仍抛原 `TransientException`；前两次瞬态失败第三次成功就返回报价。业务异常必须原样立即抛出；`IOException` 等其他受检异常也只调用一次，立即包装成带 cause 的 `IllegalStateException`。关键是总共三次尝试而不是三次重试，而且不能再用过宽的 catch 把未知异常带进下一轮；补充这些测试不是给生产逻辑增加熔断。
>
> **EN**: V3 verifies the retry boundary with an exception matrix. A persistent transient failure is attempted exactly three times and still propagates as `TransientException`; transient failures on attempts one and two followed by success return the quote. A business failure is rethrown as the same instance immediately, and another checked exception such as `IOException` is wrapped in `IllegalStateException` with its cause after one call. The cap is three total attempts, and the broad catch must not send unknown failures into another iteration. These tests do not claim that a circuit breaker is implemented.

###### V6 变形题：可配置重试次数（自编，M3 第二阶段）

**English ticket:** Replace the hard-coded attempt budget with a configurable one while keeping existing callers compatible. Add `public QuoteService(PricingClient client, int maxAttempts)`; if `maxAttempts < 1`, throw `IllegalArgumentException` immediately with a message that mentions `maxAttempts`. Keep `public QuoteService(PricingClient client)` defaulting to three total attempts. Only `TransientException` consumes an attempt: a persistent transient failure makes exactly `maxAttempts` calls and propagates the original type; if the first `maxAttempts - 1` calls fail transiently and call `maxAttempts` succeeds, return the quote. `BusinessException` and other non-transient exceptions are attempted only once regardless of `maxAttempts`; non-transient checked exceptions are wrapped immediately with their cause. Existing fixed-three tests must stay green.

**题目（在 R7 正确分类重试、V3 异常矩阵通过之后）**：把总尝试次数从写死的 3 改成可配置，同时保持旧调用兼容。新增 `public QuoteService(PricingClient client, int maxAttempts)`：`maxAttempts < 1` 时构造器立即抛 `IllegalArgumentException`。保留 `public QuoteService(PricingClient client)`，默认仍为 3 次。仍然只重试 `TransientException`，其他异常一次都不能多试。

**完整参考实现（替换 `QuoteService.java`；旧单参数构造器保留）**

```java
package com.example.pricing;

public class QuoteService {

    private static final int DEFAULT_MAX_ATTEMPTS = 3;

    private final PricingClient client;
    private final int maxAttempts;

    public QuoteService(PricingClient client) {
        this(client, DEFAULT_MAX_ATTEMPTS);
    }

    public QuoteService(PricingClient client, int maxAttempts) {
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("maxAttempts must be at least 1");
        }
        this.client = client;
        this.maxAttempts = maxAttempts;
    }

    public Quote fetchQuote(String id) {
        RuntimeException last = null;
        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            try {
                return client.get(id);
            } catch (BusinessException e) {
                throw e;                    // 业务错误不重试
            } catch (TransientException e) {
                last = e;                   // 只有瞬态错误消耗剩余尝试次数
            } catch (Exception e) {
                throw new IllegalStateException("Non-retryable failure", e);
            }
        }
        throw last;
    }
}
```

**调用次数矩阵（N = `maxAttempts`，必须 ≥ 1）**

| 下游行为 | N=1 | N=3 | N=5 | 最终结果 |
|---|---:|---:|---:|---|
| 每次都抛 `TransientException` | 1 次 | 3 次 | 5 次 | 抛出最后一次的 `TransientException` |
| 前 N−1 次瞬态失败，第 N 次成功 | 1 次 | 3 次 | 5 次 | 返回报价，成功后不再调用 |
| 第一次就成功 | 1 次 | 1 次 | 1 次 | 返回报价 |
| 抛 `BusinessException` | 1 次 | 1 次 | 1 次 | 原异常实例立即抛出 |
| 抛 `IOException` 等非瞬态异常 | 1 次 | 1 次 | 1 次 | 立即包装为带 cause 的 `IllegalStateException` |

**完整验收测试**（`src/test/java/com/example/pricing/V6AcceptanceTest.java`，原 `QuoteServiceTest` 保留）：

```java
package com.example.pricing;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V6AcceptanceTest {

    @Test
    void rejectsNonPositiveMaxAttempts() {
        assertThatThrownBy(() -> new QuoteService(id -> null, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("maxAttempts");
        assertThatThrownBy(() -> new QuoteService(id -> null, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void oldSingleArgumentConstructorDefaultsToThreeAttempts() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new TransientException("timeout");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(TransientException.class)
                .hasMessage("timeout");
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void persistentTransientFailureUsesExactlyConfiguredBudget() {
        for (int maxAttempts : new int[]{1, 3, 5}) {
            AtomicInteger calls = new AtomicInteger();
            QuoteService service = new QuoteService(id -> {
                calls.incrementAndGet();
                throw new TransientException("timeout-" + id);
            }, maxAttempts);

            assertThatThrownBy(() -> service.fetchQuote("q1"))
                    .isInstanceOf(TransientException.class)
                    .hasMessage("timeout-q1");
            assertThat(calls.get()).as("maxAttempts=%s", maxAttempts).isEqualTo(maxAttempts);
        }
    }

    @Test
    void recoversOnFinalAllowedAttemptWithoutExtraCall() {
        int maxAttempts = 5;
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            if (calls.incrementAndGet() < maxAttempts) {
                throw new TransientException("still unavailable");
            }
            return new Quote(id, new BigDecimal("42.00"));
        }, maxAttempts);

        Quote quote = service.fetchQuote("q1");

        assertThat(quote.price()).isEqualByComparingTo("42.00");
        assertThat(calls.get()).isEqualTo(5);
    }

    @Test
    void nonRetryableFailuresIgnoreLargeBudget() {
        AtomicInteger businessCalls = new AtomicInteger();
        BusinessException business = new BusinessException("unknown product");
        QuoteService businessService = new QuoteService(id -> {
            businessCalls.incrementAndGet();
            throw business;
        }, 10);
        assertThatThrownBy(() -> businessService.fetchQuote("q1")).isSameAs(business);
        assertThat(businessCalls.get()).isEqualTo(1);

        AtomicInteger checkedCalls = new AtomicInteger();
        QuoteService checkedService = new QuoteService(id -> {
            checkedCalls.incrementAndGet();
            throw new IOException("bad payload");
        }, 10);
        assertThatThrownBy(() -> checkedService.fetchQuote("q1"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Non-retryable failure")
                .hasCauseInstanceOf(IOException.class)
                .hasRootCauseMessage("bad payload");
        assertThat(checkedCalls.get()).isEqualTo(1);
    }

    @Test
    void immediateSuccessMakesExactlyOneCall() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            return new Quote(id, new BigDecimal("7.50"));
        }, 5);

        assertThat(service.fetchQuote("q1").price()).isEqualByComparingTo("7.50");
        assertThat(calls.get()).isEqualTo(1);
    }
}
```

**边界与兼容性**：旧构造器只是委托给新构造器，不改变调用方源码或二进制签名；`maxAttempts=1` 表示不允许重试但仍会执行首次调用，所以循环后 `last` 必非空。非法上限在构造阶段失败，不会偷偷变成默认值或 0 次静默返回。生产化若要动态调整，应把配置作为显式依赖并在启动时校验，避免运行中随意变更造成不可预测流量。

**口述（60 秒）**

> **中**：V6 把重试次数变成依赖。旧单参数构造器委托新构造器并默认 3 次，保持兼容；新构造器先校验 `maxAttempts >= 1`，否则立即抛参数异常。`fetchQuote` 的循环上界改为实例字段 `maxAttempts`，仍然只让瞬态异常消耗次数：持续瞬态失败恰好调用 N 次并抛最后一次原异常，第 N 次成功就立即返回；业务异常原样立即抛，其他受检异常只调用一次并带 cause 包装，不受大预算影响。测试覆盖非法配置、默认值、1/3/5 次、最后一次恢复和一次成功。取舍是实例持有配置、每实例固定预算，动态变更留作生产扩展。
>
> **EN**: V6 makes the retry budget an explicit dependency. The old single-argument constructor delegates to the new one with a default of three, preserving compatibility; the new constructor rejects `maxAttempts < 1` with `IllegalArgumentException`. `fetchQuote` loops up to the instance field, and only transient failures consume attempts: a persistent transient failure makes exactly N calls and propagates the last original exception, while success on attempt N returns immediately. Business failures are rethrown unchanged, and other checked exceptions are wrapped with their cause after one call even with a large budget. Tests cover invalid values, the default, budgets 1/3/5, recovery on the final attempt and immediate success. The instance holds a fixed budget; dynamic configuration is a production follow-up.


#### D7 语言题答案

**Q25 线程池核心参数是什么？为什么不应无脑用 `Executors` 的快捷工厂？**

**English:** What are the core thread-pool parameters, and why should you avoid the `Executors` convenience factories?

**口述要点**：`ThreadPoolExecutor` 核心是核心线程数、最大线程数、非核心空闲存活、工作队列、线程工厂、拒绝策略。任务先交给核心线程，再进队列，队列满才扩到最大线程，超出再拒绝。`newFixedThreadPool`/`newSingleThreadExecutor` 用无界 `LinkedBlockingQueue`，高吞吐跟不上时任务无限堆积可能 OOM；`newCachedThreadPool` 最大线程近似无限也可能耗尽线程。生产应按 CPU/IO 比例、延迟与队列容量有界配置，具名线程工厂便于诊断，定义拒绝/降级策略；关闭用 `shutdown` 后 `awaitTermination`，必要时 `shutdownNow` 并处理中断。

**English cue:** Size pools around CPU versus blocking work and use bounded queues; the `Executors` convenience pools can hide unbounded queue or thread growth.

**Q26 `CompletableFuture` 的 `thenApply`、`thenCompose`、`thenCombine` 怎么区分？**

**English:** How do `CompletableFuture`'s `thenApply`, `thenCompose`, and `thenCombine` differ?

**口述要点**：`supplyAsync` 产生带结果异步任务，`runAsync` 无结果；`thenApply` 像 map，同步转换上一个结果；`thenCompose` 像 flatMap，把返回另一个 Stage 的函数串起来避免嵌套 `CompletableFuture<CompletableFuture<T>>`；`thenCombine` 合并两个独立异步结果；`exceptionally`/`handle`/`whenComplete` 做恢复或记录。`join()` 抛非受检 `CompletionException`，`get()` 抛受检 `ExecutionException`/`InterruptedException`。未指定执行器通常用 `ForkJoinPool.commonPool()`，阻塞/IO 任务应传有界自定义 Executor；不要阻塞事件循环线程。

**English cue:** Use `thenApply` to transform, `thenCompose` to chain another async stage, and `thenCombine` to merge two independent futures.

**Q27 死锁如何产生和避免？`ThreadLocal` 有什么风险？**

**English:** How do deadlocks occur, and how do you avoid them? What are the risks of `ThreadLocal`?

**口述要点**：死锁常因多个线程以不同顺序持有一把锁再等另一把。避免：统一全局锁顺序、缩小临界区、尽量不在持锁时调用外部/回调、用 `tryLock(timeout)`、减少一把大锁下的嵌套；排查用线程栈如 `jstack`。`ThreadLocal` 为每个线程保存独立副本，适合绑定请求上下文；在线程池中线程被复用，若不在 `finally remove()`，值会残留造成串数据/内存泄漏，且用 `InheritableThreadLocal` 在线程池传播也不可靠，应显式传递上下文。

**English cue:** Deadlocks come from circular waiting; use a consistent lock order and bounded critical sections. Always `remove` thread-locals in pooled threads.

**Q28 JVM 内存和垃圾回收的最小必要认识是什么？**

**English:** What is the minimum you need to know about JVM memory and garbage collection?

**口述要点**：每个线程有私有栈保存帧、局部变量和调用信息；堆是所有线程共享的对象主要区域；方法区/元空间保存类元数据；还有程序计数器、直接内存等。局部变量在栈上但对象本体通常在堆（逃逸分析优化是 JIT 实现细节）。GC 以可达性分析为主，从 GC Roots（栈引用、静态字段、JNI 等）出发，不可达对象可回收；有引用循环不一定泄漏。常见分代回收：年轻代复制/回收短命对象，老年代收集成本更高；现代收集器如 G1/ZGC 有各自区域/并发策略。内存泄漏指不再需要但仍被引用，排查看堆转储、直方图和引用链。`System.gc()` 只是建议，`finalize` 不可靠，确定性资源释放用 try-with-resources。

**English cue:** Each thread has its own stack, objects usually live on the shared heap, and GC reclaims objects that are no longer reachable from GC roots.

---

###### F. 输出预测：先写答案再展开

以下均假设有相应导入、Java 17 语义。先写下输出与一句原因。

**P7 char 加法与字符串拼接**

**English:** `char` addition and string concatenation

```java
System.out.println('a' + 1);
System.out.println("" + 'a' + 1);
System.out.println('a' + 'b');
```

<details>
<summary>答案与原因</summary>

依次为 `98`、`a1`、`195`。两个 `char`/`char` 与 `int` 的 `+` 做数值加法并提升为 `int`；一旦表达式左侧是字符串，`+` 就是字符串拼接，后面的加法按左结合逐次拼字符串。
</details>

**P10 引用按值传递**

**English:** Pass-by-value for object references

```java
static void change(StringBuilder sb) {
    sb.append("B");
    sb = new StringBuilder("C");
}
// main:
StringBuilder s = new StringBuilder("A");
change(s);
System.out.println(s);
```

<details>
<summary>答案与原因</summary>

`AB`。传参复制的是引用值，形参 `sb` 与实参 `s` 最初指向同一个可变 `StringBuilder`，所以 `append("B")` 调用者可见；随后 `sb = new ...` 只让局部副本改指向新对象，不影响 `s`。若把 `StringBuilder` 换成不可变 String，`+=` 同样只是局部改指向。
</details>



## D8 · 12-28 周一 · 考前最后一天（12-29 14:00 考试）· 高频二次提取

**目标**：明天 12-29 周二 14:00 考试。今天正常工作/生活，只在晚上做轻量口述与错题回看；不学新知识、不做整套模拟，22:10 硬停。

| 时间 | 分段题目 | 完成标准 |
|---|---|---|
| 21:00–21:20 | **高频 Breadth 六连抽**：`EST-2 → REV-2 → OPS-1 → REV-1 → REV-3 → EST-1` | 每题约 3 分钟凭记忆口述：结论+2–3 点+tradeoff；不翻答案，卡住先跳过 |
| 21:20–21:30 | 休息 | 离开屏幕 |
| 21:30–21:55 | **错题卡与编码错点复盘（只看自己的笔记）** | 不新开题、不翻其他日期找新答案：读自己前几天写下的错题卡（含已摘录的关键 5–10 行代码）；口述一个最弱点：根因/边界/修复 |
| 21:55–22:10 | **考前清单与 60 秒英文自我介绍** | 用自己的真实经历说：我是谁→做过什么→结果/职责→为什么匹配（框架见本日答案末）；确认证件、网络、电源、摄像头、安静环境；22:10 停止学习 |
| 22:10 后 | 放松、早睡 | 不刷题、不查新资料 |

**明天 14:00 考试**：今晚按表 22:10 停止学习，准备好证件/电脑/充电器/安静环境，按平时时间睡。

---

**本日实际题目（已直接拆到本段；完整题面/答案在 README 对应标题）**：
- 高频六连抽：EST-2 午夜终端、REV-2 去重软链接、OPS-1 CPU 重服务带 bug、REV-1 每视频建线程、REV-3 按文件数一致哈希、EST-1 日志一年存储；均为已经练过的题，只凭记忆口述，完整答案就在本日 D8 下方。

---

### D8 · 本日题目完整答案与口述

> 今天只做已经练过的高频六题二次提取。为方便最后一天不看其他日期，下面直接附六题完整中英文答案与口述；先合上凭记忆说，再对照。

#### D8 Breadth 场景题答案：EST-2

###### EST-2 五十万台终端的午夜上报

**场景**：50 万台门店终端每天都要在 00:00:00 整点上报约 1 KB 的日终汇总。若都在午夜第一分钟到达，平均写入约多少？若随机打散到两小时呢？只算容量够不够判断设计？

**Scenario (English)**: Five hundred thousand store terminals report an approximately 1 KB end-of-day summary at exactly 00:00:00 every day. If all reports arrive during the first minute after midnight, what is the average write rate? What if they are spread randomly over two hours? Is a capacity calculation alone enough to judge the design?

**60 秒骨架**

- **数字**：全部挤在一分钟：500,000÷60≈**8,300 次/秒**；打散到 7,200 秒：≈**69 次/秒**。一天总量 500,000×1 KB≈500 MB，**存储很小，问题在瞬时并发、连接数和下游批任务**。
- **风险**：固定整点是惊群/重试同步；集中写库可能打满连接池、锁或 IO；失败后客户端同时重试会二次放大。
- **改法**：在可接受的 2 小时窗口随机抖动；边缘网关/消息队列缓冲削峰并限速；写入幂等（deviceId + 业务日期）防重；消费端批量入库、背压；报表读取落库或流式数据。
- **取舍**：数据新鲜度由实时变为最多延迟一个窗口；换取平滑负载和可预测成本。窗口长度要与门店对账时点确认。

**易错/追问**：看到数据量小就认为没问题；只说“上 Kafka”却不做上报打散，入口仍可能被打爆；忽略上游失败重试。

**English cue:** The payload is tiny, but the synchronized spike is the problem; jitter the reporting window and buffer writes, trading freshness for smooth load.

**完整英文示范（约 70 秒）**

> Five hundred thousand devices reporting one kilobyte each is only about five hundred megabytes a day, so storage is not the main issue. If every device sends at exactly midnight within one minute, that is more than eight thousand writes per second, and retries can make the spike worse. If we spread reports randomly over a two-hour window, the average is only about seventy per second. I would randomize the reporting time inside a business-approved window, accept reports through a rate-limited gateway or queue, and make ingestion idempotent on device ID plus business date. Consumers would batch writes into the database with backpressure. The trade-off is that reporting visibility becomes delayed by up to the jitter window instead of being instantaneous at midnight, so I would choose the window with the finance and operations teams and monitor queue lag and database saturation.

**复习映射**：S11、S4、S7、S-V6；也可作为 REV/EST 混合题。


#### D8 Breadth 场景题答案：REV-2

###### REV-2 按大小再逐字节比较，然后建符号链接去重

**场景**：上传存储服务先按文件大小找候选，发现大小相同就**逐字节比较内容**；相同则只保留原文件，并让新文件变成指向已有文件的符号链接以节省空间。请审查性能、正确性和运维风险。

**Scenario (English)**: An upload storage service first finds candidates by file size; when the sizes match, it **compares the contents byte by byte**. If they are identical, it keeps only the original file and turns the new file into a symlink to the existing file to save space. Review its performance, correctness, and operational risks.

**60 秒骨架**

- **性能**：每次上传同步读两个大文件逐字节比较，延迟和 IO 随文件大小线性增长；同大小文件多时要尝试多个候选；高并发上传更糟。
- **正确性/生命周期**：比较完到建链接之间原文件可能被改/删（TOCTOU）；原文件删除会产生悬空链接；若可修改原文件，内容去重后改一处会影响其他“副本”；并发上传两相同文件可能都判新。
- **改法**：上传流式计算强哈希（如 SHA-256），大小只是粗筛，哈希索引定位候选；加密哈希碰撞概率极低但严格正确性可再校验字节；内容写不可变 blob，元数据原子登记引用计数，逻辑删除减引用、归零后 GC；不让用户可见路径依赖别人的文件。
- **取舍**：哈希消耗 CPU、引用计数和 GC 增加复杂度；省存储并降低重复上传成本。加密/多租户、备份恢复、安全链接解析也要考虑。

**易错/追问**：只说“用 MD5”不说碰撞与校验策略；只按大小或哈希直接判重不处理生命周期；忽略符号链接遍历/权限和对象存储通常不支持真正硬/软链接。

**完整英文示范（约 75 秒）**

> The design makes upload latency depend on reading and comparing whole files. If many files share a size, one upload may be compared with several candidates, and files can change or disappear between the comparison and symlink creation. A symlink can also dangle when the original is deleted, and backups and access controls become harder. I would move deduplication off the synchronous upload path: stream the upload while computing a strong content hash such as SHA-256, use size as a cheap prefilter, and look up that hash in a metadata index. Because a collision is extremely unlikely but not impossible, I can verify bytes on a suspected match or use a content-addressed store that verifies on write. Stored content should be immutable and reference-counted, with the deduplication metadata inserted atomically; deleting a logical file decrements the reference, and garbage collection removes a blob only at zero. The trade-off is hashing CPU plus metadata and GC complexity for lower storage and upload latency, and for strict correctness I would keep exact-byte verification before trusting a match.

**复习映射**：R11 文件去重、S-X7 文件上传、S-V3 缓存/一致性思想可迁移到引用计数。


#### D8 Breadth 场景题答案：OPS-1

###### OPS-1 CPU 很重的新服务还有难查的 bug

**场景**：新建的实时定价/风控引擎 CPU 占用很高，偶发在特殊输入下算错结果；根因可能要几天才能定位，但业务不能停。你如何临时保障服务，同时修复？

**Scenario (English)**: A new real-time pricing/risk engine has high CPU usage and occasionally computes wrong results on unusual inputs. Finding the root cause may take days, but the business cannot stop. How would you temporarily protect the service while you fix it?

**60 秒骨架**

- **先保护正确性**：会算错价/风险的路径优先用 feature flag/kill switch 切回旧稳定版本或确定性简单兜底，暂停新路径全量放量；不要只加并发让错误结果更多更快。
- **有限继续服务**：若只有部分输入出错，可精准拦截/转人工或只让已知安全流量进入新引擎；限制并发与队列、隔离 worker 池，超出部分走旧版/降级，保留业务连续性。绝不能静默返回未验证新结果。
- **并行定位**：保存失败输入、版本、模型/规则参数用于重放；CPU profile、线程 dump、日志/指标定位热点或竞争；补最小回归与性质测试。
- **恢复与取舍**：修复在 flag 后灰度、canary，比较新旧结果/错误率再放量。暂时旧版能力较弱或吞吐较低，是用质量/功能换正确性与可用性。

**易错/追问**：把 workaround 说成“重启机器/加线程”；在未确认安全前继续扩大流量；修好后不保留开关与回放；忽略错误结果已经写出的数据需对账/修正。

**完整英文示范（约 75 秒）**

> First I would separate stopping the harm from finding the root cause. If the new engine is producing incorrect results, correctness wins: I would use a feature flag or traffic switch to route affected workloads back to the previous stable version or a simpler deterministic fallback, and pause rollout of the new path. I would not just add more threads, because if the code is CPU-bound that makes contention worse and spreads bad outputs. To keep as much service as possible, I would cap concurrency around the safe CPU budget, use a bounded queue with backpressure, and isolate these workers from critical request threads. If the bug only affects certain inputs, I could temporarily reject or route those cases while keeping known-good traffic. In parallel I would capture failing inputs, logs, thread dumps and CPU profiles, reproduce the bug, add a regression test, then release behind the flag with canary metrics. The trade-off is temporarily lower quality or throughput and possible business delay, but we keep serving safely without corrupting results.

**复习映射**：S10 容错、S12 发布、S6、R7 分类。



#### D8 Breadth 场景题答案：REV-1

###### REV-1 每个视频新建一个线程

**场景**：媒体处理服务每收到一个上传任务就 `new Thread` 做 CPU 密集转码，没有上限；任务超时后客户端会立刻重试。流量上涨时会发生什么？如何改造？

**Scenario (English)**: The media-processing service starts a `new Thread` for every upload task to perform CPU-intensive transcoding, with no upper bound. After a task times out, the client retries immediately. What happens as traffic grows, and how would you redesign the service?

**60 秒骨架**

- **缺陷**：线程数随流量无界增长，内存栈、上下文切换和 CPU 竞争会把机器拖垮；没有背压/队列上限；每个重试都可能启动重复转码，浪费 CPU 且结果覆盖/乱序；单任务无限占用资源。
- **改法**：上传接口只持久化任务并返回 jobId，立即异步受理；CPU 任务用按核数配置的**有界线程池/工作进程 + 有界队列**，队列满返回可重试的繁忙或背压；按媒体 ID + 版本做幂等，状态机避免重复处理；超时取消/隔离坏任务，重试有限退避。
- **取舍**：异步化让用户等待结果、增加状态存储；限流/拒绝让部分上传延后，但保护整体稳定。CPU 受限时盲目加线程无用，可横向加 worker 但必须配合队列。

**易错/追问**：用 `newCachedThreadPool` 或无限队列，只是把 OOM/延迟问题藏起来；在请求线程同步 `future.get()` 仍会占满 Web 线程；只加机器不管重试重复任务。

**English cue:** Unbounded thread creation and retries turn a CPU-bound workload into resource exhaustion and duplicate work; accept jobs asynchronously, use a bounded pool and queue with backpressure, and make jobs idempotent.

**完整英文示范（约 70 秒）**

> The service creates one new thread per video with no upper bound. Under load, the number of threads, memory used by stacks, context switching and CPU contention all grow until throughput collapses. Timeouts followed by immediate client retries make it worse because the same video can be transcoded several times. I would make the API accept the upload as a job, persist it, and return a job ID. CPU-bound transcoding would run on a bounded worker pool or process pool sized to the available cores, with a bounded queue. When the queue is full, the service applies backpressure or rejects with a retryable busy response, and clients back off. Each video version gets an idempotency key and state machine so duplicate deliveries do not start duplicate work. The trade-off is asynchronous completion and extra job state, but it protects availability. I would measure queue age, active workers, CPU and duplicate-job rate, and set a dead-letter or failure path for poison inputs.

**复习映射**：S4、S6、S7、S10；R7 重试分类。


#### D8 Breadth 场景题答案：REV-3

###### REV-3 按文件数量做一致性哈希

**场景**：对象存储集群用一致性哈希把文件放到节点；运维说“每个节点文件数量基本相同，所以负载已经均衡”。但文件大小差异 100 倍，少数热点文件占大部分读取。指出问题并改进。

**Scenario (English)**: An object-storage cluster places files on nodes using consistent hashing. Operations says, "Every node has roughly the same number of files, so the load is already balanced." But file sizes differ by a factor of 100, and a few hot files account for most reads. Identify the problem and propose improvements.

**60 秒骨架**

- **缺陷**：只均衡 key 数量，没有均衡**字节数、带宽、请求 QPS、CPU**；大文件/热文件所在节点先爆；热点 key 在环上仍是单点；一致性哈希只减少扩缩容时的迁移，不是负载均衡器。
- **改法**：按节点容量加权虚拟节点；监控每节点字节/QPS/磁盘/带宽；大文件切块分散，热对象多副本/缓存/CDN；专用大对象存储池，读写负载分开；扩缩容时渐进迁数据、预热缓存防惊群。
- **取舍**：虚拟节点/副本增加元数据和一致性成本；更均衡换来可预测尾延迟。若单一超热 key 无法拆分，只能缓存/复制读，写仍受单 key 限制。

**English cue:** Consistent hashing balances keys, not bytes or traffic; weight nodes by capacity, watch per-node size and QPS, and handle hot objects with replication or caching.

**完整英文示范（约 70 秒）**

> The ring balances the number of file keys, not the load. If one file is a hundred times larger than another or one object receives most of the reads, the node that owns it can saturate even when every node owns the same number of keys. Hashing also does not fix a hot key because that key always maps to the same primary replica. I would weight nodes by capacity using virtual nodes, and monitor bytes stored, bandwidth, request QPS and CPU per node rather than key count alone. Large objects can be chunked across nodes, while hot objects need caching at the edge and multiple read replicas. When adding a node, move data gradually and warm caches so the new node is not overloaded. The trade-off is more metadata and replication complexity for better balance and tail latency, and for a single extremely hot write key the solution is batching or splitting that key rather than only changing the hash ring.

**复习映射**：S6 分片/扩容、S-V5 热点租户、S3。


#### D8 Breadth 场景题答案：EST-1

###### EST-1 日志保留一年的存储成本

**场景**：100 个服务，平均每个每秒写 200 条日志；压缩后每条日志平均占磁盘 300 字节。计划保留一年，存两份副本，索引/元数据开销按 20% 估。需要多少存储？热数据只留 30 天又需要多少？

**Scenario (English)**: One hundred services each write an average of 200 log lines per second; after compression, each line occupies an average of 300 bytes on disk. The retention plan is one year with two copies, and index/metadata overhead is estimated at 20%. How much storage is needed? How much is needed if only 30 days of hot data are kept?

**60 秒骨架**

- **假设**：使用压缩后的平均落盘大小；读/写峰值另算，副本数 2，额外开销系数 1.2。
- **公式**：写入字节/秒 = 服务数 × 每服务条/秒 × 每条存储大小；日增量 = ×86,400；年量 = 日增量 ×365 ×副本 ×开销。
- **数量级**：100×200=20,000 条/秒；×300 B≈6 MB/s；一天约 0.52 TB；单副本一年约 189 TB；两副本加开销约 **454 TB（约 0.45 PB）**。30 天双副本加开销约 **37 TB**。
- **含义**：这不是靠单机本地盘随便留的量。采集先入缓冲/消息队列，批量压缩落对象存储；按生命周期把 30 天热数据放可查询层，老数据转低成本归档；高噪声 debug 日志采样，保留期由合规决定。
- **取舍**：保留越久、查询越快，成本越高；先抽样测真实平均字节数，并区分索引与压缩比例。

**易错/追问**：只按 20,000 条/秒报答案却不换算 PB；忘记副本和索引；把 365 天热索引都放搜索集群；日志峰值写入带宽与容量是两笔账。追问：“如果平均每条只有 100 B 呢？”按比例缩放并复述假设，不重算到精确个位。

**完整英文示范（约 70 秒）**

> Let me state the assumptions first. A hundred services at two hundred lines per second is twenty thousand lines per second. If one stored line averages about three hundred bytes after compression, that is six megabytes per second, or roughly 0.52 terabytes per day. Over 365 days a single copy is about 189 terabytes. With two replicas and about twenty percent overhead for indexes and metadata, I would provision roughly 454 terabytes, or about 0.45 petabytes, for a year. For the hot thirty days the same math gives around 37 terabytes with replication. That tells me storage cost is significant but predictable. I would stream logs into a buffer, batch and compress them in object storage, and use lifecycle policies to move older data to cold tiers while keeping only the recent window searchable. I would also sample debug logs and monitor actual bytes per event. The trade-off is retention and query speed versus cost, and I would validate the average size from a real one-day sample.

**复习映射**：S11 容量估算、S9 可观测性。



#### D8 考前口语：60 秒英文自我介绍框架（只用真实经历）

- **0–10 秒：我是谁** — 当前/最近职位、年限、主要后端方向。
- **10–25 秒：我做成过什么** — 选一个真实项目：背景 → 你的职责 → 动作 → 结果（数字/影响）。
- **25–45 秒：技术亮点** — 2 个关键词，例如 Java/Spring、幂等/一致性、性能或稳定性；只讲你真正做过的。
- **45–60 秒：为什么匹配** — 与 Backend GCB5 的工程能力、调试/交付/协作相连接。

句式骨架：`I'm a backend engineer with ... experience. In my recent project, I ... As a result, ... I'm interested in this role because ...` 先用中文写下真实事实和数字，再翻成英文；不要编造头衔、项目或业绩。答题时放慢语速，说完即可，不追加未经准备的经历。

## 12-29 周二 · 14:00 考试日流程

> **前提**：12-29 请假或至少从 12:30 起不安排工作。若无法请假，提前和主管确认午间离场；09:00–11:30 只在工间做最多 10 分钟的轻量回顾，12:30 后必须独处完成设备检查。

- **08:00–09:00 起床、正常早餐**：不空腹猛喝咖啡，不刷整题、不看别人押题。
- **09:00–11:30 正常生活/轻量保温**：最多 10–15 分钟看自己的错题卡、英文开场/收尾句；不学新知识、不做整套模拟。
- **11:30–12:30 正常午餐**：避免过饱；证件、电脑、充电器、耳机提前放好。
- **12:30–13:20 检查设备与环境**：笔记本/台式机、Chrome 或 Firefox、网络、电源、摄像头、麦克风、耳机；完成 AV Test，关闭无关应用/标签/通知，确认安静环境。
- **13:20–13:40 提前就位**：按邀约链接进入面试等待；深呼吸，看一页自我介绍/开场句；不再临时背新题。
- **13:40–13:45 机动/洗手间**：离开屏幕活动一下；不再改答案。
- **13:45–14:00 等待开始**：轻量呼吸/喝水，确认处于静音和安静环境。
- **14:00 开始（计划 50 分钟：Breadth 20 + Coding 30；邀约若写 45–60 分钟以邀约为准）**：
  - Breadth 20 分钟：每题先结论 → 2 点理由/结构 → 一句 tradeoff；估算先讲假设，找缺陷先指最先爆的环节。
  - Coding 30 分钟：读题/跑测试 → 复现 → 边做边说 → 最小修改 → 回归旧测试 → 最后 1–2 分钟口述根因、边界、取舍、还会补的测试；不要长时间沉默。
- **考试结束后**：休息、复盘，不立即刷题；以正式邀约上的实际时间和链接为准。

# 附录 A　面试实战与英文模板


这一章只保留最能提分的内容：自我介绍、20+30 时间分配、英文模板和考前清单。

## 3.1  自我介绍：60 秒讲清三件事

自我介绍不是复述简历，而是给面试官一个“继续追问的钩子”。60 秒只讲三件事：**你是谁、你做成过什么、你为什么适合这个岗位**。

> **使用前提**：以下均为可填写的结构与模板，不是可直接照背的范文。请把 `[...]` 替换为你的真实经历、职责和结果；当前截图的目标是 GCB5（Mid-level），建议突出独立交付、代码质量、debug 与持续改进。不要虚构年限、头衔、项目或数字。公司名、学校名不必在开场逐一报出。

### 4.1.1  60 秒结构

*清单 4-1  自我介绍 60 秒结构*

- **0–10s**
  - 要讲什么：身份 + 年限 + 领域
  - 填入你的事实：`[Backend engineer / Java backend engineer]，[X] 年经验，主要做 [领域/系统类型]`
- **10–30s**
  - 要讲什么：最近项目 + 职责
  - 填入你的事实：`[系统/服务为谁解决什么问题]`；你具体负责 `[API / 数据模型 / 某个模块 / 排障与交付]`
- **30–45s**
  - 要讲什么：一个能体现你能力的代表性成果或改进
  - 填入你的事实：`[背景与难点]` → 你采取了 `[行动]` → 结果为 `[可核实的指标或变化]`
- **45–55s**
  - 要讲什么：2 个与岗位相关的优势 + 证据
  - 填入你的事实：例如 `[接口设计/测试/排障/性能优化]`，各配一个你真正做过的例子
- **55–65s**
  - 要讲什么：动机 + 钩子
  - 填入你的事实：为什么这个岗位、这个阶段适合你；结尾 hook 指向你希望被追问的真实项目

**英文 60 秒模板（替换全部方括号内容后再练）**

> **60-second version（填完约 110–140 词 / 60–70 秒）**
>
> “Hi, I'm [name], a backend engineer with [X] years of experience in [domain]. Currently I work on [system or service], which [what it does and for whom]. I'm responsible for [your concrete scope, e.g. designing APIs, maintaining data models, debugging production issues and delivering changes safely]. One example I'm proud of is [short project or problem]: [what you did, in first person], which led to [verifiable result]. I enjoy [two strengths with evidence, e.g. debugging complex issues and keeping legacy behavior stable while adding features]. I'm interested in this backend role because [honest motivation connected to the team's work], and I'd be happy to go deeper into [one real project or technical decision].”

### 4.1.2  30 秒 / 15 秒版

> **30-second version（模板，约 50–75 词；优先保留最近项目和一个结果）**
>
> “Hi, I'm [name], a backend engineer with [X] years in [domain]. I currently work on [system], where I focus on [scope and strengths]. Recently I [action + verifiable result]. I'm interested in this role because [short motivation].”

> **15-second elevator version（模板，约 30–40 词）**
>
> “[Role], [X] years in [domain]. I build [type of systems] with [two core skills]. Recently I [one concrete result]. I'm interested in this role because [short motivation].”

**中文 60 秒模板**

> **中文版（替换方括号后约 160–200 字）**
>
> “面试官您好，我是 `[姓名/英文名]`，做后端开发 `[X]` 年，主要领域是 `[领域]`。我目前在 `[项目/团队]` 负责 `[具体系统或模块]`，它主要服务于 `[用户/业务]`。我具体负责 `[职责范围，例如接口设计、数据模型、线上排障和交付]`。让我比较有成就感的一件事是 `[真实项目或问题]`：当时 `[难点]`，我 `[具体行动]`，最终 `[可核实的结果]`。我的优势是 `[优势一]` 和 `[优势二]`，都有实际例子可以展开。我对这个岗位感兴趣，是因为 `[与岗位相关的真实动机]`，也愿意深入聊聊 `[真实项目或技术决策]`。”

### 4.1.3  素材库：从简历里挑什么

- **身份与技术栈**：`[实际年限]`、`[主攻语言/框架]`、`[数据库/中间件]`；只列真正写过、经得起追问的技术。
- **当前项目**：业务背景、用户规模、你负责的服务或模块、接口/数据模型/事务边界；分清 team scope 与 personal ownership。
- **代表成果（准备 2–3 个）**：每个写成“问题/目标 → 我的行动 → 可核实结果”。可来自修 bug、性能优化、新功能交付、迁移、自动化或测试补齐。
- **Debug 与协作证据**：如何复现、定位根因、评估回归风险；如何与产品、测试、上下游或资深同事对齐 API 与上线方案。GCB5 重点看能否可靠完成交付并主动沟通。
- **工程习惯**：单元测试、code review、日志/指标、文档、灰度与回滚；只说自己真实做过并愿意展开的部分。
- **动机素材**：为什么这个岗位的职责（服务端逻辑、数据库、API、性能、安全、可扩展性、可靠性）与你的下一步匹配；不要用空泛的“想学更多”代替具体理由。

> **一句话定位（开场第一句）**
>
> “[Role] with [X] years in [domain]; I build [type of backend systems] with [core skills], and I care about [one evidence-backed strength].”

### 4.1.4  自我介绍后的高频追问

- **Walk me through your most recent project.** → 用 2 分钟 STAR 讲真实项目：S `[业务背景与规模]`；T `[你要解决的问题或交付目标]`；A `[你个人的设计、编码、调试或协作动作]`；R `[上线效果或可核实指标]`。重点说“我做了什么”，团队成果如实说“我们”。
- **Why are you looking for a new role?** → 说 1–2 个正向、具体的理由：想承担更完整的服务交付、深入某类后端问题、在新平台解决更大规模的问题；不要抱怨现公司或同事。
- **Why this role / why this company?** → 从正式岗位描述中选 2 点（例如 API/数据库质量、可靠性、性能与安全），分别对应你真实做过的一件事；公司层面只谈你核实过的信息。不要假设或照搬笔记里的公司/行业背景。
- **Biggest technical challenge?** → 选一个真实的复杂问题：`[约束]` → `[你如何拆解和权衡]` → `[如何验证]` → `[结果与复盘]`。可以是线上事故、性能问题、数据迁移或高风险功能交付。
- **How do you use AI coding assistants?** → 如实际使用，可讲测试生成、重构、日志分析等；说明不输入机密数据、不盲信生成代码、逐行 review 并用测试验证。没有使用就如实回答。
- **Strengths and weaknesses?** → 优势选与岗位相关的 2 项并配证据；弱项选真实、可控且正在改进的一项，说明具体改进动作和进展。

### 4.1.5  表达细节与自检

- 控制在 **60–90 秒**，不超过 2 分钟；面试官说“briefly”时直接用 30 秒版。
- 先给一句话定位，再展开一个项目；不要从大学或第一份工作讲起。
- 只放 1–2 个数字/结果；技术栈不要报菜名。
- **结尾留钩子**：“Happy to go deeper into [a real project or technical decision].”
- **开场别放的两样**：AI 编码（留给追问）、现雇主/外包公司名（问再答，不要自我标签化）。
- **录音回听**；把自选技术栈里的关键词、项目名和指标说顺，语速慢半拍，不抢快。
- 中文面试同理：不要背简历，讲“我做成了什么、为什么适合”。

> **30 秒自检清单**
>
> 有没有一句话说清“我是谁”？
>
> 有没有一个具体项目 + 一个结果？
>
> 有没有连接到这家公司 / 这个岗位？
>
> 有没有超过 90 秒？
>
> 有没有把“我们团队”说成“我”？（诚实区分 I built / I contributed / I was part of）

## 3.2  20 + 30 分钟怎么分配

*清单 4-2  整场时间分配*

- **开场 / 自我介绍**
  - 时长：2–4 min
  - 你要做的事：60 秒定位；把话题引向最近项目
- **System Design**
  - 时长：20 min
  - 你要做的事：回答一组相互独立的 breadth 主题（题量以现场为准）；每题控制在约 3–4 分钟，留一个 tradeoff
- **Real-World Coding**
  - 时长：30 min
  - 你要做的事：读码 3–5 min；复现 5 min；改 10–15 min；测试 5 min；口述 3 min
- **反问**
  - 时长：3–5 min
  - 你要做的事：团队当前最重要的后端问题；岗位前 6 个月成功标准

- System Design 不要恋战：一个点讲深，其他点一句带过。
- Coding 先跑测试，再改代码；每 2–3 分钟同步一次思路。
- 最后一定留 1 分钟说“我还会加什么测试/监控”。

> **注**：当前截图只给出 20 min System Design + 30 min Real-World Coding 这两段及其权重。上表的开场、反问时长来自旧笔记的推测；整场可能是 60 分钟或 50 分钟、是否单独计时，均以正式邀约为准，不能按本表反推。

## 3.3  英文模板：设计、调试、加功能

*清单 4-3  英文口述模板*

- **设计开场**：“Before I design, let me confirm the scale, read/write ratio, consistency and latency budget.”
- **设计结构**：“The API would be …, backed by …; I'd cache … and use … for async work.”
- **设计取舍**：“The tradeoff is …; the worst case is …, and I'd mitigate it with ….”
- **调试开场**：“Let me run the tests first and reproduce it with a small case.”
- **调试定位**：“The root cause is …; I'll make the minimal change and add a regression test.”
- **加功能**：“I'll extend the existing endpoint instead of changing its contract, then add validation and tests.”
- **收尾**：“The main risk is …; I'd verify it with … and roll it out behind a flag.”
- “Let me think out loud.”
- “I'll keep the change minimal to avoid breaking existing callers.”
- “I'd add a test for the empty case, the duplicate case and the concurrent case.”
- “That's a good point — I'd handle it with a unique constraint / idempotency key.”

## 3.4  考前清单（以 D1–D8 为主线）

- **考前 7–3 天**：完全按文首 D1–D8 执行。T1（R2/V1、D1、F1、Java 速问、高频六场景）优先；T2 主干 R1/R5/F2/R7/M2/M3 按天完成。T3（R3/R4/R8–R11、D2）只有主线按时完成且精力好才在附录 C 选做；V4/V5 分别在 D1/D5 答案区作为选练，不能挤掉当天任务或睡眠。
- **考前最后一天（12-28，D8）**：按 D8 晚间表 21:00–22:10 做六连抽、错题卡、自我介绍/清单；22:10 硬停，按平时时间睡。
- **考试当天（12-29 周二 14:00）**：早上正常早餐；最多 10–15 分钟看错题卡与英文开头/收尾句；不刷整题、不看别人押题。12:30 开始检查证件、网络、电源、摄像头、麦克风/耳机与安静环境，按邀约提前就位。
- **面试中**：先说思路再动手；Breadth 每题结论→2 点理由→tradeoff；Coding 先可运行版本，再优化。
- **物品与状态**：提前确认邀约时间、允许工具、摄像头与电源；早餐正常、不空腹猛灌咖啡；面试中先说思路再动手，不会时给可工作的简单方案。

## 3.5  行为面 STAR 故事准备：真实经历模板（Behavioral）

当前截图只描述两个评估环节，未列出独立的行为面；以下作为简历追问、协作沟通与反问环节的准备，不假设一定单独计分。**只用你真实经历过的案例**：可以先写下事实，再压缩成 STAR；不要套用别人的项目、职责或业绩数字，也不要披露前雇主的机密信息。

**五类高频问题 + 30 秒填写框架（中文）**

- **“讲一次你和同事有分歧的经历。”** S `[真实背景与分歧点]`；T `[共同目标与约束]`；A `[你如何用数据、文档或小实验对齐，做了什么妥协]`；R `[最终方案、结果，以及你从对方身上学到什么]`。
- **“讲一次 deadline 很紧的项目。”** S `[真实项目与截止时间]`；T `[必须交付的范围与不能牺牲的质量]`；A `[你如何排优先级、沟通风险、分阶段交付]`；R `[实际按时交付了什么、哪些延后、如何验证]`。
- **“讲一次线上事故/复杂 bug。”** S `[用户影响与现象]`；T `[止血与定位目标]`；A `[你如何复现、查日志/指标、缩小范围、修复并防回归]`；R `[恢复时间、根因、后续改进与你的具体贡献]`。
- **“讲一次跨团队推动。”** S `[涉及哪些团队及为何需要协作]`；T `[需要对齐的接口/数据/时间窗口]`；A `[你如何明确契约、同步进度、灰度与回滚]`；R `[实际切换结果或里程碑]`。
- **“讲一次技术取舍。”** S `[当时要选的两个或多个方案]`；T `[延迟、一致性、成本、风险等真实约束]`；A `[你比较了哪些证据、最终选择及原因]`；R `[真实结果、代价与如果重来会怎么改]`。

**English STAR fill-in framework（替换方括号，不要照搬别人的故事）**

- **Conflict** — "S: [real disagreement and context]. T: [shared goal and constraint]. A: [how I used evidence or a small experiment to align, and the trade-off]. R: [decision, measurable outcome, what I learned]."
- **Deadline** — "S: [real deadline and scope]. T: [what had to ship and what quality could not be compromised]. A: [how I prioritized, raised risks, and staged the delivery]. R: [what shipped on time, what followed later, how it was verified]."
- **Incident** — "S: [real incident or bug and user impact]. T: [stop the impact and find the cause]. A: [how I reproduced, investigated and fixed it, and what regression test or guardrail I added]. R: [recovery time, root cause, follow-up, and my specific contribution]."
- **Cross-team** — "S: [real cross-team dependency]. T: [contract or migration that had to be aligned]. A: [how I clarified the contract, communicated progress, and planned rollout or rollback]. R: [actual outcome and what I would improve]."
- **Trade-off** — "S: [real options we compared]. T: [actual latency, consistency, cost or risk constraints]. A: [what evidence I compared and why we chose the option]. R: [real result, remaining cost, and what I would do differently]."

**准备与追问检查**

- 每个故事先写事实卡（时间、你的角色、行动、证据），再压到约 30–45 秒；没有可靠数字就诚实描述范围或定性结果，不编造提升百分比。
- 诚实区分个人与团队：用 “I did…” 讲自己的动作，用 “we” 讲团队成果，能回答 *What was your specific contribution?*。
- 预想追问：`What would you do differently?` / `How did you measure it?` / `What was the hardest trade-off?` / `What would you do if the constraint changed?`——提前核对每个细节，确保能自洽。
- 结果不理想的故事也可以准备：重点讲你如何发现问题、止损、复盘和防止复发；不要把它包装成完美成功。

## 3.6  补测试练习（Regression test）

当前截图的编码口径是 **debug + adding functionality**；“补测试是否单独计分”并未在截图中说明。不过 `problems/` 的 R1–R11 已经带 JUnit，练习时不要只修到绿，要**再加一条回归测试**来证明旧实现确实会失败、你的修复覆盖了风险。固定流程：

- 先跑 `mvn test`，确认红的是哪条、断言什么；F1、F2 的基线则是全绿，先新增一个表达新功能的 failing test；
- 修到绿后，为这个修复补一条新测试（不改原测试）：覆盖边界或并发，而不是重复原用例；
- 测试名写清行为（如 `concurrentRetriesCreateOnePayment`），断言具体值和条数；
- 再跑一遍全绿，最后 `git diff` 自查：只改必要文件。

例子：R1 补“8 线程同 key 只留一条”；R9 补“自环返回 false”；R6 补“两个不同前缀互不干扰”。这三条都能让“只修表面”的实现重新变红。

**好测试 vs 坏测试**

```java
// 坏：只是重复原用例，把修法删掉也能过
@Test void retryWorks() {
    service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
    service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
    assertThat(repo.count()).isEqualTo(1);
}

// 好：覆盖并发边界，修法被移除就会红
@Test void eightConcurrentRetriesKeepOneRow() {
    // 8 threads, same key, CountDownLatch
    assertThat(repo.count()).isEqualTo(1);
}
```

**检查清单**：名字说行为；一个测试一个断言主题；构造最小数据；断言具体值/条数；**换回旧实现必须变红**。

## 3.7  出声演练（Think aloud，录音）

沟通是面试中很重要的表现维度（当前截图未给出具体评分细则）。每周至少一次：开录音，全程英文，按下面脚本各讲 2 分钟。

- **读陌生代码**：“I start from the failing test → find the entry point → trace the data flow → note the suspicious branch.”
- **Debug 叙述**：“The test expects X but gets Y; the gap is Z; I’ll verify by adding a log/assert before changing anything.”
- **加功能叙述**：“I’ll reuse the existing service, add the query filter, keep the API shape, and add a regression test for the new behavior.”
- **收尾**：“Trade-off is A vs B; I picked A because …; the risk is …; I’d verify with ….”

录音回听只查三件事：有没有卡顿超过 5 秒、有没有说“I don’t know”后停住、有没有给出取舍和验证方式。

**30 分钟录音演练**

- 0–5 min：出声读代码——“I start from the failing test, find the entry point, trace the data flow, and note the suspicious branch.”
- 5–20 min：边改边说——每 2–3 分钟一句“I am doing X because Y; if it fails I will check Z.”
- 20–25 min：补回归测试，说明“this test would fail on the old implementation because …”。
- 25–30 min：讲 diff 和取舍——“the trade-off is A vs B; I picked A; the risk is …; I would verify with ….”

**自评（5 项）**：卡顿 >5 秒？说过 “I don’t know” 就停？没说取舍？没给验证方式？测试没覆盖旧实现？——占两项以上，重录。

---

---

# 附录 B　白板图与 Java 考前速查

## 4.4  六张白板图：三分钟讲清（汇总速查；正文对应天已内嵌）

画图只画主路径，先画 4–6 个框，再用口述补失败路径、监控和取舍。以下是自编 Mermaid 示意图，GitHub/支持的 Markdown 预览可直接渲染。

### 图 B1  REST 服务

```mermaid
flowchart LR
    C["Client"] -->|"HTTPS request"| G["Load balancer / API gateway"]
    G --> A1["REST API instance 1"]
    G --> A2["REST API instance 2"]
    A1 --> DB[("Database")]
    A2 --> DB
```

**口述**：客户端经 HTTPS 到负载均衡/网关，再分发到无状态 API 实例，实例共享数据库；API 可水平扩展，数据库用索引/副本扩展。HTTP 语义给 2xx/4xx/5xx，写接口加幂等键；网关做认证、限流，健康检查摘除坏实例。

### 图 B2  缓存（cache-aside）

```mermaid
flowchart LR
    C["Client"] --> A["API service"]
    A -->|"1 read"| K["Cache"]
    K -->|"2a hit"| A
    K -->|"2b miss"| D[("Database")]
    D -->|"3 fill"| K
    D -->|"return result"| A
    A -.->|"write commit DB first"| D
    A -.->|"invalidate or retry with TTL"| K
```

**口述**：读先查缓存，命中返回；未命中读数据库再回填，Key 加 TTL。写先提交数据库再删缓存，删失败重试并用 TTL 限制陈旧；热点 key 防击穿，更新后用版本或延迟双删缓解旧读回填。取舍是延迟与数据库负载改善，但引入最终一致窗口。

### 图 B3  消息队列

```mermaid
flowchart LR
    P["Producer / API"] -->|"publish event"| Q["Queue / topic"]
    Q --> C1["Consumer instance 1"]
    Q --> C2["Consumer instance 2"]
    C1 --> D[("Consumer DB")]
    C2 --> D
```

**口述**：生产者把事件发到队列解耦并削峰，多个消费者实例按分区/竞争消费；同一分区内有序，跨分区不保证全局顺序。业务事务与事件用 outbox 保证不丢，消费者用唯一事件 ID 幂等，业务提交后再 ack；失败重试 + DLQ 并监控积压。语义是至少一次，不假设 broker 只投一次。

### 图 B4  主从复制（读写分离）

```mermaid
flowchart LR
    A["Application"] -->|"writes and strong reads"| P[("Primary DB")]
    A -->|"eventual reads"| R["Read router / LB"]
    R --> R1[("Replica 1")]
    R --> R2[("Replica 2")]
    P -.->|"async replication with lag"| R1
    P -.->|"async replication with lag"| R2
```

**口述**：写和必须读到最新数据的请求走主库，普通读分到只读副本；主库异步复制到副本会有延迟，对“读到自己刚写”按用户路由主库或按版本等待。副本故障摘除降级，主库故障需要选主与切换并接受一定 RPO；副本扩读不扩写。

### 图 B5  分布式限流

```mermaid
flowchart LR
    C1["Client"] --> G1["Gateway 1"]
    C2["Client"] --> G2["Gateway 2"]
    G1 -->|"atomic Lua"| R[("Shared Redis quota")]
    G2 -->|"atomic Lua"| R
    R -->|"allow / deny"| G1
    R -->|"allow / deny"| G2
```

**口述**：多个网关不能各放本地桶，否则总额度被实例数放大。按用户+接口+窗口把令牌桶/滑窗状态放 Redis，Lua 脚本原子完成补充、扣减、过期，用服务端时间避免时钟漂移。拒绝返回 429 + Retry-After；Redis 故障时按业务选 fail-open 保守放行或 fail-closed 保护，并监控误限。

### 图 B6  支付幂等

```mermaid
flowchart TD
    C["Request or retry with same tenant and idempotency key"] --> A["Payment API"]
    A --> E{"Key already stored for tenant"}
    E -->|"yes, same fingerprint"| OK["Return original result"]
    E -->|"yes, different fingerprint"| CF["409 Conflict"]
    E -->|"no"| T["Transaction: insert payment row carrying idempotency key"]
    T --> U[("Unique tenant and idempotency key")]
    U -->|"insert wins"| OK
    U -->|"duplicate-key loser"| Q["Re-read stored winner, compare fingerprint"]
    Q -->|"same"| OK
    Q -->|"different"| CF
```

**口述**：客户端重试携带同一幂等键。服务端按租户+key 查已存记录，请求指纹相同返回原结果，指纹不同（金额或 orderId 等）返回 409；未命中时插入 payment 行（该行同时保存幂等键；本题复用 payment 表，独立幂等表/TTL 是通用扩展），用唯一约束处理并发。撞键输家回查赢家，不要在 rollback-only 外层事务里继续；记录保留到重试窗口结束。取舍是存储/查询开销换重试安全。

## 4.5  Java 一页易错速查（Java 17）

只背易错点，最终以官方 API/测试为准。依据：[Oracle Java SE 17 API](https://docs.oracle.com/en/java/javase/17/docs/api/)、[JUnit 5 User Guide](https://docs.junit.org/5.13.2/user-guide/index.html)、[Spring Transaction Management](https://docs.spring.io/spring-framework/reference/data-access/transaction.html)、[MDN HTTP Status](https://developer.mozilla.org/zh-CN/docs/Web/HTTP/Reference/Status)。

| 主题 | 必会 / 易错点 |
|---|---|
| **金额** | 不用 `double`；`BigDecimal` 用字符串/`valueOf` 构造；`equals` 看 scale、比较数值用 `compareTo`；除法必须给 scale 与 `RoundingMode`（题用 `HALF_UP`）；固定两位交易可考虑最小货币单位 `long`。 |
| **Stream** | `Stream.toList()` 返回不可修改列表；`Collectors.toMap` 默认重复 key 抛异常，需 merge 函数并注意 null；`computeIfAbsent` 返回已有/计算值，映射函数返回 null 不建条目；不要在流里修改外部集合。 |
| **集合** | `HashMap` 用 `equals/hashCode`，key 入表后不要改；`List.of`/`Map.of` 不可变且拒绝 null；需要顺序用 `LinkedHashMap/LinkedHashSet`。 |
| **并发集合** | `HashMap` 非线程安全；`ConcurrentHashMap` 不允许 null key/value，`putIfAbsent`/`remove(key,val)`/`compute` 原子，但“先查后算再写”的复合业务仍需锁或数据库约束。 |
| **日期时间** | 用不可变线程安全的 `java.time`：`Instant` 时间点、`LocalDate` 日期、`ZonedDateTime` 时区、`Duration` 间隔；测试注入 `Clock`；跨午夜/夏令时不要硬编码一天 86400 秒；旧 `SimpleDateFormat` 非线程安全。 |
| **异常** | checked 继承 `Exception` 必须处理/声明，unchecked 继承 `RuntimeException`；捕获具体异常，保留 cause 用 `new IllegalStateException("...", e)`；重试只针对瞬态且幂等，总尝试次数与重试次数别混。 |
| **JUnit/AssertJ** | `@Test`、`@BeforeEach` 每测隔离；`assertThat(actual).isEqualTo(expected)`、`assertThatThrownBy(() -> ...).isInstanceOf(X.class).hasCauseInstanceOf(Y.class)`；一个测试固定一个行为主题；回归测试应“换回旧实现就红”。 |
| **测试替身** | Stub 给固定应答，Spy 记录调用，Mock 预设交互期望，Fake 是可用内存实现；本仓库常用 lambda 当 stub 并用 `AtomicInteger` 计调用次数，比引入重框架更直接。 |
| **Spring 事务** | `@Transactional` 经 Spring 代理生效，同类自调用不经过代理；默认运行时异常/Error 回滚，受检异常要 `rollbackFor`；`readOnly=true` 是提示；传播默认 `REQUIRED`，`REQUIRES_NEW` 独立；事务内避免远程调用并保持短小；唯一键冲突回查注意 rollback-only。 |
| **HTTP 状态码** | `200` 成功、`201` 创建、`204` 无响应体；`400` 请求格式/参数错误、`401` 未认证、`403` 无权限、`404` 不存在；`409` 与资源当前状态/幂等冲突（同 key 不同金额）；`422` 语义校验失败按契约取舍；`429` 限流可带 `Retry-After`；`500` 服务内部、`502` 上游坏响应、`503` 暂不可用、`504` 上游超时。 |

**考前 15 分钟只看**：金额比较与除法；Map 去重合并；`toList()` 不可变；时间窗；异常 cause 与重试次数；自调用事务失效；409 vs 400 vs 429。

---

---

# 附录 C　选做加练（主线完成后才看）

## C.1　其他后端编码项目

### R3 · N+1 查询 / 缺索引

**English ticket:** `PolicyService.getPolicies(tenantId)` must return every policy with its customer name using no more than two prepared statements regardless of policy count. Fix the N+1 query pattern, preserve missing-customer failure semantics, and add an index on `policy(tenant_id)` as needed.

保单列表在测试环境很快，生产租户数据一多就超时。你要找出 N+1，并用批量查询修掉。

**开场问法（English）**

> “The policy list is fine in staging but times out for our biggest tenant. Find out why and fix it.”
>
> **→** 循环里逐条查客户是 1+N。改成先收集 `customerId`，用 `findAllById` 批量查回，`Collectors.toMap` 建索引后在内存组装，查询次数降到 2。
>
> **EN｜** The loop queries the customer per policy — that is 1+N. I collect the customer ids, batch-load them with `findAllById`, index them by id with `Collectors.toMap`, and assemble in memory: two queries instead of 1+N.

**现有代码（节选）**

**R3Before.java**

```java
package com.example.policies.service;

import com.example.policies.domain.Customer;
import com.example.policies.domain.Policy;
import com.example.policies.repo.CustomerRepository;
import com.example.policies.repo.PolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PolicyService {

    private final PolicyRepository policyRepo;
    private final CustomerRepository customerRepo;

    public PolicyService(PolicyRepository policyRepo, CustomerRepository customerRepo) {
        this.policyRepo = policyRepo;
        this.customerRepo = customerRepo;
    }

    @Transactional(readOnly = true)
    public List<PolicyView> getPolicies(String tenantId) {
        List<Policy> policies = policyRepo.findByTenantId(tenantId);
        return policies.stream()
                .map(p -> {
                    Customer customer = customerRepo.findById(p.getCustomerId())
                            .orElseThrow();
                    return new PolicyView(p.getId(), customer.getName(), p.getStatus());
                })
                .toList();
    }
}
```

**问题**

- 1 次查保单 + N 次查客户：典型 N+1。
- `schema.sql` 的 `policy` 表没有任何索引，`findByTenantId` 在大租户下会全表扫描；本题用 Hibernate 统计只验证查询条数，索引需单独补上。
- 客户被删/为空时 `orElseThrow` 会让整页失败。

**最小修改**

先给 `src/main/resources/schema.sql` 补租户查询索引：

```sql
CREATE INDEX ix_policy_tenant ON policy (tenant_id);
```

再把 `PolicyService.java` 的查询改为批量加载（同时补齐新增的 import）：

```java
package com.example.policies.service;

import com.example.policies.domain.Customer;
import com.example.policies.domain.Policy;
import com.example.policies.repo.CustomerRepository;
import com.example.policies.repo.PolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PolicyService {

    private final PolicyRepository policyRepo;
    private final CustomerRepository customerRepo;

    public PolicyService(PolicyRepository policyRepo, CustomerRepository customerRepo) {
        this.policyRepo = policyRepo;
        this.customerRepo = customerRepo;
    }

    @Transactional(readOnly = true)
    public List<PolicyView> getPolicies(String tenantId) {
        List<Policy> policies = policyRepo.findByTenantId(tenantId);

        Set<Long> customerIds = policies.stream()
                .map(Policy::getCustomerId)
                .collect(Collectors.toSet());

        Map<Long, Customer> customers = customerRepo.findAllById(customerIds).stream()
                .collect(Collectors.toMap(Customer::getId, c -> c));

        return policies.stream()
                .map(p -> {
                    Customer c = customers.get(p.getCustomerId());
                    if (c == null) {
                        throw new NoSuchElementException("missing customer for policy " + p.getId());
                    }
                    return new PolicyView(p.getId(), c.getName(), p.getStatus());
                })
                .toList();
    }
}
```

**补测试**

- 用 Hibernate Statistics 断言：查询次数从 1+N 降到 2。
- 返回的客户名正确（Alice / Bob / Alice）。
- 客户被删或缺失：仍按当前服务约定拒绝处理（抛异常），不在本题范围。

> **→** 根因是循环里逐条查客户，形成 1+N。修法是先收集客户 id，`findAllById` 一次查回，用 `Collectors.toMap` 建 id 到客户的索引，再在内存里组装；查询次数从 1+N 降到 2。
>
> **EN｜** The loop queries the customer per policy, which is 1+N. I collect the distinct customer ids, batch-load them with `findAllById`, index them by id with `Collectors.toMap`, and assemble the views in memory — two queries instead of 1+N.

**口述（60 秒）**

> **中**：测试断言查询次数 ≤ 2，实际是 1+N；根因是循环里逐条查客户。修法是先收集 id、findAllById 一次查回、toMap 建索引后在内存组装；取舍是内存换查询次数。
>
> **EN**：The test asserts at most two queries but we see 1+N — the loop loads the customer per policy. I collect the ids, batch-load with findAllById, index them by id and assemble in memory: two queries, at the cost of holding one page of customers.

### R4 · 刷卡跨午夜 / 时间窗口

**English ticket:** A swipe is an employee ID plus a minute of day (0–1439). Return every employee with at least three swipes in any 60-minute window, including windows crossing midnight; values contain the three matching sorted minutes. When several windows qualify, return the earliest one on the clock face. Input is unordered.

同一员工 60 分钟内刷卡 3 次判为可疑；输入未排序，且允许跨午夜。现有实现只处理了普通三连。

**开场问法（English）**

> “Three swipes within 60 minutes means suspicious. The current code misses the ones that cross midnight — can you fix it?”
>
> **→** 排序后复制一份 `+1440` 把环拉直，滑三窗口判 `<= 60`，再 `% 1440` 还原钟点并排序输出。
>
> **EN｜** Sort, duplicate the array with `+1440` to unroll the day ring, slide a three-element window and check the span is `<= 60`, then map back with `% 1440` and sort.

**现有代码（节选）**

**R4Before.java**

```java
package com.example.swipes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Flags employees who badged in three times within 60 minutes.
 * Times are minutes from midnight (0-1439); input order is not guaranteed.
 */
public class SwipeAnalyzer {

    public Map<String, List<Integer>> findSuspicious(List<Swipe> swipes) {
        Map<String, List<Integer>> byEmployee = new HashMap<>();
        for (Swipe swipe : swipes) {
            byEmployee.computeIfAbsent(swipe.employeeId(), k -> new ArrayList<>())
                    .add(swipe.minuteOfDay());
        }

        Map<String, List<Integer>> result = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : byEmployee.entrySet()) {
            List<Integer> times = new ArrayList<>(entry.getValue());
            Collections.sort(times);

            for (int i = 0; i + 2 < times.size(); i++) {
                if (times.get(i + 2) - times.get(i) <= 60) {
                    result.put(entry.getKey(), List.of(times.get(i), times.get(i + 1), times.get(i + 2)));
                    break;
                }
            }
        }
        return result;
    }
}
```

**问题**

- 跨午夜（1430, 10, 20）算不出来：排序后 10/20/1430 跨度 1420。
- 重复时间戳要分别计数；现有逻辑没显式覆盖。
- 恰好 60 分钟应算（`<=`），边界容易写成 `<`。
- 输出要求升序，跨午夜取模后要重排。

**最小修改**

**R4After.java**

```java
package com.example.swipes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SwipeAnalyzer {

    public Map<String, List<Integer>> findSuspicious(List<Swipe> swipes) {
        Map<String, List<Integer>> byEmployee = new HashMap<>();
        for (Swipe swipe : swipes) {
            byEmployee.computeIfAbsent(swipe.employeeId(), k -> new ArrayList<>())
                    .add(swipe.minuteOfDay());
        }

        Map<String, List<Integer>> result = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : byEmployee.entrySet()) {
            List<Integer> times = new ArrayList<>(entry.getValue());
            Collections.sort(times);
            List<Integer> ext = new ArrayList<>(times);
            for (int t : times) ext.add(t + 1440);

            for (int i = 0; i + 2 < ext.size(); i++) {
                if (ext.get(i + 2) - ext.get(i) <= 60) {
                    List<Integer> window = new ArrayList<>();
                    for (int k = i; k < i + 3; k++) window.add(ext.get(k) % 1440);
                    Collections.sort(window);
                    result.put(entry.getKey(), window);
                    break;
                }
            }
        }
        return result;
    }
}
```

**补测试**

- 普通三连：1315/1330/1355 -> 命中。
- 跨午夜：1430/10/20 -> [10,20,1430]。
- 同一时刻三次：100/100/100 -> 命中，跨度 0。
- 恰好 60：0/30/60 -> 命中；0/30/61 -> 不命中。
- 只有 2 条/空输入：不命中，不抛异常。

> **→** 现有实现只处理普通三连，跨午夜会算成 1420 分钟。修法是把排序后的时间复制一份加 1440 把环拉直，在拉直数组上滑三窗口判 `<= 60`，取模还原后升序输出。
>
> **EN｜** The current code only handles ordinary triples; across midnight it computes 1420 minutes. I duplicate the sorted times with `+1440` to unroll the day ring, run a three-element window over the linearized array, then map back with `% 1440` and sort.

**口述（60 秒）**

> **中**：测试期望跨午夜的三条被标记，实际为空；根因是只比较原始分钟数。修法是把排序后的时间复制一份 +1440 把环拉直，滑三窗口判 ≤60，取模还原并排序。
>
> **EN**：The test expects a triple across midnight but gets nothing — the code compares raw minutes. I duplicate the sorted times with +1440 to unroll the day, slide a three-element window, and map back with modulo.

### R8 · 审计日志 / 软删除

**English ticket:** `deletePolicy(id, actor)` must soft-delete a policy and append one audit entry. Repeating the same deletion must be idempotent and must not append a second audit entry; `list(tenantId)` must exclude deleted policies.

保单删除是物理删除，审计和监管要求保留记录；同时列表/报表不能把已删除数据算进去。

**开场问法（English）**

> “Policy delete is a hard delete, but audit requires us to keep the record, and lists must not count deleted rows. How would you change it?”
>
> **→** 改成软删除（`deleted_at`）+ 审计表；查询统一过滤 `deleted_at is null`（默认作用域/视图），旧数据迁移为 NULL。
>
> **EN｜** Switch to soft delete with a `deleted_at` column plus an audit table; filter `deleted_at is null` in every query, ideally through a default scope or view, and migrate old rows as NULL.

**现有代码（节选）**

**R8Before.java**

```java
package com.example.policyadmin.service;

import com.example.policyadmin.domain.Policy;
import com.example.policyadmin.repo.PolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PolicyAdminService {

    private final PolicyRepository policyRepo;

    public PolicyAdminService(PolicyRepository policyRepo) {
        this.policyRepo = policyRepo;
    }

    @Transactional
    public void deletePolicy(Long id, String actor) {
        policyRepo.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Policy> list(String tenantId) {
        return policyRepo.findByTenantId(tenantId);
    }
}
```

**问题**

- 物理删除不可恢复，审计/监管不通过。
- 外键/历史数据可能断裂；报表口径变化。
- 没有记录谁、何时、为什么删除。
- 查询没有过滤 `deleted_at`，软删除后仍会返回。

**最小修改**

1. 给 `Policy`（`domain/Policy.java`）补软删除写入口，保留已有 getter 和表字段 `deleted_at`：

```java
public void setDeletedAt(Instant deletedAt) {
    this.deletedAt = deletedAt;
}
```

2. 给 `PolicyRepository` 增加过滤已删除记录的派生查询：

```java
package com.example.policyadmin.repo;

import com.example.policyadmin.domain.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PolicyRepository extends JpaRepository<Policy, Long> {

    List<Policy> findByTenantId(String tenantId);

    List<Policy> findByTenantIdAndDeletedAtIsNull(String tenantId);
}
```

3. 将 `PolicyAdminService.java` 替换为下面的完整实现（注入 `AuditEntryRepository`，审计动作与现有测试契约一致，使用 `"DELETE"`）：

```java
package com.example.policyadmin.service;

import com.example.policyadmin.domain.AuditEntry;
import com.example.policyadmin.domain.Policy;
import com.example.policyadmin.repo.AuditEntryRepository;
import com.example.policyadmin.repo.PolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class PolicyAdminService {

    private final PolicyRepository policyRepo;
    private final AuditEntryRepository auditRepo;

    public PolicyAdminService(PolicyRepository policyRepo, AuditEntryRepository auditRepo) {
        this.policyRepo = policyRepo;
        this.auditRepo = auditRepo;
    }

    @Transactional
    public void deletePolicy(Long id, String actor) {
        Policy policy = policyRepo.findById(id).orElseThrow();
        if (policy.getDeletedAt() != null) {
            return;                                   // 已删，幂等返回，不重复写审计
        }
        policy.setDeletedAt(Instant.now());
        auditRepo.save(new AuditEntry(id, "DELETE", actor));
    }

    @Transactional(readOnly = true)
    public List<Policy> list(String tenantId) {
        return policyRepo.findByTenantIdAndDeletedAtIsNull(tenantId);
    }
}
```

**补测试**

- 删除后列表不返回；按 id 查仍可看到记录且 `deletedAt` 非空（现有测试已覆盖）。
- 审计表恰好多一条，`action == "DELETE"`、`actor == "alice"`、`policyId` 正确，时间非空（现有测试覆盖主要字段）。
- 新回归：同一个 policy 删除两次，第二次幂等返回，审计仍只有一条。
- 其他租户的未删除记录不受影响；不存在 id 的处理策略应明确并补测试（当前参考实现 `orElseThrow` 抛 `NoSuchElementException`）。
- 恢复（restore）、报表统一过滤、旧数据迁移默认 NULL 属于后续生产扩展，当前最小实现尚未提供这些接口，不应写成已通过的测试。

> **→** 根因是物理删除且没有审计。修法是在 `Policy` 加 `deletedAt` 写入口、在仓储加 `findByTenantIdAndDeletedAtIsNull`，删除时写入 `deletedAt` 并在同一事务保存 `AuditEntry(id, "DELETE", actor)`；列表按未删除过滤，重复删除判断已删后直接返回。
>
> **EN｜** The delete is physical and leaves no trail. I add a `deletedAt` setter to `Policy` and a `findByTenantIdAndDeletedAtIsNull` repository method, mark the row deleted, and save `AuditEntry(id, "DELETE", actor)` in the same transaction; `list` filters deleted rows, and a repeat delete returns idempotently after checking `deletedAt`.

**口述（60 秒）**

> **中**：测试要求删除后记录还在且审计有一条；根因是物理删除、没有审计。修法是写 deletedAt 软删除、同事务写 AuditEntry、列表按 deletedAt is null 过滤，重复删除先判断。
>
> **EN**：The test expects the row to survive with one audit entry — the delete is physical. I soft-delete via deletedAt, write an AuditEntry in the same transaction, filter list by deletedAt is null, and check for a repeat delete first.

### R9 · 课程先修 / 拓扑排序

**English ticket:** Given course count n and prerequisite pairs `{a, b}` meaning b must be completed before a, determine whether all courses can be finished. Return false when the prerequisite graph contains a cycle.

课程先修关系是一张有向图；“能不能修完”等价于“图里有没有环”。

**开场问法（English）**

> “Given n courses and prerequisite pairs, tell me whether the plan is feasible. What is the catch?”
>
> **→** 本质是拓扑排序 + 环检测。DFS 用三色标记（未访问/访问中/已完成），遇到“访问中”的节点就是回边，即环；或者用 Kahn 算法，看是否能消掉全部入度。
>
> **EN｜** It is topological sort with cycle detection. A three-colour DFS flags a back edge to a node still on the stack; Kahn's algorithm checks that every indegree reaches zero.

**现有代码（节选）**

**R9Before.java**

```java
package com.example.courses;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Decides whether all courses can be completed without violating prerequisites.
 * A cycle in the prerequisite graph makes the plan impossible.
 */
public class CoursePlanner {

    public boolean canFinish(int courses, int[][] prerequisites) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < courses; i++) {
            graph.put(i, new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            graph.get(pair[1]).add(pair[0]);
        }

        boolean[] visited = new boolean[courses];
        for (int course = 0; course < courses; course++) {
            walk(course, graph, visited);
        }
        return true;
    }

    private void walk(int course, Map<Integer, List<Integer>> graph, boolean[] visited) {
        if (visited[course]) {
            return;
        }
        visited[course] = true;
        for (int next : graph.get(course)) {
            walk(next, graph, visited);
        }
    }
}
```

**问题**

- 只用一个 `visited` 布尔数组，无法区分“正在访问”和“已经访问完”，遇到环也当成普通路径。
- `canFinish` 无条件返回 `true`，环永远检测不出来。

**最小修改**

**R9After.java**

```java
package com.example.courses;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class CoursePlanner {

    public boolean canFinish(int courses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < courses; i++) graph.add(new ArrayList<>());
        int[] indegree = new int[courses];
        for (int[] pair : prerequisites) {
            if (pair[0] < 0 || pair[0] >= courses || pair[1] < 0 || pair[1] >= courses)
                throw new IllegalArgumentException("course out of range");
            graph.get(pair[1]).add(pair[0]);
            indegree[pair[0]]++;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < courses; i++) {
            if (indegree[i] == 0) queue.add(i);
        }

        int done = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            done++;
            for (int next : graph.get(course)) {
                if (--indegree[next] == 0) queue.add(next);
            }
        }
        return done == courses;
    }
}
```

**补测试**

- 无环先修图返回 `true`（如 1←0、2←0、3←1）。
- 双节点环 0↔1 返回 `false`；自环 0←0 返回 `false`。
- 空先修、单课程返回 `true`。

**答案（中文 / English）**
根因是只做遍历、没有区分“在栈上”和“已完成”，环被当成正常路径。修法用 Kahn 算法：统计入度，入度为 0 的课入队，每弹出一个把后继入度减 1，最后看完成数是否等于总数。
The traversal does not distinguish a node on the current stack from a finished one, so a cycle looks like a normal path. I switch to Kahn's algorithm: indegrees, a queue of zero-indegree courses, decrement successors as they are consumed, and check that every course was completed.

**口述（60 秒）**

> **中**：有环的测试期望 false 却得到 true；根因是只记 visited、没有区分在栈上。修法是用 Kahn 算法统计入度、队列消元，最后看完成数是否等于课程数。
>
> **EN**：A cyclic plan returns true but should return false — the traversal does not track nodes on the stack. I switch to Kahn: indegrees, a queue, and check that every course is completed.

### R10 · 门禁峰值 / 最大同时在场

**English ticket:** Given unordered badge `IN`/`OUT` events with employee ID and minute of day, return the maximum number of employees simultaneously inside. Events at the same minute are processed `IN` before `OUT`, and OUT must not make occupancy negative. Empty input returns 0.

门禁事件到达顺序不保证，要求算出同一时刻最多有多少人在楼里。

**开场问法（English）**

> “Badge events arrive out of order. What is the peak occupancy, and what edge cases matter?”
>
> **→** 先按分钟排序，同一分钟把 IN 排在 OUT 前（这是约定，不是事实）；扫描时 IN 加一并更新峰值，OUT 减一但不能低于 0。
>
> **EN｜** Sort by minute and process IN before OUT at the same minute (a stated assumption, not a fact); increment on IN and update the peak, decrement on OUT but never below zero.

**现有代码（节选）**

**R10Before.java**

```java
package com.example.occupancy;

import java.util.List;

public class OccupancyAnalyzer {

    public int maxConcurrent(List<BadgeEvent> events) {
        int current = 0;
        int peak = 0;
        for (BadgeEvent event : events) {
            if (event.type() == BadgeEvent.Type.IN) {
                current++;
                peak = Math.max(peak, current);
            } else {
                current--;
            }
        }
        return peak;
    }
}
```

**问题**

- 没有排序，乱序时 OUT 先到会让计数变成负数，峰值失真。
- 同一分钟的 IN/OUT 顺序未定义，结果依赖输入顺序。
- 没有把计数钳在 0 以上，脏数据会污染后续峰值。

**最小修改**

**R10After.java**

```java
package com.example.occupancy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OccupancyAnalyzer {

    public int maxConcurrent(List<BadgeEvent> events) {
        List<BadgeEvent> sorted = new ArrayList<>(events);
        sorted.sort(Comparator.comparingInt(BadgeEvent::minute)
                .thenComparing(e -> e.type() == BadgeEvent.Type.IN ? 0 : 1));

        int current = 0;
        int peak = 0;
        for (BadgeEvent event : sorted) {
            if (event.type() == BadgeEvent.Type.IN) {
                current++;
                peak = Math.max(peak, current);
            } else if (current > 0) {
                current--;
            }
        }
        return peak;
    }
}
```

**补测试**

- 两人同时在楼里 → 峰值 2。
- 乱序（OUT 在 IN 前）→ 峰值 1，不出现负数。
- 同一分钟 IN/OUT → 峰值 1；空列表 → 0。

**答案（中文 / English）**
根因是直接按输入顺序扫描，既没排序也没处理同分钟的先后。修法是按分钟稳定排序、同一分钟 IN 在前，扫描时对 OUT 做下界保护。
It scans input order directly, with no sort and no rule for equal minutes. I sort by minute with IN before OUT, and clamp the running count at zero.

**口述（60 秒）**

> **中**：乱序事件期望峰值 1 却得到 0；根因是没有排序，OUT 先到把计数打成负数。修法是按分钟排序、同分钟 IN 在前，扫描时对 OUT 做下界保护。
>
> **EN**：Out-of-order events give peak 0 instead of 1 — no sort, and OUT runs first. I sort by minute with IN before OUT at the same minute and clamp the count at zero.

### R11 · 文件去重 / 软链接

**English ticket:** `Deduper.findDuplicates(List<FileInfo>)` returns `Map<String,List<String>>` grouping paths by content hash only when bytes are identical. Use size as a cheap pre-filter, do not group same-size files with different content, and skip empty files. For the review discussion, also explain hash-collision fallback and the TOCTOU/lifecycle risks of symlink replacement.

存储层想按文件大小分组，把“同样的文件”替换成指向一份内容的软链接。

**开场问法（English）**

> “We only compare file size before creating a symlink. What can go wrong?”
>
> **→** 同大小不代表同内容，按 size 分组会把不同文件误判为重复，链错会丢数据；应按内容哈希分组，并且“比较”和“建链”之间存在 TOCTOU，源文件可能被改。
>
> **EN｜** Equal size does not mean equal content, so grouping by size merges different files and a wrong link loses data. I group by a content hash, and I note the TOCTOU window between comparing and linking if the file can change.

**现有代码（节选）**

**R11Before.java**

```java
package com.example.files;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Deduper {

    public Map<String, List<String>> findDuplicates(List<FileInfo> files) {
        Map<String, List<String>> bySize = new HashMap<>();
        for (FileInfo file : files) {
            bySize.computeIfAbsent(String.valueOf(file.size()), key -> new ArrayList<>()).add(file.path());
        }
        bySize.values().removeIf(paths -> paths.size() < 2);
        return bySize;
    }
}
```

**问题**

- 只按 `size` 分组，同大小不同内容会被当成重复。
- 比较与建链之间文件可能被修改（TOCTOU）。
- 哈希碰撞概率低但存在，合规场景要保留回退校验。

**最小修改**

**R11After.java**

```java
package com.example.files;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Deduper {

    public Map<String, List<String>> findDuplicates(List<FileInfo> files) {
        // 1) 按 size 粗筛：size 不同的不可能是重复
        Map<Long, List<FileInfo>> bySize = new HashMap<>();
        for (FileInfo file : files) {
            bySize.computeIfAbsent(file.size(), k -> new ArrayList<>()).add(file);
        }

        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (List<FileInfo> sameSize : bySize.values()) {
            if (sameSize.size() < 2) continue;

            // 2) 只对同 size 的文件算哈希
            Map<String, List<FileInfo>> byHash = new HashMap<>();
            for (FileInfo file : sameSize) {
                if (file.size() == 0) continue;   // 3) 空文件跳过：软链接省不了空间
                String key = file.size() + ":" + sha256(file.content());
                byHash.computeIfAbsent(key, k -> new ArrayList<>()).add(file);
            }
            for (Map.Entry<String, List<FileInfo>> hashEntry : byHash.entrySet()) {
                List<FileInfo> candidates = hashEntry.getValue();
                if (candidates.size() < 2) continue;

                // 4) 哈希碰撞兜底：同一 size+hash 下再按真实内容完全相等分组
                Map<String, List<String>> exact = new LinkedHashMap<>();
                for (FileInfo file : candidates) {
                    exact.computeIfAbsent(file.content(), k -> new ArrayList<>()).add(file.path());
                }
                int part = 0;
                for (List<String> paths : exact.values()) {
                    if (paths.size() < 2) continue;
                    String key = hashEntry.getKey() + (part == 0 ? "" : ":" + part);
                    groups.put(key, List.copyOf(paths));
                    part++;
                }
            }
        }
        return groups;
    }

    // 演示用 String；真实文件应流式读取字节再哈希
    private String sha256(String content) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(content.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
```

**补测试**

- 同大小同内容 → 一组两条路径。
- 同大小不同内容 → 空结果（现在红）。
- 空文件、单文件 → 不产生重复组。

**答案（中文 / English）**
根因是用 `size` 当唯一性判断，`size` 只是内容的必要条件。修法分两步：先按 `size` 粗筛，只对同 size 的文件算内容哈希，用 `size:hash` 做 key，并在同一哈希桶内再按真实内容完全相等分组（逐字节校验的兜底）；空文件跳过，因为软链接省不了空间。建链前重新校验源文件，缩小 TOCTOU 窗口。
The root cause is treating size as identity, but size is only necessary, not sufficient. I filter by size first, hash only the same-size candidates, key the bucket by `size:hash`, then confirm exact content equality before grouping. It is effectively a byte-for-byte guard. Empty files are skipped because a symlink saves nothing. I re-check the source before linking to narrow the TOCTOU window.

**口述（60 秒）**

> **中**：同大小不同内容的测试期望空却拿到一组；根因是只按 size 分组。修法是按 (size, 内容哈希) 分组，大文件流式哈希，建链前再校验以缩小 TOCTOU。
>
> **EN**：Same-size files with different content are grouped as duplicates — the key is size only. I group by (size, content hash), hash large files as a stream, and re-check before linking to narrow the TOCTOU window.

## C.2　其他 Breadth 场景题

### EST-3 图片上传的峰值带宽

**场景**：5,000 万日活用户，平均每人每天上传 2 张 3 MB 图片；20% 的上传量集中在晚高峰 1 小时。估算每日入站量、峰值上传带宽，并说明还需要考虑什么。

**Scenario (English)**: Fifty million daily active users each upload an average of two 3 MB images per day; 20% of upload volume is concentrated in the one-hour evening peak. Estimate the daily ingress volume and peak upload bandwidth, and explain what else must be considered.

**60 秒骨架**

- **日量**：5,000 万×2×3 MB=**300 TB/天**。
- **峰值**：60 TB/小时÷3,600≈16.7 GB/s 入站；平均每小时约 3.5 GB/s。这里用十进制字节，未计 TLS/协议头、重试、分片和对象副本，因此要留余量。
- **架构含义**：上传流量不应全穿过应用服务器；客户端拿预签名 URL 直传对象存储，支持分片与断点续传；图片压缩/缩略图/内容审核异步处理，不阻塞上传响应。
- **别漏另一本账**：查看图片的下行/出口流量通常更大，放 CDN；对象存储多副本、跨区备份、缩略图和热存储都会增加成本。
- **取舍**：直传 + CDN 降低源站压力但增加签名、权限、滥用防护和多云/出口成本；是否保留原图需产品确认。

**易错/追问**：“5,000 万×2×3 MB”算成每用户每天 6 GB；忘记峰值小时系数；只估入站不估图片查看出口；压缩会降低带宽但可能影响质量。

**English cue:** Fifty million users times two photos of three megabytes gives three hundred terabytes a day; twenty percent in one hour is about seventeen gigabytes per second ingress, so use direct-to-object-storage uploads and a CDN for viewing.

**复习映射**：S11、S-X7 文件上传、S6 带宽/扩展。

### EST-4 缓存命中率与回源 QPS

**场景**：商品详情峰值 100,000 次/秒，数据库安全承载约 8,000 次/秒读。缓存命中率 95%、90% 或缓存整体不可用时，回源约多少？说明这个估算如何影响方案。

**Scenario (English)**: Product-detail pages peak at 100,000 reads per second, while the database can safely serve about 8,000 read QPS. How much origin traffic reaches the database when the cache hit rate is 95%, 90%, or when the cache is completely unavailable? Explain how this estimate affects the design.

**60 秒骨架**

- **公式**：回源 QPS≈总读 QPS×（1−命中率）。95%→5,000；90%→10,000；0%→100,000。假设未命中通常回源一次；若生成一个页面需要多次查询，每条读还放大。
- **判断**：95% 在数据库余量内；跌到 90% 已超安全阈值；缓存故障时回源约为安全能力的 12.5 倍，不能直接放行。
- **设计**：提高并监控命中率、预热热点、防穿透（参数校验/空值缓存/布隆）；击穿用 singleflight 合并重建；缓存故障时限流/降级非核心、保留本地兜底，保护数据库；读写分开，缓存不提升写能力。
- **取舍**：更长 TTL/更多缓存提高命中率但牺牲新鲜度和内存；更强保护换稳定但用户体验降级。

**易错/追问**：把“未命中一次”当作必然只有一条 DB 查询；忘了缓存故障时流量不是 90% 而是 100% 打库；只加缓存不设计失效/击穿。

**English cue:** Origin QPS is total reads times one minus the hit ratio: five thousand at ninety-five percent, ten thousand at ninety percent, and a hundred thousand if the cache is gone, so I must protect the database during a miss storm.

**复习映射**：S3 缓存、S11、S6。

### EST-5 重试会放大多少流量

**场景**：入口 10,000 次/秒的请求访问一个开始超时的下游，每个请求最多尝试 3 次（含首次）。下游全失败时最坏多少？若客户端、网关、服务各重试 3 次呢？

**Scenario (English)**: Requests arrive at 10,000 per second and call a downstream dependency that is starting to time out. Each request makes at most three attempts, including the first. What is the worst-case downstream request rate if every attempt fails? What if the client, gateway, and service each retry three times?

**60 秒骨架**

- **单层**：最坏 10,000×3=**30,000 次/秒**到下游，是正常的 3 倍；如果成功过就不再重试，真实值取决于失败比例与重试耗时分布。
- **多层乘法**：三层各自重试 3 次，最坏 3³=27 次/原始请求→**270,000 次/秒**。每层超时还可能占着线程/连接，重试同时放大延迟。
- **改法**：只在一层负责重试；仅重试幂等且瞬态的失败，总尝试有上限，指数退避+jitter；熔断打开后快速失败；retry budget 限制重试流量占比；入口限流/排队，调用方设总预算。
- **取舍**：重试提高单次偶发失败成功率，但降低重试或快速失败牺牲尾部成功率，换系统整体可用；非幂等写必须先有幂等键。

**易错/追问**：把“尝试 3 次”说成“重试 3 次”算成 4 倍；忘记多层乘法；认为加 jitter 能减少总重试量——它主要打散时间峰值。

**English cue:** Three total attempts can triple downstream traffic, and retries at three layers multiply to twenty-seven times; retry only transient idempotent failures at one layer, with backoff, jitter and a circuit breaker.

**复习映射**：S10 容错、S7 限流、R7/V3/V6。

---

### REV-4 按月份范围分片，热点全在最新分片

**场景**：事件表按时间范围分片，每个月一片；95% 的查询是最近 7 天，所有写入都进入当前月分片。运行一年后出现什么问题？如何设计分片键？

**Scenario (English)**: The events table is range-sharded by time, with one shard per month. 95% of queries cover the last seven days, and all writes go to the current month's shard. What problems appear after a year of operation, and how would you design the shard key?

**60 秒骨架**

- **缺陷**：范围分片只按时间切片，最新月分片同时承担几乎所有写入和热查询，旧分片几乎闲置；单月容量/写入仍到顶；跨月查询还要归并。
- **改法**：把时间作为分片内分区/索引维度，而不是唯一物理分片键；按高基数 `tenant_id` 或 `event_id` 哈希打散写入，每个分片内按 `created_at` 分区/索引；近期热数据可单独放高性能存储或预聚合；旧数据归档压缩。
- **取舍**：按哈希写均衡，但纯时间范围查询可能 fan-out 到多片；按租户能优化租户内范围查询但大租户仍热点，需要子分片/独立分区。范围分片利于按时间归档但不均衡。

**English cue:** Sharding only by month sends almost every write and recent query to the newest shard; hash by a high-cardinality key and keep time as an in-shard partition or index, accepting more fan-out for time-range queries.

**复习映射**：S6、S-X4、S11。

### REV-5 商品页串行调用二十个下游

**场景**：商品详情接口在请求线程里依次调用 20 个下游：库存、价格、推荐、评论、广告……每个 P99 200 ms，没有缓存，只有部分调用设置超时，任何非核心字段失败整个页面报错。请审查。

**Scenario (English)**: The product-detail API calls 20 downstream dependencies sequentially on the request thread: inventory, pricing, recommendations, reviews, ads, and so on. Each has a P99 of 200 ms; there is no cache; only some calls have timeouts; and failure of any noncritical field makes the entire page fail. Review this design.

**60 秒骨架**

- **缺陷**：串行延迟累加，P99 可到数秒；线程/连接长时间占用，下游慢会级联耗尽入口资源；所有字段同一可用性等级，非核心推荐拖垮核心商品页；总流量放大 20 倍，重试更糟。
- **改法**：按用户价值分级，价格/库存/支付等关键数据同步且有严格超时与一致性；推荐/广告等可异步、缓存或省略；独立无依赖调用可用有界并发或 `CompletableFuture` 聚合，但不为每请求建无界线程；缓存读模型/边缘聚合；为每个下游设超时、熔断、降级默认值，整体总延迟预算。
- **取舍**：并行降低延时的墙钟时间但下游压力不变，尾延迟取决于最慢必需调用；缓存/聚合提高性能但可能陈旧、增加失效复杂度。非核心降级换核心可用性。

**English cue:** Sequential fan-out adds latency and couples the page to twenty dependencies; classify critical versus optional data, bound timeouts and concurrency, cache or aggregate reads, and degrade noncritical sections.

**复习映射**：S10 容错、S3 缓存、S4 异步、S-X1/S-X6。

### REV-6 用一把全局锁防超卖

**场景**：秒杀扣库存服务在每个实例里用一把 `synchronized` 全局锁包住“查库存、校验、扣减、写订单”，并调用支付网关。团队认为这样就不会超卖。请审查正确性、吞吐和可用性。

**Scenario (English)**: A flash-sale inventory service uses one `synchronized` global lock per instance around "check stock, validate, decrement, and write the order," and calls the payment gateway while holding it. The team believes this prevents overselling. Review its correctness, throughput, and availability.

**60 秒骨架**

- **缺陷**：锁粒度太大，同一时刻只处理一个请求，吞吐极低；锁内远程调用把网络延迟放进临界区；JVM 本地锁只在单实例有效，多副本仍超卖；持有者崩溃/暂停或锁超时释放仍可能出问题。
- **改法**：正确性落在共享存储的原子条件更新或事务：`UPDATE stock SET qty=qty-? WHERE sku=? AND qty>=?` 检查影响行数，或乐观版本/唯一约束；请求幂等键防重复扣；锁粒度按 SKU/分区；支付等外部调用移出短临界区，用预留/撤销或状态机最终一致。
- **取舍**：单热点 SKU 的同一行写入本身必须串行化，但临界区应尽量短；分布式锁需租约/唯一 owner/fencing token，复杂度高。库存强一致不能只靠缓存计数。

**English cue:** A JVM-wide lock serializes everything, holds across a remote call, and does not coordinate multiple instances; enforce stock decrement with an atomic conditional database update or per-key concurrency control and an idempotent request ID.

**复习映射**：S-X5 并发控制、S5 事务、R5/V4、S-X6 高可用。

### REV-7 在千万行表上做 `LIKE '%keyword%'` 搜索

**场景**：保单全文搜索接口对标题/描述执行 `WHERE title LIKE '%keyword%' OR description LIKE '%keyword%'`，数据千万行，经常超时。有人提议“给两列加索引”或“全量迁到 NoSQL”。如何审查与改进？

**Scenario (English)**: The policy full-text search endpoint runs `WHERE title LIKE '%keyword%' OR description LIKE '%keyword%'` on the title and description columns. The table has tens of millions of rows, and queries often time out. Someone proposes "adding an index to both columns" or "migrating everything to NoSQL." How would you review and improve this?

**60 秒骨架**

- **缺陷**：前导通配符无法有效走 B-tree 普通索引；`OR` 跨列也不利于单索引；扫描/回表随数据增长；加普通索引投入大收益小。迁 NoSQL 不自动解决全文检索，反而丢失事务、关联查询与迁移成本。
- **改法**：保留关系库存交易真相；用数据库全文检索/合适索引（如 PostgreSQL GIN/trigram、MySQL FULLTEXT）或独立搜索引擎；通过 outbox/CDC 异步同步，索引构建/重建与分页排序设计；先限制搜索范围（租户、时间、只搜标题）与热词缓存。
- **取舍**：外部索引查询快、相关性与扩展性更好，但索引有延迟、双写/CDC 一致性和运维成本；必须可重建、可降级回源/旧搜索。

**English cue:** A leading wildcard cannot efficiently use a normal B-tree index, and moving everything to NoSQL does not give full-text search for free; keep the relational source of truth and add a purpose-built full-text/search index fed asynchronously with a rebuild and fallback plan.

**复习映射**：S2 索引、S4/S5 异步一致性、S-X3 SQL vs NoSQL。

---

### OPS-2 非核心推荐变慢，拖垮核心下单

**场景**：下单接口和推荐接口共用一个 200 线程的 Web 线程池。推荐服务 P99 从 50 ms 涨到 3 s，调用超时设 30 s；现在推荐很慢但下单也开始超时。怎么办？

**Scenario (English)**: The checkout endpoint and the recommendation endpoint share one 200-thread web thread pool. The recommendation service's P99 has risen from 50 ms to 3 s, its call timeout is set to 30 s, and checkout requests are now timing out too. What would you do?

**60 秒骨架**

- **立即止血**：推荐是可选字段，快速关闭/旁路该调用，返回缓存、热门列表或直接省略；若必须调用，把超时收到远小于用户延迟预算（如百毫秒级），熔断打开时走兜底。
- **隔离**：独立线程池/信号量舱壁或独立服务实例，防止非核心占满核心线程；限制并发与入口流量，保护下游不过载。
- **长期**：明确推荐依赖 SLO、容量与降级契约；异步预计算或本地缓存；压测、故障注入验证隔离；核心下单不依赖非核心强一致。
- **取舍**：推荐变旧、个性化下降或字段缺失，换核心交易可用；移除超时调用可能影响业务指标，要与产品确认降级策略。

**English cue:** Isolate the optional recommendation call, shorten its timeout, open the circuit and serve a fallback; never let a noncritical dependency exhaust the threads needed for checkout.

**复习映射**：S10 熔断/隔离/降级、S-X6。

### OPS-3 缓存集群整体不可用

**场景**：Redis 集群因故障重启，商品详情缓存全部丢失；平时命中率 98%，数据库只能承受约 1 万读 QPS，入站峰值 10 万。恢复过程中如何避免把数据库打垮？

**Scenario (English)**: The Redis cluster restarts after a failure and all product-detail cache entries are lost. The normal hit rate is 98%, the database can handle only about 10,000 read QPS, and inbound traffic peaks at 100,000 QPS. How do you avoid crushing the database during recovery?

**60 秒骨架**

- **先保护 DB**：应用层限流/准入降到数据库可承受的 QPS；非核心功能降级，返回本地缓存、静态兜底或稍后重试；对回源做 singleflight，防同一热点 key 重建风暴。
- **预热与恢复**：缓存逐步恢复，按热点预热/副本重建；客户端重试加退避 jitter，不要同时全量回源；监控 DB CPU/连接/慢查询、缓存命中率、错误率，分阶段放量。
- **长期**：缓存多副本/多可用区、TTL jitter、本地缓存兜底，压测“缓存全失”场景，设置容量与回源保护；数据库连接池隔离。
- **取舍**：限流/返回旧数据或降级牺牲部分请求成功与新鲜度，换数据库和整体服务不雪崩；若业务要求强一致，关键读本来就不应依赖可丢缓存。

**English cue:** When the cache is gone, throttle origin traffic to the database's safe capacity, coalesce rebuilds, serve stale or degraded responses, and warm the cache gradually while watching database saturation.

**复习映射**：S3 穿透/击穿/雪崩、S10、S11、EST-4。

### OPS-4 月报查询把交易主库打满

**场景**：业务高峰时，运营在交易主库上跑大范围 `GROUP BY` 月报，主库 CPU 和 IO 接近 100%，下单延迟飙升。怎样立即处置和长期解决？

**Scenario (English)**: During peak hours, an operator runs a large `GROUP BY` monthly report on the primary transactions database. Primary CPU and I/O approach 100%, and checkout latency spikes. What would you do immediately, and how would you solve this long term?

**60 秒骨架**

- **立即**：定位并暂停/终止该重查询（按查询 ID/取消令牌），临时限制报表入口或让报表排队到低峰；检查是否有全表扫描、缺索引或笛卡尔积。让订单主链路优先恢复。
- **短期**：把允许延迟的报表读路由到只读副本/独立只读实例并设超时与资源上限；结果缓存，相同报表不重复全量算；必要时从备份/快照读。
- **长期**：CDC/ETL 到分析库/数仓，预聚合日报，冷热分离，报表队列与配额；监控长事务/慢查询并告警；主库只承担在线交易。
- **取舍**：报表延迟、数据新鲜度可能从实时变分钟/小时级，换来交易稳定；只读副本有复制延迟，报表口径要确认，且不能把无限报表流量原样转给副本。

**English cue:** Stop or defer the heavy analytical query, protect the primary for transactions, serve reports from a replica or warehouse with limits, and precompute aggregates; accept delayed, eventually consistent reporting.

**复习映射**：S2 慢查询/索引、S6 读写副本、S9 可观测性、S-X2。

### OPS-5 一条毒消息堵住整个分区

**场景**：订单事件队列某个分区的消费位点落后数小时。消费者遇到一条格式异常消息就立即重试，永远失败；该分区后面的正常消息都无法处理。如何恢复并防再发？

**Scenario (English)**: A partition of the order-events queue has a consumer lag of several hours. The consumer immediately retries a malformed message forever, so it never succeeds, and no later message in that partition can be processed. How do you recover and prevent this from happening again?

**60 秒骨架**

- **止血**：停止对这条消息的无限即时重试，有限次数后连同原 payload、异常栈、headers、分区/offset 转 DLQ 或重试主题，让分区继续前进；人工修复数据/发布兼容代码后，用受控工具幂等重放。
- **积压**：确认消费者健康后，在分区数上限内扩消费者，批量拉取，把慢外部调用移出消费线程；若是流量突增，临时降级非核心生产/接受延迟，别让重试再放大。
- **长期**：反序列化/校验失败不自动重试；瞬态错误有界退避和重试主题/DLQ 告警及 owner；消费幂等、offset 在业务提交后确认；监控 lag、每分区消费速率、毒消息指标；消息 schema 版本兼容。
- **取舍**：DLQ/暂停让单条异常不阻塞多数，但该消息对应业务延后并需人工；丢弃非关键消息需业务批准，不能静默丢订单。

**English cue:** Bound retries, park the poison message in a DLQ so the partition can advance, scale consumers only up to the partition count, and replay idempotently after a fix.

**复习映射**：S4、S-V4 消费幂等、S10、R7/V3/V6。

---

### ARC-1 写后立刻读，但读到异步副本的旧数据

**场景**：用户修改收货地址，请求写主库成功后跳转详情页；详情页读异步只读副本，复制延迟在 50 ms–2 s 间波动，用户偶尔看到旧地址，甚至继续用旧值提交。怎么解决？

**Scenario (English)**: A user updates their shipping address. The request succeeds on the primary and then redirects to the detail page; the page reads from an asynchronous read replica whose replication lag fluctuates between 50 ms and 2 s. The user occasionally sees the old address and may even submit an update using that stale value. How would you solve this?

**60 秒骨架**

- **先明确**：并非所有读都要强一致；只有刚写完的同一用户、同一关键数据的读己之写需要。
- **方案**：写成功后短时间（覆盖最大复制延迟）把该用户关键读路由主库或“粘”到主库会话；写响应返回数据版本/位点，副本追上才读或未追上回源；关键数据用同步复制/共识换取更强保证但增写延迟、降可用性；客户端直接用写响应更新本地状态仅适合展示，不替代提交时校验。
- **取舍**：回源主库/同步复制提高一致性但增加主库负载和延迟；全局强一致代价更大。地址提交仍应在主库校验版本或幂等，不能信陈旧缓存。

**English cue:** For read-your-writes, route that user's reads to the primary briefly, or wait until the replica reaches a returned version; reserve stronger consistency for critical data instead of making every read synchronous.

**复习映射**：S-X2 读写副本、S6、S5。

### ARC-2 下单请求里要不要同步发短信、更新搜索

**场景**：下单流程需要扣款、写订单、发确认短信、更新推荐画像、同步商品销量到搜索索引。团队想把所有步骤放一个同步请求里，全部成功才返回。如何拆分？

**Scenario (English)**: The checkout flow must charge the customer, write the order, send a confirmation SMS, update the recommendation profile, and sync product sales counts to the search index. The team wants to put all of these steps in one synchronous request and return only if every step succeeds. How would you split it up?

**60 秒骨架**

- **同步关键路径**：校验价格/库存，调用支付/本地事务写订单与 outbox，必须在返回成功前保证强一致或可补偿；外部支付用幂等键与状态查询处理超时不确定。
- **异步副作用**：短信/邮件、画像、搜索索引可最终一致，提交本地事务后由 outbox 可靠发布到消息系统，独立消费者幂等、重试、DLQ；不要“写库成功再直接发消息”造成双写丢失。
- **取舍**：返回更快、故障隔离、削峰，但通知/索引延迟且系统复杂度增加；支付扣款与订单状态仍须状态机、补偿/对账。短信可能重复，消费端按业务键幂等或接受至少一次。

**English cue:** Keep payment and order commit on the critical path, publish noncritical side effects asynchronously through an outbox, and make consumers idempotent; trade immediate consistency of notifications for latency and resilience.

**复习映射**：S4、S5、S-V1、S-V4、S10。

### ARC-3 主库写入到 70% 了，要不要立刻分片

**场景**：订单库写入压力持续增长，主库 CPU 70%，团队提议马上按用户 ID 分 16 片。你会如何决定？读副本和缓存能解决吗？

**Scenario (English)**: Write load on the orders database keeps growing, and primary CPU is at 70%. The team proposes immediately sharding into 16 shards by user ID. How would you decide? Can read replicas and caching solve this?

**60 秒骨架**

- **先诊断与低成本优化**：慢查询/缺索引、长事务/大事务、N+1、锁竞争、过度同步副作用；批量化、连接池、归档冷数据、异步写；读副本和缓存只分担读，不能提高主库写吞吐。
- **量化余量**：看峰值写 QPS、IO、锁、复制延迟和容量趋势；若通过优化/垂直升级能覆盖未来增长，可推迟分片。
- **何时分**：写吞吐、存储或单主恢复时间/备份窗口确实到单机上限，且业务接受跨分片；选高基数、写入均匀、查询常带的分片键，预分片、双写回填校验灰度，设计跨片查询/全局 ID/事务与再平衡。
- **取舍**：分片换写扩展与成本/复杂度/运维风险；读优化便宜但不解决写瓶颈。

**English cue:** Scale reads with replicas and caches, but only sharding adds write capacity; first remove waste and quantify headroom, then shard when a single primary's write path or storage truly hits its limit.

**复习映射**：S6、S11、REV-4、EST-4。

### ARC-4 余额读很多，能不能加 1 秒缓存

**场景**：钱包可用余额读多写少。团队提议 Redis 缓存余额 TTL 1 秒，“写时更新数据库再删缓存”，扣款前读缓存判断余额。是否可行？

**Scenario (English)**: Wallet available balances are read-heavy and write-light. The team proposes caching balances in Redis with a 1-second TTL, updating the database and then deleting the cache on writes, and checking the balance from the cache before each debit. Is this acceptable?

**60 秒骨架**

- **结论**：余额是否允许超额是正确性/资金安全问题，不能把可短暂陈旧的缓存当作扣款真相；TTL 内并发扣款或删缓存失败/主从切换可导致超扣、透支或错账。
- **方案**：以关系库/账本为准，事务内原子条件扣减（`balance >= amount`）或按账户串行化/乐观版本；幂等键防重复；append-only 流水与余额同事务，审计可对账；缓存只用于非决策展示，且带版本/可短期陈旧提示，或直接读主/受控副本。
- **取舍**：牺牲决策读的缓存延迟与扩展性，换资金正确性；高并发热账户可用分区/队列/批处理/内存账本+持久化复制，但必须定义线性化与容错边界，不能简单 TTL。

**English cue:** Do not use a short-TTL cache as the source of truth for a spend decision; enforce balance invariants in an ACID transaction with an idempotent ledger, and cache only display data with explicit staleness.

**复习映射**：S3、S5、S-X5、F1/V4 幂等与临界区。

### ARC-5 八人团队要不要一开始拆微服务

**场景**：8 人团队开发保险保单管理后台，模块有客户、保单、计价、理赔、通知。顾问建议每个模块一个微服务、独立数据库，因为“大公司都这样”。如何取舍？

**Scenario (English)**: An eight-person team builds an insurance policy administration back end with modules for customers, policies, pricing, claims, and notifications. A consultant recommends one microservice with its own database per module because "that is what large companies do." How would you evaluate the trade-off?

**60 秒骨架**

- **先看驱动力**：独立扩缩容、发布节奏/团队自治、故障隔离是否真实且紧迫；8 人团队通常优先交付速度与一致性。
- **建议**：模块化单体，清晰模块边界/接口/数据所有权，一个事务和部署简单；通知等天然异步或第三方集成可先拆；当某模块有独立容量/合规/团队边界或发布瓶颈时再按 strangler/防腐层渐进拆分。
- **微服务代价**：网络部分失败、分布式事务/outbox/saga、服务发现、链路追踪、版本兼容、部署运维和跨团队沟通成本；服务拆了不等于自动可扩展。
- **取舍**：单体耦合/整体部署风险 vs 分布式复杂度；用模块边界与自动化测试保留演进空间，基于指标而非跟风。

**English cue:** Start with a modular monolith when team size and scaling needs do not justify distribution; extract services around real ownership, scaling or release boundaries, because microservices trade local coupling for network and operational complexity.

**复习映射**：S5、S4、S12、S6；系统设计通用 tradeoff。

### ARC-6 同步接口要跑几分钟的报表

**场景**：合作伙伴调用 `POST /reports` 生成年度对账文件，需要 5 分钟。目前请求一直挂 HTTP 连接。业务希望可靠拿到结果并支持重试。如何调整 API？

**Scenario (English)**: A partner calls `POST /reports` to generate an annual reconciliation file, which takes five minutes. Currently the request keeps the HTTP connection open the whole time. The business wants a reliable way to obtain the result and support retries. How would you change the API?

**60 秒骨架**

- **改异步任务 API**：校验参数和鉴权后持久化 job（queued），快速返回 `202 Accepted` + `jobId` + 状态查询地址；后台 worker 消费队列生成，状态机 queued/running/succeeded/failed，结果放对象存储。
- **获取结果**：客户端轮询 `GET /reports/{jobId}`（给 Retry-After/退避），或提供签名 webhook 回调；成功后返回短期签名下载链接；大文件直传/分块。
- **可靠性**：`POST` 带幂等键防重复提交；任务租约/超时可重试，消费者幂等，失败有限重试/DLQ，可取消；权限控制结果访问；超时/进度可观测。
- **取舍**：用户/伙伴不再等同步响应、连接线程不浪费、可削峰，但结果是最终可用，增加任务存储、队列、轮询/回调与 API 状态复杂度；简单短任务不必异步。

**English cue:** Return 202 with a durable job ID, process asynchronously with idempotent workers, expose status polling or webhooks and a signed result URL; trade immediate response for resource efficiency and reliability.

**复习映射**：S1 API 设计、S4 异步、S-V1 幂等、S-X7/X8。

### ARC-7 滚动发布时重命名字段并改类型

**场景**：一张大表要把 `amount` 从 `VARCHAR` 金额改成整数分 `amount_cents`，并最终删旧列；发布期间新旧实例同时在线，不能停机也不能丢数据。怎么迁移？

**Scenario (English)**: A large table must change `amount` from a `VARCHAR` monetary amount to integer cents in `amount_cents`, and eventually drop the old column. During the deployment, old and new instances run side by side; there can be no downtime and no data loss. How would you migrate the column?

**60 秒骨架**

- **Expand**：先加可空新列/新字段，旧代码仍工作；应用升级为双写并回读校验（新旧语义映射，如字符串"10.50"↔1050 分），灰度确保新代码全量但旧列继续写。
- **Migrate**：按主键/时间分批回填，限速、可重入、记录进度，处理并发更新/补偿差异，校验行数、checksum、抽样和业务对账；大表索引/DDL 用 online/instant 低峰执行盯复制延迟。
- **Switch & contract**：通过开关切读新列并影子比对，观察稳定；保留旧列双写一段时间以便回滚；确认所有旧版本下线、备份/回滚窗口过后再删旧列和移除双写。任何时刻 schema 都兼容两个版本。
- **取舍**：临时存储/双写/回填成本与较长周期，换来零停机、可回滚；回滚要能双读对齐，不能直接删新列数据。若不可逆转换需预先保留原始精度/审计。

**English cue:** Use expand-contract: add the new column, dual-write and backfill in resumable batches, verify and switch reads behind a flag, keep rollback compatibility, and only drop the old column after old code is fully gone.

**复习映射**：S12 发布与迁移、S-V8、S2 online DDL。

---

## C.3　D1/D2 参考材料（D1 Account Ledger 为主线 D4 任务；D2 Room Booking 为选做）

##### 5.4  固定训练法与参考指南

**每次 30 分钟的核心肌肉记忆**

1. **0–4 分钟 · 基线**：只读当前类和 `*BaselineTest`，先运行确认已有行为全绿；说清哪些接口不能破。
2. **4–8 分钟 · 修一个 bug**：用失败断言复现最小输入，找根因，做最小修改；全量跑基线和 Stage 1。
3. **8–16 分钟 · 补一个方法**：先写清输入域、异常、空结果、舍入、复杂度和不可变性，再实现；回归所有已有测试。
4. **16–27 分钟 · 加一个功能**：先列成功路径、重试/冲突/失败路径和写入顺序；再编码并保留旧行为。
5. **27–30 分钟 · 验证与口述**：全量 `mvn test`；口述 diff、边界、取舍、生产化（事务/锁/唯一约束/索引）和还能补的回归测试。

详细参考与常见错误清单见 D4（D1 Account Ledger）与附录 C.3（D2 Room Booking）；D1/D2 验收测试、参考实现、关键 diff 与中英文口述都在对应位置，建议独立做完再看参考源码。

**与现有备考计划的配合**

- 纯内存 D1/D2 练“短时间读陌生多类代码并增量改造”；M2–M3 仍练 20+30 分钟整场节奏，两者互补。
- D1 Account Ledger 是 D4 主线任务，本附录只保留参考材料；D2 Room Booking 为本轮未排的选做。两者都练“短时间读陌生多类代码并增量改造”；原 R/F/V 题不必删，它们分别覆盖服务层数据库查询、框架事务和更大的扩展。
- 语言速问只针对面试所用语言。本仓库以 Java 为参考语言，当前新增内容按 Java 优先；若实际面试用 Python/Go 等，优先把 D1/D2 的思路用目标语言重做，而不是同时背两套语法。

---

##### 5.5  D1/D2 参考实现与复盘指南

> 对应 `problems/d1-account-ledger` 与 `problems/d2-room-booking`。两题均为自编训练题，不是 Karat 官方题或真实面经原文。建议先独立完成并跑绿，再看本指南；参考源码见 D4 与附录 C.3，不要直接复制进起始项目。

###### 1. 为什么补这两个小项目

现有题库中，R1/R2/R3/R8/V1 练 Spring Boot、JPA、H2 服务层；R4–R7、R9–R11、V2–V6 多为一个类或一个接口的定点修复；F1/F2 是纯内存功能扩展。D1、D2 补的是公开面经里常见的另一种节奏：

- 约 150–250 行、多类型协作的小程序，不依赖框架、数据库或网络。
- 既有正常行为测试全绿，另有分阶段验收测试。
- 同一场训练连续完成：**修一个边界 bug → 实现一个缺失查询 → 增加一个有失败原子性或幂等要求的功能**。
- 每阶段都回归旧测试；实现范围小，适合 30 分钟一轮反复练。

| 项目 | 主要考点 | 起始测试 | 完整参考 |
|---|---|---|---|
| D1 Account Ledger | 金额边界、Stream 分组过滤、BigDecimal 舍入、幂等键、失败原子性 | 16 条：基线 6 绿；Stage1 2 红；Stage2 3 红；Stage3 5 红 | AccountLedger.java（参考源码见 D4 本日答案） |
| D2 Room Booking | 半开区间、过滤与比较器、不可变快照、确定性 ID、批量操作原子性 | 18 条：基线 6 绿；Stage1 2 红 1 绿；Stage2、Stage3 全部红 | RoomBookingService.java（参考源码见附录 C.3） |

起始代码位于各项目 `src/main/java`，验收测试位于各自 `src/test/java`，详细题意见项目 README。验证记录：在临时副本把起始 `AccountLedger.java` 或 `RoomBookingService.java` 换成对应参考文件后，D1 为 16/16、D2 为 18/18 全绿；起始项目仅基线测试全绿。

---

---

### D2 Room Booking

**English ticket:** On `RoomBookingService`, complete three work items while preserving existing behavior: (1) fix overlap detection so adjacent half-open intervals `[startMinute, endMinute)` in the same room are allowed in either direction while any real overlap remains a conflict; (2) implement `findAvailableRooms(startMinute, endMinute, minCapacity)`, validating `0 <= startMinute < endMinute <= 1440` and `minCapacity >= 1`, and returning an immutable snapshot of sufficiently large rooms with no overlapping booking, ordered by capacity ascending then room ID naturally; (3) implement `bookSeries(seriesId, roomId, title, firstRange, occurrences, intervalMinutes)` with deterministic IDs `seriesId + "-" + (i + 1)`, validation of occurrence count and interval, `long` arithmetic for the end-of-series bound of minute 1440, room-existence and ID/overlap checks, and all-or-nothing failure behavior. Return the created bookings as an unmodifiable list in occurrence order; invalid or conflicting input must store nothing and reserve no ID.

#### 半开区间

起始谓词把两个右端点也当包含：

```java
// 起始：闭区间思路，端点相接会被误判为相交
return first.startMinute() <= second.endMinute()
        && second.startMinute() <= first.endMinute();

// 修复：[a,b) 与 [c,d) 相交当且仅当 a < d 且 c < b
return first.startMinute() < second.endMinute()
        && second.startMinute() < first.endMinute();
```

设 `first = [540,600)`、`second = [600,660)`：修复前 `540 <= 660` 为真且 `600 <= 600` 为真，错误冲突；修复后第二个条件 `600 < 600` 为假，不冲突。若 `second = [599,660)`，则 `540 < 660` 且 `599 < 600` 都真，真实重叠一分钟仍拒绝。`book` 遍历同房间已有预订，用这个谓词；不同房间不比较。`bookingsFor` 的比较器无需改动。

#### 可用房间查询

参考实现是四步过滤链：

1. 构造 `new TimeRange(startMinute, endMinute)` 复用范围校验；`minCapacity < 1` 抛参数异常。
2. `roomsById.values().stream()`，先按 `capacity >= minCapacity` 过滤，恰好等于保留。
3. 对每个容量满足的房间，用 `bookingsById.values().stream().noneMatch(...)` 检查同房间是否存在 `overlaps(existing, requested)` 的预订。区间真实交集才排除，所以前后相邻都可用。
4. 按 `Comparator.comparingInt(Room::capacity).thenComparing(Room::roomId)` 排序，`toList()` 返回不可变快照。`Stream.toList()` 是 unmodifiable 的，但不要换成 `Collectors.toList()`：后者通常是可变 ArrayList。

注意：若只按 `capacity` 排序，容量相同的房间顺序取决于 `roomsById` 的插入顺序，不稳定；必须有房号 tie-breaker。`noneMatch` 查询的是“是否有冲突”，恰好满足可用性，无需构造区间列表或修改任何状态。

#### 原子周期预订

参考实现把“检查”和“提交”分开：

```java
// 1. 校验文本、非空 firstRange、occurrences >= 1、intervalMinutes >= duration
// 2. 用 long 算出最后一次开始与结束，确保最后一次的 endExclusive <= 1440
// 3. getRoom(roomId) 验证房间存在
// 4. 在局部 planned 中逐个构造候选：检查生成 ID 未占用、与既有预订不重叠
// 5. 只有循环全部通过，才把 planned 一次性放入 bookingsById
```

**时间计算**：`(occurrences - 1) * intervalMinutes` 用 `long` 转型后再乘；先用 `long` 检查最后结束，避免 `int` 乘法溢出把越界结果变成看似合法的值。由于已保证 `intervalMinutes >= duration`，相邻 occurrence 半开区间最多首尾相接，不会互相重叠，所以候选之间无需再做两两冲突检查；只需和开始时已有的预订比较。如果将来允许 interval 小于 duration，就必须同时检测系列内部冲突。

**生成 ID 与冲突**：第 `i` 个从 0 开始，ID `seriesId + "-" + (i + 1)`。任何生成 ID 和已有 `bookingsById` 键重合都抛 `IllegalArgumentException`；因此同一 `seriesId` 重试不是幂等成功，而是整批拒绝。若既有预订占用了某个序号，例如先手工创建 `s-2`，整个 `s` 系列也拒绝，不能跳过该序号或覆盖。不同房间的 ID 仍共用全局命名空间，因为 `bookingsById` 是全局的。

**为什么冲突时没有半批数据？** `ensureNoOverlap` 和重复 ID 检查均发生在 `planned.add` 之前，但真正写入在学习者最容易出错的位置：不要边循环边 `bookingsById.put`。即使冲突发生在第三次，前两次也只存在于局部 `planned`，全局仍只有原来的预订；失败的生成 ID 同样没有写入，故 `series-1-1` 还能被后续单条预订使用。全部检查通过后写入 `planned` 并 `return List.copyOf(planned)`，防御性保证返回列表不可变。

**生产延伸口述**：真实数据库要在事务中对同一房间的重叠时段做冲突控制。串行化隔离、对房间行加锁后检查并插入、带房间/时间范围的排他约束或应用层锁都可以讨论；关键是“查冲突 + 批量插入”在同一事务，唯一约束防 ID 冲突，异常整体回滚。仅先查询再循环插入而无隔离保证，在多实例下会出现幻读/双订。

#### D2 常见错误清单

- 把 `<` 和 `<=` 写混：修完后真实重叠一分钟必须仍被拒绝。
- 按容量升序写反，或忘记容量相同时按 `roomId` 排序。
- `minCapacity` 使用 `>` 导致容量恰好等于阈值被漏掉；没校验 0/负数。
- 把 `Collectors.toList()` 当不可变结果返回，或直接返回内部集合。
- `bookSeries` 边循环边写入，第三个 occurrence 冲突时前两个已落库。
- 用 `int` 算最后一次时间，极端 `occurrences`、`intervalMinutes` 会溢出；应先提升到 `long` 并检查上界。
- 允许 interval 小于 duration 却说各次不重叠；或未规定 `occurrences = 1` 时的 interval 下界，导致实现和测试不一致。

#### D2 60 秒中文口述

> 这里所有时段都是左闭右开。Stage 1 的 bug 是重叠判断两端都用了 `<=`，导致一个预订结束的瞬间不能接下一个；改成 `a.start < b.end && b.start < a.end`，真实交集仍冲突。Stage 2 先校验区间和最小容量，再保留容量足够且同房间没有真实重叠预订的房间，按容量升序、房号升序排序，返回不可变列表。Stage 3 我把时间提升为 `long`，校验次数、间隔至少为一个时长、最后结束不超过 1440；然后只在局部列表规划每次预订，检查确定性生成的 ID 是否重复、房间是否存在、每个时段是否与已有预订冲突。所有检查通过才一次性写入，任何一次失败都不写入、不占 ID。生产环境要用事务和锁或排他约束保证批量写入原子性。

#### D2 60-second English version

> All intervals are half-open. In Stage 1, overlap was tested with `<=` on both ends, so back-to-back bookings were wrongly treated as conflicting. The fix is `a.start < b.end && b.start < a.end`; a real one-minute overlap is still rejected. For Stage 2, I validate the interval and minimum capacity, keep rooms whose capacity is at least the threshold and that have no existing booking overlapping the requested range in that room, then sort by capacity and room ID and return an immutable snapshot. For Stage 3, I widen the arithmetic to `long`, validate the occurrence count, require the interval to be at least one occurrence's duration, and ensure the last occurrence ends by minute 1440. I build a local planned list and check deterministic generated IDs, room existence, and conflicts for every occurrence without writing anything. Only after all checks pass do I commit the whole list. A failure leaves no booking or reserved generated ID. In production, the read-check-insert sequence would need a transaction plus locking or an exclusion constraint.

### 5.5.2  D2 参考源码：`RoomBookingService.java`

以下是已通过全部 18 条验收测试的参考实现。

```java
package com.example.rooms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * In-memory room booking service supporting availability search and
 * recurring bookings.
 */
public final class RoomBookingService {

    private static final Comparator<Booking> BY_START_THEN_ID =
            Comparator.comparingInt((Booking booking) -> booking.timeRange().startMinute())
                    .thenComparing(Booking::bookingId);

    private static final Comparator<Room> BY_CAPACITY_THEN_ID =
            Comparator.comparingInt(Room::capacity).thenComparing(Room::roomId);

    private final Map<String, Room> roomsById = new LinkedHashMap<>();
    private final Map<String, Booking> bookingsById = new LinkedHashMap<>();

    public Room addRoom(Room room) {
        Objects.requireNonNull(room, "room");
        if (roomsById.containsKey(room.roomId())) {
            throw new IllegalArgumentException("Room already exists: " + room.roomId());
        }
        roomsById.put(room.roomId(), room);
        return room;
    }

    public Room getRoom(String roomId) {
        Objects.requireNonNull(roomId, "roomId");
        Room room = roomsById.get(roomId);
        if (room == null) {
            throw new NoSuchElementException("Unknown room: " + roomId);
        }
        return room;
    }

    public Booking book(String bookingId, String roomId, String title, TimeRange timeRange) {
        if (bookingId == null || bookingId.isBlank()) {
            throw new IllegalArgumentException("bookingId is required");
        }
        if (roomId == null || roomId.isBlank()) {
            throw new IllegalArgumentException("roomId is required");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is required");
        }
        Objects.requireNonNull(timeRange, "timeRange");
        if (bookingsById.containsKey(bookingId)) {
            throw new IllegalArgumentException("Booking already exists: " + bookingId);
        }
        getRoom(roomId);
        ensureNoOverlap(roomId, timeRange);
        Booking booking = new Booking(bookingId, roomId, title, timeRange);
        bookingsById.put(bookingId, booking);
        return booking;
    }

    public List<Booking> bookingsFor(String roomId) {
        getRoom(roomId);
        return bookingsById.values().stream()
                .filter(booking -> booking.roomId().equals(roomId))
                .sorted(BY_START_THEN_ID)
                .toList();
    }

    public List<Room> findAvailableRooms(int startMinute, int endMinute, int minCapacity) {
        TimeRange requested = new TimeRange(startMinute, endMinute);
        if (minCapacity < 1) {
            throw new IllegalArgumentException("minCapacity must be at least 1");
        }
        return roomsById.values().stream()
                .filter(room -> room.capacity() >= minCapacity)
                .filter(room -> bookingsById.values().stream()
                        .noneMatch(booking -> booking.roomId().equals(room.roomId())
                                && overlaps(booking.timeRange(), requested)))
                .sorted(BY_CAPACITY_THEN_ID)
                .toList();
    }

    public List<Booking> bookSeries(String seriesId, String roomId, String title,
                                    TimeRange firstRange, int occurrences, int intervalMinutes) {
        if (seriesId == null || seriesId.isBlank()) {
            throw new IllegalArgumentException("seriesId is required");
        }
        if (roomId == null || roomId.isBlank()) {
            throw new IllegalArgumentException("roomId is required");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is required");
        }
        Objects.requireNonNull(firstRange, "firstRange");
        if (occurrences < 1) {
            throw new IllegalArgumentException("occurrences must be at least 1");
        }
        int duration = firstRange.durationMinutes();
        if (intervalMinutes < duration) {
            throw new IllegalArgumentException(
                    "intervalMinutes must be at least the occurrence duration");
        }

        long lastStart = (long) firstRange.startMinute()
                + (long) (occurrences - 1) * intervalMinutes;
        long lastEndExclusive = lastStart + duration;
        if (lastEndExclusive > 1440) {
            throw new IllegalArgumentException("Series extends beyond the end of the day");
        }
        getRoom(roomId);

        // Plan and validate everything first. No booking is inserted until every
        // occurrence has a unique ID and a conflict-free slot.
        List<Booking> planned = new ArrayList<>(occurrences);
        for (int i = 0; i < occurrences; i++) {
            String bookingId = seriesId + "-" + (i + 1);
            if (bookingsById.containsKey(bookingId)) {
                throw new IllegalArgumentException("Booking already exists: " + bookingId);
            }
            int start = firstRange.startMinute() + i * intervalMinutes;
            TimeRange range = new TimeRange(start, start + duration);
            Booking candidate = new Booking(bookingId, roomId, title, range);
            ensureNoOverlap(roomId, range);
            planned.add(candidate);
        }

        for (Booking booking : planned) {
            bookingsById.put(booking.bookingId(), booking);
        }
        return List.copyOf(planned);
    }

    private void ensureNoOverlap(String roomId, TimeRange requested) {
        for (Booking existing : bookingsById.values()) {
            if (existing.roomId().equals(roomId)
                    && overlaps(existing.timeRange(), requested)) {
                throw new IllegalStateException(
                        "Room " + roomId + " is already booked during " + existing.timeRange());
            }
        }
    }

    private static boolean overlaps(TimeRange first, TimeRange second) {
        // [a, b) intersects [c, d) iff a < d and c < b. Touching endpoints are allowed.
        return first.startMinute() < second.endMinute()
                && second.startMinute() < first.endMinute();
    }
}
```

## C.4　补充 Breadth 主题：S-V5 与 S-X1–S-X8

> 这些是未排进主线的通用主题，作为 T3 选做口述补全。

### S-V5 · 分片热点租户


**题目**：按 `tenant_id` 分片后，大租户的数据和流量仍集中在单个分片，怎么处理？

**English:** After sharding by `tenant_id`, a large tenant's data and traffic still concentrate on a single shard. How would you handle this?

**答题要点**

- 先确认瓶颈是写、读、存储还是热点键；读多可先考虑读副本/缓存，但缓存不能解决所有写热点。
- 方案 A：大租户独立库/专属分片，小租户共享资源池。优点是保留租户内事务和聚合，隔离噪声邻居；缺点是要大租户承担专属成本、路由和迁移。
- 方案 B：大租户再按子键（如 `policy_id`/`customer_id`，或按时间/号段）拆到多个分片。写入和存储可扩展，但跨子片查询、事务、分页、全局唯一 ID、对账都更复杂，需要路由表或聚合层；子键选择要避免新热点。
- 用一致性哈希/槽位迁移和数据双写回填做再平衡，监控每租户 QPS、存储与 P99。

> **中**：先定位是读还是写热点。读多先加副本缓存；写和存储热点可为大租户做专属分片，保留本地事务，或按租户内业务键再拆成多个子分片，但这会带来跨片查询、事务和热点键难题。还要有路由、迁移和按租户监控。取舍是隔离与扩展性对复杂度的交换。
>
> **EN**: First identify whether the bottleneck is reads, writes or storage. Read replicas help reads. For write or storage hotspots, isolate the large tenant on dedicated shards to preserve local transactions, or split it by an internal key such as customer or policy ID. Sub-sharding adds cross-shard queries, weaker transactions, global ID issues and a routing layer. I would monitor per-tenant load and plan slot-based rebalancing; the trade-off is scalability versus operational complexity.

### S-X1–S-X8 · 跨专题速问


这 8 题是把已有 S1–S12 知识按常见追问重新组合，**不是 8 个全新的必考领域**。每题 2–3 分钟口述，重点是条件、取舍和一个实际约束。

#### S-X1  负载均衡

**题目**：无状态 API 扩到 4 个实例后怎么分配流量？四层和七层负载均衡差别？会话状态放哪？

**English:** Once a stateless API is scaled to four instances, how do you distribute traffic? What is the difference between Layer 4 and Layer 7 load balancing? Where should session state live?

**要点**：四层看 IP/端口/TCP 连接更快更通用；七层看 HTTP 路径/Header，可按路由分流、终止 TLS。常用轮询、加权、最少连接、一致性哈希；通过健康检查剔除坏实例；LB 自身做主备/多活避免单点。应用无状态，会话用签名 token 或共享存储；粘性会话降低缓存命中问题但造成不均衡。透明代理需考虑真实客户端 IP 与超时。

**口述**：我把无状态 API 放多个实例后面，用七层 LB 按路径转发并健康检查，算法可用最少连接或加权轮询；会话不放本机，用 token 或共享存储。LB 自身也要冗余。取舍是七层更灵活但比四层多解析开销，粘性会话方便却可能不均衡。

**English**：I put stateless API instances behind a load balancer with health checks, using least-connections or weighted routing. Layer 4 is fast and protocol-agnostic; layer 7 understands HTTP for path routing and TLS termination at more CPU cost. Sessions go in signed tokens or shared storage; the balancer itself is replicated. Sticky sessions may improve locality but hurt balance and failover.

**追问**：健康检查失败但实例仍收到连接，可能是什么原因？如何优雅摘流？

#### S-X2  读写副本

**题目**：主库读压力太大怎么办？读写分离能解决写瓶颈吗？主从延迟下用户刚写就读不到怎么办？

**English:** The primary database is under too much read load. What would you do? Can read/write splitting solve a write bottleneck? When replicas lag, how do you let users see data they just wrote?

**要点**：主库接收写，异步复制到一个或多个只读副本，读请求路由到副本；能扩读不能扩写。异步复制有延迟，需监控 lag；对“读到自己刚写”的请求可路由主库、按用户粘主、携带版本/LSN 等待副本追上。副本故障可读降级或摘除；主库切换需处理提升新主、选主与数据丢失窗口；副本多了也会增加主库复制负载。

**口述**：读写分离让主库专注写、副本扩读，但写仍受单主限制且副本有复制延迟。我会按业务选择强读走主或按版本等待副本，监控复制延迟，副本故障先摘除降级；高可用还要有主库故障转移。取舍是读扩展和复杂一致性窗口。

**English**：The primary accepts writes and replicas serve reads; this scales reads but not writes. Replication is asynchronous, so I monitor lag and route read-your-write traffic to the primary or wait by version/LSN. Failed replicas are drained and reads degrade gracefully. Failover needs leader election and a bounded data-loss window. It improves read scalability at the cost of consistency and operational complexity.

**追问**：如果要求强一致读，副本还有用吗？半同步复制怎么影响延迟与持久性？

#### S-X3  SQL vs NoSQL 选型

**题目**：新业务一定用 NoSQL 吗？关系型数据库与 KV/文档/宽列怎么选？

**English:** Must a new application use NoSQL? How do you choose among relational databases and KV, document, or wide-column stores?

**要点**：先问数据关系、访问模式、事务/一致性、查询灵活性、规模与团队运维。关系型擅长强事务、多表关联、约束和临时查询，扩展需副本/分片但成熟。NoSQL 常在已知访问模式、高写入、水平扩展或半结构化数据下有优势，但 joins、跨分片事务、临时查询受限，可能最终一致。不要按品牌选，数据模型和访问模式决定；可以多语言持久化，但要明确主数据源与同步一致性。

**口述**：我不会先按 SQL 或 NoSQL 品牌选，而看关系复杂度、事务一致性、查询模式和规模。需要强事务多表关联用关系库；访问模式稳定、海量写入或弹性扩展可考虑 NoSQL，但要接受查询限制和最终一致。常见是主库仍关系型，特定读路径用其他存储，并明确同步与故障边界。

**English**：I choose from access patterns and correctness needs, not the database label. Relational stores fit multi-row transactions, constraints and flexible queries; NoSQL can fit known access patterns, high write volume and horizontal scale but gives up joins, ad-hoc queries or strong consistency. A polyglot design needs one source of truth and explicit synchronization. The trade-off is flexibility and guarantees versus specialized scale.

**追问**：如果使用缓存或搜索副本，怎样避免变成第二数据源后无法对账？

#### S-X4  分片

**题目**：单库存储或写入到瓶颈时如何分片？分片键怎么选？跨分片查询和扩容怎么办？

**English:** How do you shard when a single database reaches a storage or write bottleneck? How do you choose the shard key, and how do you handle cross-shard queries and resharding?

**要点**：先考虑归档、索引、读写副本是否够；分片解决写/存储扩展。分片键要基数高、分布均匀、覆盖高频查询条件，避免单调时间或低基数导致热点；按用户/租户尤其大租户需评估。哈希分片分布均匀但范围查询要 scatter-gather，范围/目录分片便于范围扫描和迁移；路由表或客户端/SDK路由。跨分片事务、分页排序、聚合、全局 ID、唯一约束更复杂；用槽位/一致性哈希、双写回填验证再切换做再平衡。

**口述**：分片是写和存储扩展的最后手段之一。我选高基数、分布均匀、高频查询都带的键，避免热点；哈希均匀但跨片范围难，范围分片方便扫描但可能倾斜。跨片查询走聚合层，事务尽量限定同一分片或 saga，扩容用槽位迁移双写验证。取舍是扩展性换复杂路由和运维。

**English**：Sharding buys write and storage scale after replicas and archiving are insufficient. I choose a high-cardinality, uniform key used by common queries, avoiding hot or monotonic keys. Hash shards distribute evenly but make range queries fan-out; range or directory shards ease scanning at hotspot risk. Cross-shard joins, transactions, pagination and IDs need explicit design; resharding uses slots and validated backfill. The cost is routing and operational complexity.

**追问**：一个大租户造成热点但不想跨片事务，可能用哪种隔离方案，代价是什么？

#### S-X5  并发控制

**题目**：两个请求同时扣同一账户余额/库存，怎样不超扣？乐观锁和悲观锁怎么选？

**English:** Two requests try to deduct from the same account balance or stock concurrently. How do you prevent overdrawing or overselling? How do you choose between optimistic and pessimistic locking?

**要点**：先找临界区与原子性边界。数据库可用条件更新 `UPDATE ... SET stock=stock-1 WHERE id=? AND stock>0`，检查影响行数，最简洁；唯一约束/幂等键防重复业务。乐观锁用 version/CAS，更新影响行数为0表示冲突，适合冲突少、可重试，冲突高时重试浪费。悲观锁 `SELECT ... FOR UPDATE` 或分布式锁适合冲突高但持锁要短，缩小事务、防死锁；不要只靠应用层先查后改。事务隔离、MVCC、无锁原子类适用单进程。

**口述**：对同一条库存我会优先用带余额条件的原子更新并检查影响行数，唯一约束再加幂等；冲突少用 version 乐观锁，失败重读重试，冲突高或临界区长才用行锁/悲观锁，但事务要短。只先查再改无法防并发超扣。取舍是乐观锁吞吐高但重试多，悲观锁串行但等待和死锁风险高。

**English**：For the same row I prefer an atomic conditional update such as decrement only when stock is positive, checking the affected-row count, plus uniqueness/idempotency. With rare conflicts I use a version/CAS optimistic update and retry after re-reading. With frequent conflicts or a longer critical section I use short database row locks; distributed locks add complexity. Check-then-act alone cannot prevent overselling. Optimistic wins throughput when conflicts are rare; pessimistic serializes but adds waits and deadlock risk.

**追问**：如果必须调用外部支付再扣库存，怎样避免长事务与部分失败？

#### S-X6  高可用

**题目**：如何让后端服务从单台机器故障中恢复？RTO/RPO 是什么？备份存在就够了吗？

**English:** How do you keep the backend service available when a single machine fails? What are RTO and RPO? Is having backups enough?

**要点**：先定业务允许的恢复时间 RTO 和可接受数据丢失 RPO。消除单点：无状态服务多实例、多可用区、负载均衡健康检查；数据库主从/多副本加自动故障转移，设置副本提升与防脑裂；对象存储/消息队列选用多副本托管能力。备份要异地/隔离、防误删、定期**恢复演练**，有备份不等于能恢复。调用方设置超时、有限重试+jitter、熔断、降级、幂等；故障切换要防重试风暴与雪崩。RPO≈0需同步复制/共识代价延迟；异步复制RPO>0。

**口述**：高可用先明确 RTO/RPO，再消除单点：无状态多实例和健康检查、数据库副本与自动选主、跨可用区部署，备份还要定期恢复演练。调用方用超时、幂等重试、熔断降级避免级联雪崩。更强一致和更低 RPO 往往增加延迟和运维成本，需要按业务取舍。

**English**：High availability starts with RTO and RPO targets and removing single points: stateless replicas across zones behind health-checked load balancers, replicated databases with automatic failover, and isolated tested backups. Backups only count if restore drills succeed. Callers need timeouts, bounded idempotent retries with jitter, circuit breakers and graceful degradation to stop retry storms. Low RPO with synchronous replication costs latency; asynchronous replication leaves a small loss window.

**追问**：如何避免主库故障时两个节点都认为自己是主？降级时优先保什么功能？

#### S-X7  文件上传

**题目**：允许用户上传大文件，如何避免占满应用内存和带宽？上传成功前崩溃怎么办？

**English:** How do you let users upload large files without exhausting application memory and bandwidth? How would you handle a crash before the upload completes?

**要点**：常见是客户端先向 API 请求上传凭证，服务端校验身份/大小/类型配额后签发短期、限定 key 与前缀的对象存储预签名 URL；客户端直传对象存储（分片/断点续传），不经过业务服务器大数据流。上传完后调用完成接口，服务端校验对象元数据/校验和/魔数，写元数据事务并标记 PENDING，异步病毒扫描/转码后变可用。未完成/孤儿分片用生命周期规则清理；私有对象下载用短期签名 URL 或鉴权代理；防止任意 key 覆盖已有对象。

**口述**：大文件不应长期穿过应用内存。我让 API 鉴权后签发限时预签 URL，客户端直传对象存储，完成后回调校验大小和校验和并记录元数据，病毒扫描异步做，未完成分片由生命周期清理。下载默认私有短签名。取舍是对象存储一致性和回调幂等需要处理，但应用层带宽与内存可控。

**English**：Large uploads should not stream through application memory. The API authenticates, enforces quotas and issues a short-lived pre-signed URL scoped to an object key; the client uploads directly with multipart/resume. A completion call verifies metadata and checksum, records a pending state, then async scanning promotes it to ready. Lifecycle rules clean orphan parts and downloads use short signed URLs. The trade-off is handling callback idempotency and eventual state for much better scalability and isolation.

**追问**：ETag 能当内容校验和吗？客户端声称图片类型如何防伪装文件？

#### S-X8  Webhook

**题目**：支付平台要把支付成功事件通知商户，如何设计投递、验签、重试与防重放？

**English:** A payment platform must notify merchants of payment-success events. How would you design delivery, signature verification, retries, and replay protection?

**要点**：业务事务写事件到 outbox，提交后由可靠中继异步 HTTP POST 到商户登记的 HTTPS URL，避免在支付事务内直接发网络请求。事件带唯一 ID、类型、版本、时间戳和负载；二选一：用共享密钥对原始负载+时间戳做 HMAC-SHA256，或平台私钥做 RSA/ECDSA/Ed25519 数字签名；接收方用共享密钥或平台公钥验签，并拒绝超时窗口外时间戳和重复事件 ID，防重放。商户应快速返回 2xx（先落库/入队再处理），非 2xx/超时按指数退避重试并设上限/DLQ，至少一次投递要求商户按事件 ID 幂等去重。登记 URL 防 SSRF：仅 HTTPS、限制端口/DNS、禁止内网元数据地址；监控失败率并支持手工重放。

**口述**：Webhook 是至少一次推送。我先在本地事务写 outbox，提交后异步签名 POST，带事件 ID、时间戳和 HMAC-SHA256（或平台私钥数字签名）；接收端验签、限时间窗、按事件 ID 幂等，快速 2xx 后再处理。失败指数退避重试，超限进死信并告警；回调 URL 要防 SSRF。不能因对方超时在支付事务里无限重试，否则拖垮主流程。

**English**：Webhooks are at-least-once pushes. I write events to a transactional outbox and a relay signs each HTTP POST with an HMAC over the payload and timestamp; events carry unique IDs and versions. Receivers verify the signature and freshness window, deduplicate by event ID and return 2xx quickly after durable enqueueing. Failed deliveries retry with exponential backoff and go to a dead-letter queue with alerts; callback URLs are SSRF-hardened. This decouples payment commits from merchant availability and turns delivery into an observable retry problem.

**追问**：商户长时间离线后恢复，重试队列积压怎样限速并避免旧事件覆盖新状态？事件顺序如何定义？

---

# 附录 D　Karat 通用面经补充（选做，非 GCB5 主线）

> 来源：公开 Karat Best Practices 与 Reddit 评论（不同公司、年份、岗位）。**GCB5 Backend 主线仍以岗位说明为准：20 min System Design – Breadth 40% + 30 min Real-World Coding 60%，coding 重点是已有代码库 debugging 与加功能。** 本附录只在主线完成、精力富余，或邀约明确提到 DSA/架构审查时使用，不占 D1–D8 主线时间。

## D.1 可选 DSA：字符串图题与 DP

### Castle / Treasure 字符串图题（思路）

公开报告里出现过：字符串房间、`[source, destination]` 指令、宝藏房间列表；返回同时满足“至少两个其他房间指向它”和“它指向一个宝藏房间”的节点。

- 先澄清：`>=2` 还是 `>2`、重复边是否去重、自环是否算“其他房间”、宝藏是直接指向还是可多跳到达、返回顺序。
- 建 `Map<String, Set<String>> outgoing`、`Map<String, Set<String>> incoming`；去重来源、排除自环；宝藏放入 `HashSet`。
- 扫描房间：`incoming.getOrDefault(room, Set.of()).size() >= 2` 且 `outgoing.getOrDefault(room, Set.of()).stream().anyMatch(treasures::contains)`。
- 平均 `O(V+E)` 时间/空间；若求“多跳能到宝藏”，先反向 BFS 标出可达节点，再做入度过滤。

### DP / 跳跃最小成本（只作热身）

- 公开评论出现过 2D DP；另一类报告是数组 + 成本 + 覆盖范围跳到目标求最小成本。具体规则未知，现场先问：只能向前还是双向？成本在起点、落点、边还是每次跳跃？coverage 是最远格数还是区间？能否负成本？要求恰好到达还是至少到达？
- 前向、成本在落点：`dp[i]` = 到达 i 的最小总成本；从每个可达 `i` 松弛 `j ∈ [i+1, min(target, i+coverage[i])]`，`dp[j] = min(dp[j], dp[i] + cost[j])`。时间最坏 `O(target²)`，空间 `O(target)`。
- 2D 网格最小路径和（只准右/下）：`dp[j] = cost[i][j] + min(dp[j]（上方）, dp[j-1]（左方）)`；时间 `O(mn)`，空间 `O(n)`。
- 若可从任意方向跳或边权可为负，考虑 Dijkstra/最短路，不要硬套前向 DP。

## D.2 CAP、数据库与图片/视频设计

- **CAP**：发生网络分区时在一致性与可用性间取舍；分区容错不是可随意放弃的选项。银行核心账务/支付/余额优先 **CP**（宁可拒绝/排队，不可双扣）；商品浏览/推荐/CDN 可接受 **AP/最终一致**。按数据域选，不是整个银行选一种。
- **数据库按访问模式选**：核心账本/支付/余额用强一致关系库（ACID、约束、事务、审计）；图片/视频本体用对象存储 + CDN；元数据/权限用关系库或合适文档库；热点缓存 Redis（非真相源）；全文搜索用专用索引；转码/病毒扫描等异步任务用队列 + 有界 worker。
- **图片/视频设计骨架**：API 鉴权并签发短时预签名 URL → 客户端直传对象存储（分片/断点续传）→ 完成后校验元数据/checksum → 元数据 DB 状态机 `PENDING→PROCESSING→READY/FAILED` → 队列/有界 worker 做病毒扫描、缩略图/多码率转码 → CDN 分发、私有内容短期签名 URL；数据保留/生命周期、配额、幂等回调、监控与成本。
- **架构找问题清单**：先问一致性与 SLA、峰值读写比、延迟/丢失容忍度；再沿关键路径查：单点/无冗余、无超时/无界重试/无熔断/无舱壁、单库写瓶颈/热分片/全表扫描/大事务、缓存击穿/雪崩/失效顺序、队列无界/重复消费/DLQ、媒体走应用内存/无 CDN、跨库一致性/幂等/旧副本、认证/租户隔离/PII/可观测性。最后按用户影响排优先级并说 tradeoff。

## D.3 公开评论里的限时节奏（仅参考）

- 多个报告是约 20 分钟系统设计 + 30–45 分钟 coding（常见 2 题）；系统设计提前完成通常不会把剩余时间转给 coding。
- 题面在共享编辑器可见时，尽早说“我先自己读题”；用 30–60 秒说清假设、方案、复杂度，然后开始写，不长时间铺垫。
- 优先交付可运行的核心解法并自测 2–3 个边界，再优化；有些报告解释清楚可弥补未写完，有些要求接近完整，不能押某一种。不要依赖 redo。
- 不同环境测试支持不同：有的没有现成测试，需要自己口述/手写测试；有测试时边写边跑。
