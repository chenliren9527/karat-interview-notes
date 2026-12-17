# Backend GCB5 · 面试复习笔记（重构版）

> **BACKEND INTERVIEW · GCB5 · 2026**
>
> 当前目标：Engineering / Backend / **GCB5（Mid-level）**
>
> 20 min System Design – Breadth（40%）+ 30 min Real-World Backend Coding（60%）
>
> 练“读现有代码、debug、在已有代码库上加功能、讲清取舍”。

- **适用场景**：仅 Backend GCB5（Mid-level）
- **内容构成**：S1–S12 广度主题 12 个 · R1–R11 修 bug/补功能案例 11 个 · F1–F2 从正常基线出发的功能扩展练习 2 个
- **参考语言**：Java 示例为主，少量 Python 对照。截图强调 *preferred programming language* 且评估 *language-agnostic*，请使用自己最熟练且被允许的语言
- **版本 / 日期**：v3.4 · 2026 年 12 月

> **当前口径（来自本次截图）**：岗位行为 Engineering / Backend / GCB5（Mid-level）。评估由 20 分钟 System Design – Breadth（40%）和 30 分钟 Real-World Backend Coding（60%）组成。GCB5 的系统设计聚焦**一组相对独立的主题**；编码环节要求在已有代码库上 **debug + 添加功能**，语言无关。本仓库仅覆盖 GCB5，不包含其他岗位级别的内容。
>
> **信息边界**：本资料来自个人备考笔记、旧版整理与当前截图，不是官方题库、评分标准或考试承诺。截图未给出公司/评估供应商、题量或整场总时长；“冲刺范围”、评分观察点、流程红线等属于备考经验或旧笔记说法，以正式邀约、考官和平台说明为准。题目与面经版权归原出题方所有。

---

# 使用说明

- **系统版（GCB5 主线）**
  - 内容：S1–S12 全量 + R1–R11 全量 + F1–F2 功能扩展 + 基础速查 + 可填写自我介绍模板 + 附录截图
  - 适合：还有 1–2 周，想系统准备
- **冲刺版（时间不足时的优先级建议）**
  - 内容：S1–S8 + R1–R4 + F1、F2（时间不足先保 F1）；有富余再补 S9–S12、R5–R11
  - 适合：3–5 天内面试，先保高频
  - 注意：这是复习排序，**不是截图确认的题目范围**

- **第 0 章**
  - 内容：20/30、40/60、常见观察点、备考计划
  - 解决什么：先知道考什么
- **第 1 章 S 类**
  - 内容：System Design Breadth：12 个独立主题 + 4 套 5 分钟模拟
  - 解决什么：40% 的广度题，3–4 分钟一题
- **第 2 章 R 类**
  - 内容：Real-World Coding：5 步流程 + R1–R11 修 bug/补功能案例 + F1–F2 正常基线加功能
  - 解决什么：60% 的读码、调试、加功能
- **第 3 章**
  - 内容：A/B/C 算法题速查 + 复杂度表
  - 解决什么：保温与读码追问，不占主线
- **第 4 章**
  - 内容：可填写的自我介绍/行为面模板、20+30 时间、英文模板、checklist
  - 解决什么：开场与收尾
- **附录**
  - 内容：原始题目截图（仅重构版）
  - 解决什么：核对原始措辞

**考什么**：20 min System Design – Breadth（40%）+ 30 min Real-World Backend Coding（60%）；GCB5 主攻独立主题的广度，编码环节同时练“读代码、debug、加功能、讲取舍”。

**怎么用（按顺序）**

- 第 0 章：确认 GCB5、20/30 与 40/60，区分截图事实和待确认信息，再定每天练什么。
- S 类（第 1 章）：每题记 5 个关键词 + 1 个 tradeoff，能讲 3–4 分钟；不要背长答案。
- R 类（第 2 章）：先遮住“最小修改/参考实现”自己改，再对照 diff；`problems/` 有 11 个先红后绿的修 bug/补功能项目，以及 2 个基线全绿、等你加功能的 F1、F2。**所有 Coding 题的参考答案都已同步在本章对应小节**：R1–R11 见 §2.6–§2.16，含根因、修复代码/代码片段、测试建议与中英文口述；F1–F2 见 §2.19–§2.20，含完整参考方法、完整验收测试文件与中英文口述。
- 第 3 章：算法每天 20 分钟保温，不刷 hard DP。
- 第 4 章：用真实经历填写自我介绍与 STAR 模板、补测试、出声演练。

**结构**：0 考试形式与口径 · 1 S 类 12 题 · 2 R 类 11 例 + F1–F2 功能扩展 · 3 算法速查 · 4 实战与行为面 · 附录截图。

注：非官方资料，仅供个人备考；正文代码为节选，完整可运行版本见 `problems/`。R1–R11 与 F1–F2 是据此整理的练习，不代表正式考试原题。

---

# 第 0 章  先看考试形式

当前截图确认了岗位行 **Engineering / Backend / GCB5（Mid-level）**，以及两个环节的时长和权重：20 分钟 System Design – Breadth（40%）、30 分钟 Real-World Backend Coding（60%）。先把它拆开，再决定每天练什么。

## 0.1  20 + 30 的结构

*清单 0-1  Backend 评估结构*

- **System Design – Breadth**
  - 时长：20 min
  - 权重：40%
  - 截图口径：GCB5（Mid-level）评估**一组相对独立的系统设计主题**
  - 常见练习主题：API、DB、缓存、队列、限流、安全、可观测性……（具体题目以现场为准）
  - 你的动作：3–4 分钟一题：澄清 → 结构 → 瓶颈 → tradeoff
- **Real-World Backend Coding**
  - 时长：30 min
  - 权重：60%
  - 截图口径：在已有代码库上 **debug + 添加功能**，语言无关
  - 你的动作：读码 → 复现 → 最小修改 → 回归
  - 练习时建议补回归测试来验证改动，但“单独按测试计分”不是截图确认的信息

- **算法作为保温，不占主线**：截图只列出系统设计和实作编码两部分，没有提到单独算法轮；真实代码仍可能用到 HashMap、滑窗、堆、二分、BFS 等。
- System Design 是 **breadth**，不是 45 分钟完整架构；每题说清 3–4 分钟就够。
- Real-World Coding 的重点不是“写出最优解”，而是**在别人的代码上安全地改**。
- 语言不限（*language-agnostic*），用 *preferred programming language*；只有 Java 是你最熟练的语言时才主用 Java，否则不要为了这份笔记临时换语言。

## 0.2  常见观察点与时间分配（备考建议）

> 以下评分观察点和时间切分是训练建议，不是当前截图给出的官方评分表。

*清单 0-2  常见观察点与动作*

- **问题理解**
  - 面试官在看什么：有没有澄清输入输出、规模、边界
  - 练习动作：开口先复述 + 问 1–2 个关键问题
- **结构与取舍**
  - 面试官在看什么：有没有 API/数据模型/瓶颈/tradeoff
  - 练习动作：每题固定四段式
- **代码能力**
  - 面试官在看什么：能不能读陌生代码、最小修改、补测试
  - 练习动作：先跑测试，再改；改完加回归
- **沟通**
  - 面试官在看什么：有没有边做边说、卡住时求助
  - 练习动作：每 2–3 分钟同步一次思路
- **工程判断**
  - 面试官在看什么：边界、权限、幂等、监控、迁移
  - 练习动作：主动提 1–2 个工程细节

> **30 分钟 Real-World Coding 的时间分配**
>
> 3–5 min：读 README/入口/测试，跑一遍测试。
>
> 5 min：复现 bug 或确认 feature 的验收标准。
>
> 10–15 min：最小修改/加功能。
>
> 5 min：补测试 + 回归。
>
> 2–3 min：口述改动、边界、tradeoff。

## 0.3  备考计划

*清单 0-3  按剩余时间选择路线*

- **14 天**
  - 路线：GCB5 系统版
  - 每天做什么：S1–S12 每天 2 题 + R1–R11 每天 1 例 + 完成 F1、F2 功能扩展 + 30 分钟算法保温
- **7 天**
  - 路线：GCB5 压缩版
  - 每天做什么：S1–S8 每天 2 题 + R1–R4 每天 1 例 + F1、F2 至少各限时完成 1 遍 + 2 次模拟
- **3 天**
  - 路线：冲刺版
  - 每天做什么：S1–S8 速记 + R1–R4 手写 + F1、F2 口述设计并各实现核心规则 + 用真实经历演练自我介绍 + 1 次模拟

> 上表的取舍只是按剩余时间排优先级；当前截图并未限定只考 S1–S8 或 R1–R4。

## 0.4  内容索引

S = System Design，R = Real-World Coding，F = 自编功能扩展；A/B/C 是原有算法题，已降为第 3 章速查。R1–R11、F1、F2 都是练习，不是官方公布的原题。

*清单 0-4  v3.1 内容索引*

- **S1** — 题目：API design & idempotency · 类型：设计 · 核心考点：REST、分页、幂等键、错误模型 · 小节：1.2
- **S2** — 题目：DB schema & index · 类型：设计 · 核心考点：复合索引、N+1、EXPLAIN · 小节：1.3
- **S3** — 题目：Caching · 类型：设计 · 核心考点：cache-aside、失效、穿透/雪崩 · 小节：1.4
- **S4** — 题目：Async & messaging · 类型：设计 · 核心考点：至少一次、顺序、DLQ、积压 · 小节：1.5
- **S5** — 题目：Transactions & consistency · 类型：设计 · 核心考点：outbox、saga、对账 · 小节：1.6
- **S6** — 题目：Scaling & sharding · 类型：设计 · 核心考点：分片键、读副本、热点 · 小节：1.7
- **S7** — 题目：Rate limiting · 类型：设计 · 核心考点：令牌桶、分布式限流、429 · 小节：1.8
- **S8** — 题目：Auth & security · 类型：设计 · 核心考点：JWT/session、RBAC、PII · 小节：1.9
- **S9** — 题目：Observability · 类型：设计 · 核心考点：日志/指标/trace、SLO · 小节：1.10
- **S10** — 题目：Resilience · 类型：设计 · 核心考点：timeout、retry、熔断、降级 · 小节：1.11
- **S11** — 题目：Capacity estimation · 类型：设计 · 核心考点：QPS、存储、延迟预算 · 小节：1.12
- **S12** — 题目：Deployment & migration · 类型：设计 · 核心考点：蓝绿/金丝雀、expand-contract · 小节：1.13
- **R1** — 题目：重复扣款 / 幂等 · 类型：编码 · **修 bug（幂等）** · 核心考点：唯一键、重试、并发 · 小节：2.6
- **R2** — 题目：交易 API：均值 · 类型：编码 · **修 bug（聚合范围）** · 核心考点：聚合、边界 · 小节：2.7
- **R3** — 题目：N+1 / 索引 · 类型：编码 · **修 bug（查询性能）** · 核心考点：批量查询、EXPLAIN · 小节：2.8
- **R4** — 题目：刷卡跨午夜 · 类型：编码 · **修 bug（时间边界）** · 核心考点：时间窗口、时区、取模 · 小节：2.9
- **R5** — 题目：进出记录器并发 · 类型：编码 · **修 bug（并发）** · 核心考点：check-then-act、原子性 · 小节：2.10
- **R6** — 题目：城市补全缓存失效 · 类型：编码 · **修 bug（缓存一致性）** · 核心考点：TTL、主动失效、击穿 · 小节：2.11
- **R7** — 题目：下游重试 / 熔断 · 类型：编码 · **修 bug（重试分类）** · 核心考点：backoff、jitter、幂等 · 小节：2.12
- **R8** — 题目：审计日志 / 软删除 · 类型：编码 · **功能补齐（软删除 + 审计）** · 核心考点：兼容、迁移、查询过滤 · 小节：2.13
- **R9** — 题目：课程先修 / 拓扑排序（Course prerequisites） · 类型：编码 · **修 bug（环检测）** · 核心考点：拓扑排序、环检测、边界 · 小节：2.14
- **R10** — 题目：门禁峰值 / 最大同时在场（Peak occupancy） · 类型：编码 · **修 bug（排序/边界）** · 核心考点：排序、同分钟顺序、边界 · 小节：2.15
- **R11** — 题目：文件去重 / 软链接（File dedup / symlink） · 类型：编码 · **修 bug（误判/哈希）** · 核心考点：内容哈希、误判、TOCTOU · 小节：2.16
- **F1** — 题目：支付账本部分退款（Payment refunds） · 类型：**功能扩展（自编，基线全绿）** · 核心考点：兼容旧接口、幂等、金额边界 · 目录 `problems/f1-payment-refunds/` · 小节：2.19
- **F2** — 题目：商品目录过滤与键集分页（Catalog filtered search） · 类型：**功能扩展（自编，基线全绿）** · 核心考点：API 过滤语义、稳定排序、游标边界、参数校验 · 目录 `problems/f2-catalog-search/` · 小节：2.20

---

## 0.5  补充流程、纪律与红线（待正式邀约确认）

以下来自旧笔记或通用面试经验，**当前截图不能证实**，不是本仓库发布的官方规则；请以正式邀约、考官和评估平台的通知为准。

- **可能的观察偏好（经验）**：做 2/3 但讲清思路 > 做完 3/3 但沉默；先解释再编码、边写边说、主动说复杂度。
- **纪律建议（待确认）**：不搜答案、不分屏、不让他人协助；操作前先告知（打开代码/运行/切窗口前说一句）。
- **工具边界（待确认）**：能否询问考官、查官方文档/语法参考，以及是否允许 AI 辅助，均以邀约和当场规则为准；若禁止搜题或使用 AI，必须遵守。
- **时间轴（旧笔记，待确认）**：预约 → 48h 前确认 → 24h 改期截止 → 当天 60 min（50 正式 + 10 缓冲）。当前截图只写评估环节 20 + 30 分钟，整场总时长和缓冲未说明。

# 第 1 章  S 类 · System Design Breadth（20 min / 40%）

System Design 是 breadth：当前截图只说明 GCB5 会问**一组相对独立的主题**，没有规定题数。备考时可按 3–4 分钟一题演练；若确实有多题，不要把它答成 45 分钟完整架构。每题讲清“澄清 → 结构 → 瓶颈 → tradeoff”即可。

## 1.1  3 分钟答题框架

*清单 1-1  System Design 3 分钟结构*

- **0–20s**
  - 段落：Clarify
  - 你要说什么：规模、读写比、一致性、延迟、谁在用
- **20–80s**
  - 段落：API / data
  - 你要说什么：2–3 个端点、表/索引、关键字段
- **80–140s**
  - 段落：Architecture
  - 你要说什么：服务、DB、缓存、队列、外部依赖
- **140–170s**
  - 段落：Deep dive
  - 你要说什么：一个瓶颈/失败点，讲取舍
- **170–180s**
  - 段落：Close
  - 你要说什么：我会先验证什么、下一步是什么

- **先问再做**：规模、读写比、一致性、延迟预算；不要一上来画架构图。
- **breadth 题只深挖一个点**：例如缓存一致性、幂等、分片键，不要每个都铺开。
- **每题留一句 tradeoff**：多用了什么、换来了什么、最坏情况是什么。
- **不会的题**：先给一个能工作的简单方案，再补“如果要扩展，我会……”。

> **英文开场模板**
>
> “Before I design, let me confirm the scale, read/write ratio, consistency requirement and latency budget. Then I'll sketch the API and data model, the main components, and one deep dive on the biggest bottleneck.”

## 1.2  S1  API design & idempotency（API 设计与幂等）

设计一组可被重试、可分页、可演进的 API。

**开场问法（English）**

> “Let's say we're building a payments API for external partners, and they retry when a call times out. How would you design the endpoint so a retry doesn't charge the customer twice?”
>
> **→** 对外设计 POST /payments（客户端在 header 带 Idempotency-Key）和 GET /payments/{id}；服务端把 key 与支付一起落库，并在 (tenant_id, idempotency_key) 上建唯一索引。重试命中已有记录返回同一个 paymentId，插入撞唯一键就回查返回。
>
> **EN｜** Expose `POST /payments` with an `Idempotency-Key` header from the client, plus `GET /payments/{id}`. Persist the key with the payment and put a unique index on `(tenant_id, idempotency_key)`: a retry that finds the record returns the same `paymentId`, and an insert that hits the unique key re-reads that row and returns it.

**3 分钟答法（中文）**

1. 澄清调用方、读写比例、幂等要求、分页方式、版本策略。
2. 资源建模：`POST /payments`、`GET /payments/{id}`、`GET /payments?cursor=&limit=&status=`。
3. 幂等：`Idempotency-Key` + 唯一索引；相同 key 返回同一结果，冲突用 409。
4. 分页：默认 limit、上限、cursor（keyset）优于 offset，返回 nextCursor。
5. 错误模型：`{code,message,traceId}`；限流返回 429 + Retry-After。

**3 分钟口述（English）**

> First I clarify callers, retry semantics, pagination and versioning. I model `POST /payments` with an `Idempotency-Key`, `GET` by id, and cursor pagination. The key is persisted with a unique index, so a replay returns the same payment and a different amount returns 409. The trade-off is that keyset cannot jump pages, and idempotency costs a TTL table.

**关键点**

- 状态码要有语义，不要把业务错误都塞进 200。
- 幂等键必须落库，不能只放内存；要覆盖“处理中”的并发重试。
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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd start by clarifying the consumers, read/write ratio, idempotency and pagination needs. Then I'd model the resource with clear endpoints, add an Idempotency-Key backed by a unique constraint, use cursor pagination with a stable sort, and return a consistent error envelope with traceId. The main tradeoffs are offset versus cursor pagination, and extra storage for idempotency records.

## 1.3  S2  DB schema & index（数据库表与索引）

给定查询，设计表、索引，并解释为什么快。

**开场问法（English）**

> “Here's the query: the latest 20 ACTIVE policies for one tenant. Design the table and the index, and explain why the index makes it fast.”
>
> **→** 表带 tenant_id、status、created_at；建 (tenant_id, status, created_at) 复合索引：两个等值列先缩小范围，created_at 直接有序取 20 行，不用排序；只有查询列都在索引里才叫覆盖，取保单明细则回表 20 次。
>
> **EN｜** Put `tenant_id`, `status` and `created_at` on the table and index `(tenant_id, status, created_at)`. The equality columns narrow the set and `created_at` returns the first 20 rows already ordered — no sort; it is a covering index only if every selected column is in the index — otherwise the detail columns mean 20 table lookups.

**3 分钟答法（中文）**

1. 澄清读写比例、数据量、查询模式、一致性要求。
2. 表：主键、业务唯一键、状态、时间、金额（最小单位）、审计字段。
3. 索引：等值列在前、范围列在后、排序列最后；复合索引遵守最左前缀。
4. 用 EXPLAIN 看 type / key / rows / Extra；避免 N+1 和函数导致索引失效。
5. 迁移：大表加索引要 online；改字段用 expand-contract。

**3 分钟口述（English）**

> First I clarify the query, its filters and the data volume. I design the table, then a composite index that matches the filter order and sort — here `(tenant_id, status, created_at)`. I confirm with `EXPLAIN` that it is used. The trade-off is write amplification and index size; an extra index is not free.

**关键点**

- 索引不是越多越好：写放大、存储、优化器可能选错。
- 低基数列（如 status）单独索引通常没用，适合放进复合索引。
- 覆盖索引减少回表；区分度高的列更适合前导。
- 深 offset 分页慢，用 keyset（`where (created_at,id) < (?,?)`）。
- 金额用 decimal 或整数分，不用 float。

**追问（基于开场题深挖）**

- **为什么复合索引顺序是这样？（Why is the composite index ordered this way?）**

> **→** 遵循“等值列 → 范围列 → 排序列”：`(tenant_id, status, created_at)` 前两列等值先缩小范围，再按 `created_at` 有序取前 20 行，不用额外排序。范围列放前面，后面的列就无法再用于定位；顺序由查询形态决定，不满足最左前缀的查询用不上它。
>
> **EN｜** Equality columns first, then the range, then the sort column: with `(tenant_id, status, created_at)` the two equality columns narrow the set, and `created_at` returns the first 20 rows already ordered, with no extra sort. Put the range column earlier and the following columns can no longer be used for seeking. The order follows the query shape; a query that does not hit the leftmost prefix cannot use the index.

- **哪些情况会让索引失效？（When does the database stop using an index?）**

> **→** 列上套函数或运算（`date(created_at)`）、隐式类型转换（字符串传数字）、`like '%x'` 前导通配、`or` 混用不同列、不满足最左前缀，以及区分度太低导致优化器直接全表扫。修法是把条件改写成可索引的范围（`created_at >= ? and created_at < ?`）或加生成列索引，而不是靠 `force index`。
>
> **EN｜** Wrapping the column in a function (`date(created_at)`), an implicit type conversion such as passing a string for a numeric column, a leading wildcard `like '%x'`, `or` across different columns, a query that is not a leftmost prefix, or selectivity so low that the optimizer prefers a full scan. The fix is to rewrite the predicate as an indexable range (`created_at >= ? and created_at < ?`) or add a generated-column index — not to force the index.

- **千万级表怎么加索引/改字段？（How do you add an index or change a column on a 10M-row table?）**

> **→** 加二级索引用 online DDL（MySQL 8 `ALGORITHM=INPLACE, LOCK=NONE`，Oracle `ONLINE`），低峰执行、限速并盯主从延迟。改字段走 expand-contract：加新列 → 双写 → 按主键区间分批回填 → 切读 → 删旧列；直接 `alter` 重写表和锁表风险太大。
>
> **EN｜** For a secondary index, use online DDL — `ALGORITHM=INPLACE, LOCK=NONE` on MySQL 8, `ONLINE` on Oracle — run it at low traffic, throttle it and watch replication lag. For a column change, use expand-contract: add the new column, dual-write, backfill in primary-key batches, switch reads, then drop the old column. A plain `alter` rewrites and locks the table.

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd start from the query pattern, design the table with a business unique key and audit fields, then add a composite index with equality columns first, range next and sort last. I'd verify it with EXPLAIN, avoid N+1, and add the index online. The tradeoff is write amplification and storage versus read latency.

## 1.4  S3  Caching（缓存）

用缓存降低读延迟，同时讲清一致性与失效。

**开场问法（English）**

> “Product configuration is read a hundred times more than it's written. How would you add a cache, and how do you keep it from serving stale data?”
>
> **→** cache-aside：读先查缓存，miss 回源回填；写先更新 DB 再删缓存，删除失败进重试；TTL 兜底，关键配置用版本号或 binlog 删除。
>
> **EN｜** Cache-aside: read through the cache, on a miss load from the database and populate it; on writes update the database first, then delete the cache, retrying a failed delete. Keep a TTL as the backstop, and use versioning or binlog-driven deletes for configuration that must not go stale.

**3 分钟答法（中文）**

1. 澄清读写比例、可接受陈旧时间、热点、缓存容量。
2. 模式：cache-aside（读穿透、写删缓存）或 write-through。
3. 失效：TTL + 主动删除；先更新 DB 再删缓存；必要时延迟双删/CDC。
4. 异常：穿透（空值缓存/布隆）、击穿（singleflight/互斥）、雪崩（TTL jitter）。
5. 指标：命中率、回源 QPS、延迟、脏读。

**3 分钟口述（English）**

> First I clarify the read/write ratio and how stale a read may be. I put a cache-aside layer in front with a TTL and explicit invalidation on writes. For a hot key I add single-flight or a short lock so only one request reloads. The trade-off is a bounded staleness window versus database load.

**关键点**

- 缓存不是数据库，必须能降级回源。
- 热 key 用本地缓存/分片；大 key 要拆分。
- 删缓存失败要有重试/消息补偿。
- 强一致场景不要用 cache-aside。
- TTL 要加随机抖动，避免同一时刻集体过期。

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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd clarify read/write ratio and acceptable staleness, then use cache-aside with a TTL and delete on write. I'd protect against penetration with null caching, stampede with singleflight, and avalanche with TTL jitter. The tradeoff is consistency and memory versus latency; for strong consistency I would not cache.

## 1.5  S4  Async & messaging（异步与消息队列）

用消息队列解耦、削峰，并处理重复、顺序和积压。

**开场问法（English）**

> “We're moving policy issuance to an asynchronous flow with a queue. How do you handle duplicate messages, ordering and a backlog?”
>
> **→** 至少一次投递 + 消费端幂等（event_id 去重表或状态机条件更新）；顺序靠同一 partition key（如 policyId）；积压先扩消费者和分区，毒消息进 DLQ。
>
> **EN｜** Design for at-least-once with idempotent consumers — a dedup table on `event_id` or a state-machine conditional update. Ordering comes from a single partition key such as `policyId`; for a backlog add consumers and partitions, batch the fetch, and park poison messages in a DLQ.

**3 分钟答法（中文）**

1. 澄清业务事件、吞吐、延迟、顺序、可丢失性。
2. 选型：队列（点对点）vs pub/sub；用 partition key 保证局部顺序。
3. 投递：至少一次 + 消费端幂等（业务唯一键/去重表）。
4. 失败：有限重试 + DLQ + 告警；监控积压与消费速率。
5. 一致性：outbox（本地事务 + 发消息）或 CDC。

**3 分钟口述（English）**

> First I clarify the delivery guarantee and ordering requirements. I publish through an outbox in the same transaction as the write, and make the consumer idempotent with a dedupe key. Poison messages go to a DLQ after bounded retries. The trade-off is extra latency and storage versus losing or duplicating events.

**关键点**

- 不要假设 exactly-once；按 at-least-once 设计。
- 顺序只在同一 partition 内保证。
- 消费必须幂等，重试必须有上限。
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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd clarify the event flow, throughput and ordering needs, then choose queue versus pub/sub and partition by key. I'd assume at-least-once, make consumers idempotent with a dedup table, add bounded retries and a DLQ, and use an outbox for DB-message consistency. The tradeoff is complexity and eventual consistency.

## 1.6  S5  Transactions & consistency（事务与一致性）

跨服务/跨存储时，如何保证最终一致。

**开场问法（English）**

> “Application and policy live in two services. How do you guarantee they end up consistent, and what happens when a step fails?”
>
> **→** 用 saga + 补偿，每步都有反向操作；失败有限重试后转人工；状态机记录进度，T+1 对账发现差异。
>
> **EN｜** Coordinate with a saga where every step has a compensating action; retry a bounded number of times, then park the case for manual handling. Track progress in a state machine and reconcile T+1 to catch drift.

**3 分钟答法（中文）**

1. 澄清一致性要求、事务边界、失败补偿、对账方式。
2. 单库：ACID + 合适隔离级别；避免长事务。
3. 跨服务：outbox + 事件；saga（编排/协同）+ 补偿。
4. 幂等：业务唯一键、状态机、去重表。
5. 对账：T+1 对账、差异修复、告警。

**3 分钟口述（English）**

> First I clarify which operations must be atomic and which can be eventually consistent. I keep the local write and an outbox in one transaction, then let a saga compensate or a reconciliation job repair drift. I do not use 2PC because it couples availability across services. The trade-off is temporary inconsistency in exchange for availability.

**关键点**

- 优先本地事务；不要为了“微服务”硬拆事务。
- 补偿操作也要幂等、可重试。
- 状态机限制非法流转，避免重复处理。
- 最终一致必须有可观测性和对账。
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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd keep the transaction local where possible, then use an outbox and saga for cross-service consistency. Every step and compensation must be idempotent, the state machine must reject illegal transitions, and I'd add T+1 reconciliation. The tradeoff is eventual consistency and operational complexity versus strong consistency.

## 1.7  S6  Scaling & sharding（扩容与分片）

数据/流量涨 10 倍时，怎么扩。

**开场问法（English）**

> “Traffic grows tenfold. Where's your bottleneck, and what do you scale first?”
>
> **→** 先看 CPU、IO、连接数、锁、热点哪先撞墙；无状态服务水平扩，读多加缓存和读副本，写多才分片。
>
> **EN｜** Find which dimension hits the wall first — CPU, IO, connections, locks or a hot key. Scale stateless services horizontally, add caching and read replicas for read-heavy paths, and shard only when writes are the bottleneck.

**3 分钟答法（中文）**

1. 澄清瓶颈：CPU、IO、连接数、锁、热点。
2. 无状态服务水平扩容；连接池、超时、背压。
3. 读多：缓存 + 读副本；写多：分片。
4. 分片键：高基数、均匀、查询常带；避免热点。
5. 扩容：一致性哈希/预分片；双写迁移、可回滚。

**3 分钟口述（English）**

> First I identify the bottleneck — reads, writes or a hot key. I add read replicas for reads, choose a shard key with even distribution, and keep cross-shard queries rare. I plan resharding with dual writes or a shadow table. The trade-off is that cross-shard joins and transactions become expensive.

**关键点**

- 先优化慢查询/索引，再谈分片。
- 分片键决定跨分片查询和事务成本。
- 尽量避免跨分片事务与聚合。
- 热点 key/租户要单独处理。
- 扩容方案必须可回滚。

**追问（基于开场题深挖）**

- **分片键怎么选？（How do you choose a shard key?）**

> **→** 高基数、分布均匀、查询必带、写入不集中。保险场景用 `tenant_id`（或 `tenant_id + policy_id`）能让租户内查询落单分片；用 `status`、`created_at` 会造出热点。代价是跨租户报表要汇总层/异步聚合，且分片键定下后很难改，要预留预分片。
>
> **EN｜** High cardinality, even distribution, present in most queries, no write hotspot. For insurance, `tenant_id` — or `tenant_id + policy_id` — keeps a tenant's reads on one shard, while `status` or `created_at` creates hot shards. The cost is that cross-tenant reporting needs an aggregation layer, and the shard key is hard to change later, so pre-shard from day one.

- **跨分片分页/聚合怎么做？（How do you paginate or aggregate across shards?）**

> **→** 优先让查询带分片键，避免跨片；必须跨片时，每片取 top N 再归并（只取需要的那一页），深分页用 cursor + 全局排序键。聚合别实时 fan-out 到所有分片：走汇总表、数仓或 ES 异步预计算，极端情况用独立查询服务。
>
> **EN｜** Prefer queries that carry the shard key so you do not fan out. If you must, take the top N from each shard and merge, returning only the requested page, and use a cursor plus a global sort key for deep paging. Never aggregate by fanning out on every request: precompute into a summary table, a warehouse or Elasticsearch, and for extreme cases put a dedicated query service in front.

- **扩容时如何不停机？（How do you reshard without downtime?）**

> **→** 预分片（逻辑分片数远大于节点数）+ 一致性哈希，扩容只搬部分数据；或双写 + 全量回填 + 增量追平 + 校验（行数、checksum）后灰度切读，保留回滚开关。全程盯延迟、错误率和复制延迟，按比例放量而不是一次切完。
>
> **EN｜** Pre-shard — far more logical shards than nodes — and use consistent hashing so expansion moves only part of the data; or dual-write, backfill, catch up on the delta, verify row counts and checksums, then shift reads gradually with a rollback switch. Watch latency, error rate and replication lag throughout, and ramp traffic by percentage instead of cutting over at once.

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd find the bottleneck first, then scale stateless services horizontally, add read replicas and cache for read-heavy paths, and shard by a high-cardinality key that matches the query pattern. I'd plan resharding and rollback. The tradeoff is cross-shard queries and transactions versus scale.

## 1.8  S7  Rate limiting（限流）

保护系统，限制每用户/租户/接口的请求速率。

**开场问法（English）**

> “Partners are hammering the API. How would you rate-limit them per tenant, and what do you return when they're over the limit?”
>
> **→** 按租户用令牌桶（允许突发），Redis + Lua 原子计数；超限返回 429 + Retry-After，并区分限流与计费配额。
>
> **EN｜** Rate-limit per tenant with a token bucket that tolerates bursts, enforced atomically in Redis with a Lua script. Over the limit return 429 with `Retry-After`, and keep throttling separate from billing quota.

**3 分钟答法（中文）**

1. 澄清维度（IP/user/tenant/API）、阈值、突发、是否分布式。
2. 算法：令牌桶（允许突发）、滑动窗口（精确）、漏桶（平滑）。
3. 分布式：Redis + Lua 原子；本地 + 集中两级。
4. 返回 429 + Retry-After；区分限流与熔断。
5. 监控：拒绝率、热点租户、误伤。

**3 分钟口述（English）**

> First I clarify the limit per tenant, burst size and what a 429 should tell the client. I implement a token bucket in Redis with a Lua script so the check-and-decrement is atomic across instances, and return `429` with `Retry-After`. The trade-off is a Redis round trip per request versus exact global limits.

**关键点**

- 限流要分层：网关 + 服务 + 依赖。
- 阈值要可配置、可动态调整。
- 分布式计数必须原子。
- 不要误伤健康流量；区分租户配额。
- 限流不等于计费配额。

**追问（基于开场题深挖）**

- **令牌桶和滑动窗口区别？（Token bucket vs sliding window — what is the difference?）**

> **→** 令牌桶按固定速率放令牌、桶容量决定允许的突发，实现简单；滑动窗口按真实时间片计数，边界更精确但有状态、存储更重。固定窗口在临界点会放过 2 倍流量。网关限流常用令牌桶/漏桶，计费配额用滑动窗口更准。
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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd clarify the dimension and burst tolerance, then use a token bucket for burst tolerance, implemented atomically in Redis with Lua, with local plus centralized limits. I'd return 429 with Retry-After and monitor reject rate per tenant. The tradeoff is accuracy and latency versus protection.

## 1.9  S8  Auth & security（认证与安全）

认证、授权、数据保护和审计。

**开场问法（English）**

> “How would you authenticate and authorize partners calling this API, and how do you revoke access quickly?”
>
> **→** 机器对机器用 OAuth2 client credentials——access token 短 TTL，过期用同一 client 重新申请，没有 refresh token（RFC 6749 §4.4），或 mTLS；授权按 scope/RBAC 在服务端判定；撤销靠短 TTL、jti 黑名单或 token_version。
>
> **EN｜** For machine-to-machine, use OAuth2 client credentials — a short-lived access token re-requested by the same client, with no refresh token (RFC 6749 §4.4) — or mTLS. Authorize with scopes or RBAC on the server, and revoke via short TTLs plus a `jti` denylist or a per-client token version.

**3 分钟答法（中文）**

1. 澄清用户/服务/租户、会话、权限模型、合规要求。
2. 认证：session vs JWT；OAuth2/OIDC；token 过期/刷新/撤销。
3. 授权：RBAC/ABAC；资源级权限；最小权限。
4. 数据：TLS、PII 加密/脱敏、审计日志、密钥管理。
5. 防护：输入校验、限流、CSRF/XSS、越权测试。

**3 分钟口述（English）**

> First I clarify who calls the API and what they may access. I use short-lived JWTs with refresh tokens, enforce tenant scoping in the query, and keep a revocation list for the access-token TTL. PII is encrypted at rest and masked in logs. The trade-off is statelessness versus immediate revocation.

**关键点**

- 认证不等于授权。
- JWT 无状态但撤销难；短 TTL + refresh + 黑名单。
- 租户隔离要在查询层强制，不能只靠前端。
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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd separate authentication from authorization, use short-lived tokens with refresh and revocation, enforce resource-level RBAC and tenant isolation, encrypt PII, and keep tokens out of logs. I'd add audit logs and least privilege. The tradeoff is security versus user friction and complexity.

## 1.10  S9  Observability（可观测性）

出问题时，怎么快速知道哪里坏了。

**开场问法（English）**

> “A customer says a page takes five seconds. How would you find where the time goes?”
>
> **→** 用 traceId 串起网关 → 服务 → DB/缓存，找耗时占比最大的 span；再看 RED 指标判断个例还是一批，用慢查询、GC、dump 佐证。
>
> **EN｜** Follow the traceId from gateway to service to database and cache, and find the span that owns most of the latency. Check RED metrics to tell one request from a pattern, then confirm with slow-query logs, GC logs or a thread dump.

**3 分钟答法（中文）**

1. 澄清 SLO、关键路径、告警对象。
2. 日志：结构化、traceId、级别、脱敏。
3. 指标：RED（rate/errors/duration）或 USE；业务指标。
4. Trace：跨服务传播、采样、慢调用。
5. 告警：症状告警、runbook、dashboard。

**3 分钟口述（English）**

> First I clarify the SLO and where the request spends its time. I correlate logs, metrics and traces by request id, then alert on symptoms that page a human, not on every metric. The trade-off is telemetry cost and cardinality versus visibility.

**关键点**

- 先定 SLO，再定告警。
- 日志、指标、trace 要能关联。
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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd start from SLOs, then use structured logs with traceId, RED metrics, and distributed tracing. I'd alert on symptoms with a runbook and tie business metrics to user impact. The tradeoff is observability cost and sampling versus visibility.

## 1.11  S10  Resilience（容错）

下游变慢/失败时，系统怎么不雪崩。

**开场问法（English）**

> “One dependency starts timing out and suddenly our whole service is down. How do you keep the blast radius small?”
>
> **→** 每层超时短于上游、有限重试 + 退避、熔断快速失败；线程池/信号量隔离（舱壁），并准备降级兜底值。
>
> **EN｜** Timeouts shorter than the caller's, bounded retries with backoff, and a circuit breaker that fails fast. Isolate with bulkheads — separate thread pools or semaphores — and degrade to a fallback value.

**3 分钟答法（中文）**

1. 澄清依赖、SLA、失败影响、降级策略。
2. 超时：每层设置，且短于上游超时。
3. 重试：仅幂等调用，指数退避 + jitter，有上限。
4. 熔断：失败率/慢调用阈值；半开探测。
5. 隔离/降级：线程池/信号量、舱壁、兜底响应。

**3 分钟口述（English）**

> First I bound every call with a timeout smaller than the caller budget, retry only transient errors with jitter and a cap, and put a circuit breaker in front of a failing dependency. If it stays down, I degrade to a cheaper response. The trade-off is availability versus freshness or completeness.

**关键点**

- 重试会放大流量，必须配合熔断/限流。
- 超时要小于上游超时，避免级联阻塞。
- 幂等是重试的前提。
- 降级方案要业务确认。
- 混沌演练验证。

**追问（基于开场题深挖）**

- **如何避免重试风暴？（How do you avoid a retry storm?）**

> **→** 重试要有上限、指数退避 + jitter，只重试幂等且可重试的错误（超时/5xx/429），4xx 不重试；重试收敛到一层，别客户端和网关都重试做乘法；下游熔断时快速失败；用 retry budget 把总重试量和整体成功率挂钩。
>
> **EN｜** Bound retries with exponential backoff and jitter, retry only idempotent and retryable failures (timeouts, 5xx, 429) and never 4xx, and collapse retries to one layer — client and gateway both retrying multiplies load. Fail fast when the dependency's circuit is open, and cap total retries with a retry budget tied to the success rate.

- **熔断和限流区别？（Circuit breaking vs rate limiting — what is the difference?）**

> **→** 限流在入口按速率挡，保护自己不过载，返回 429；熔断在出口按失败率挡，下游异常时快速失败，避免线程/连接被拖死，返回降级值。一个防过载、一个隔离故障，通常配合使用，熔断期间用本地限流兜底。
>
> **EN｜** Rate limiting protects the ingress by capping the request rate and returning 429; a circuit breaker protects the egress by failing fast when a dependency's error rate crosses a threshold, so threads and connections are not consumed. One prevents overload, the other isolates failure; they are usually combined.

- **降级方案怎么选？（How do you choose a degradation strategy?）**

> **→** 按业务可接受度排序：返回缓存/默认值 → 只读降级（关写/关非核心）→ 异步排队稍后处理 → 静态兜底页。选择看用户可见影响、一致性要求和能否补偿；用 feature flag 预演，并明确恢复条件（自动探测还是人工）。
>
> **EN｜** Rank degradations by business impact: cached or default values, then read-only mode, then queue-and-process-later, then a static fallback page. Choose based on user-visible impact, consistency needs and whether the action is compensable; rehearse behind a feature flag and define the recovery condition.

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd set timeouts below upstream, retry only idempotent calls with exponential backoff and jitter, add circuit breakers, bulkheads and graceful degradation. I'd test with failure injection. The tradeoff is resilience versus latency and complexity.

## 1.12  S11  Capacity estimation（容量估算）

面试里快速估算 QPS、存储、带宽。

**开场问法（English）**

> “We expect a hundred million daily users next year. Walk me through your capacity estimate.”
>
> **→** QPS = DAU × 人均请求 / 86400 × 峰值系数：1e8 × 20 / 86400 ≈ 23k 平均，峰值 3–5 倍 → 70k–115k；存储按单条大小 × 日增 × 保留天数 × 副本估；带宽 = 峰值 QPS × 平均响应大小（70k × 2KB ≈ 140MB/s，压缩后更小）。
>
> **EN｜** QPS is DAU times requests per user over 86400, times a peak factor: 100M users at 20 requests is about 23k average, and a 3–5x peak makes it 70–115k. Storage is row size times daily volume times retention times replicas, and bandwidth is peak QPS times average payload — 70k × 2 KB is about 140 MB/s before compression.

**3 分钟答法（中文）**

1. 澄清 DAU、峰值系数、读写比、单条大小、保留时间。
2. QPS = DAU × 人均请求 / 86400 × 峰值系数。
3. 存储 = 日增 × 保留天数 × 副本数（含索引）。
4. 带宽 = QPS × 平均响应大小。
5. 留 2–3 倍余量，并说出瓶颈在哪。

**3 分钟口述（English）**

> First I turn DAU into QPS with a peak factor, then estimate storage from rows times bytes times retention. I derive a latency budget per hop and check it against the 20/30 minute assessment. The trade-off is over-provisioning for peaks versus cost; the estimate should change the design, not just be a number.

**关键点**

- 用数量级，不追求精确。
- 峰值系数常用 2–5。
- 读写比决定缓存/读副本。
- 副本和索引会放大存储。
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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd estimate QPS from DAU and peak factor, storage from daily growth times retention times replicas, and bandwidth from QPS times response size, then leave 2–3x headroom. The estimate tells me whether I need cache, replicas or sharding.

## 1.13  S12  Deployment & migration（发布与迁移）

新版本怎么安全上线，表结构怎么改。

**开场问法（English）**

> “How would you add a column to a fifty-million-row table without downtime?”
>
> **→** 可空或带默认值的列用 instant add / online DDL，低峰执行并盯主从延迟；改类型走 expand-contract，分批回填后切读。
>
> **EN｜** Add a nullable column, or one with a default, using instant add or online DDL at low traffic while watching replication lag; for a type change use expand-contract — new column, dual-write, backfill in batches, switch reads, drop the old one.

**3 分钟答法（中文）**

1. 澄清停机窗口、回滚要求、兼容性。
2. 发布：蓝绿/金丝雀；feature flag；小流量。
3. DB 迁移：expand（加新列/双写）→ migrate → contract（删旧）。
4. 回滚：向前兼容；保留旧字段/开关。
5. 验证：指标、日志、对账、灰度。

**3 分钟口述（English）**

> First I make the change additive: add the column, dual-write, backfill in batches, then switch reads. I ship with blue-green or canary and watch error rate and latency before widening. Rollback means keeping the old column and the old code path until the new one is proven. The trade-off is speed versus safety.

**关键点**

- 不要一步删旧列/改类型。
- 双写要处理一致性和失败。
- 回滚方案要先想好。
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

> **English reference（理解后用自己的话表达，不必逐字背）**
>
> I'd use expand-contract for schema changes, canary or blue-green for deployment, feature flags for fast rollback, and verify with metrics and reconciliation. I'd keep backward compatibility and a rollback plan. The tradeoff is speed versus safety.

## 1.14  四套 5 分钟模拟

每套 4 题、每题 5 分钟，练“快速覆盖 + 一个 tradeoff”。可以让朋友随机抽题，也可以自己录音。

*清单 1-2  四套 breadth 模拟*

- **A**
  - 题目：限流、分页、缓存失效、幂等
  - 练什么：API + 缓存 + 防护
- **B**
  - 题目：SQL vs NoSQL、索引设计、异步队列、认证
  - 练什么：存储 + 消息 + 安全
- **C**
  - 题目：可观测性、重试/熔断、分片、容量估算
  - 练什么：稳定性 + 规模
- **D**
  - 题目：发布迁移、事务一致性、安全、API 版本
  - 练什么：上线 + 一致性

- 每题先说 1 句结论，再展开 3 点；不要超过 5 分钟。
- **录音回听**：有没有“嗯、然后”、有没有跑题、有没有 tradeoff。
- 把不会的点记回对应 S 小节，第二天只补那一个点。

---

# 第 2 章  R 类 · Real-World Backend Coding（30 min / 60%）

当前截图确认：Real-World Backend Coding 占 **60%**，是权重最高的部分；要求在**已有代码库上 debug，并添加功能**，使用自己偏好的编程语言。截图没有规定具体框架、测试框架或题目形式；本仓库的 `problems/` 用可运行的小项目来训练这些能力。

## 2.1  截图口径与训练重点

*清单 2-1  从截图到训练动作*

- **截图明确 · Debugging**：读现有代码、用测试/日志/边界用例复现问题，定位根因后做最小修复；R1–R7、R9–R11 主要练这一类。
- **截图明确 · Adding functionality**：在保持既有行为的前提下扩展已有代码；R8 需要补齐软删除与审计，F1 从测试全绿的健康基线开始添加“部分退款”，F2 则添加“过滤 + 键集分页”。
- **截图明确 · Existing codebase**：先理解接口契约、数据模型和已有测试，避免重写整个模块或破坏调用方。
- **截图明确 · Preferred language**：语言无关；优先用自己最熟练且允许使用的语言。Java 项目是示例，不是指定语言。
- **训练建议（非截图评分表）**：练习时主动覆盖边界、权限、幂等、并发，补回归测试，并边做边讲清取舍；这些是提高工程质量的训练手段，不代表官方逐项计分。

## 2.2  30 分钟工作流

*清单 2-2  30 分钟时间分配*

- **3–5 min**
  - 动作：读 README、入口、数据模型；跑测试
  - 产出：知道项目怎么跑、哪个 case 失败
- **5 min**
  - 动作：复现 bug / 确认验收标准
  - 产出：一个 failing test 或明确输入输出
- **10–15 min**
  - 动作：最小修改 / 加功能
  - 产出：一个小 diff，不破坏现有接口
- **5 min**
  - 动作：补测试 + 回归
  - 产出：正常、边界、重复、权限
- **2–3 min**
  - 动作：口述改动与 tradeoff
  - 产出：为什么这么改、风险在哪

> 开场三句话
>
> **→** 我先把目标和验收标准复述一遍；先读测试和入口，再动手；每 2–3 分钟同步一次思路。
>
> **EN｜** Let me restate the goal and the acceptance criteria; I'll read the tests and the entry point before changing anything; I'll walk you through my reasoning every couple of minutes.

## 2.3  读陌生代码的 10 个切入点

1. README / 运行命令 / 测试命令：先知道怎么跑。
2. Controller / Route：请求从哪里进来。
3. Service：业务规则和事务边界。
4. Repository / DAO：SQL、索引、N+1。
5. DTO / Entity：字段、空值、枚举、金额类型。
6. Config：开关、超时、重试、环境差异。
7. Tests：已有行为契约，比注释可靠。
8. Exception handler：错误码和返回结构。
9. 日志/监控：线上真实路径和失败点。
10. Git history（如果给）：最近改动往往与 bug 相关。

## 2.4  Debug 五步法

- **复现**：先写一个 failing test，固定输入、期望、实际。
- **看栈**：从异常最底层往上读；找到自己代码的第一帧。
- **二分**：用日志/断点缩小范围；确认是数据、逻辑、并发还是环境。
- **根因**：问“为什么”，直到能解释所有现象；不要只修表象。
- **回归**：补测试，跑全量；确认没有改变其他行为。

## 2.5  Feature 五步法

- **澄清验收**：输入、输出、错误码、权限、边界。
- **找扩展点**：在现有接口上加参数/新方法，不重写调用方。
- **最小实现**：先跑通主路径，再补校验和异常。
- **测试**：正常、空、重复、越权、并发。
- **兼容**：老客户端/老数据是否受影响；需要迁移就 expand-contract。

## 2.6  R1  重复扣款 / 幂等（Duplicate charge / idempotency）· 修 bug

支付接口被客户端/网关重试时，同一笔订单生成了两条支付记录。你要先复现，再加幂等，最后补并发测试。

**开场问法（English）**

> “Here's a payment service. When clients retry after a timeout we get duplicate charges. Can you reproduce it and fix it?”
>
> **→** 先写一条失败测试：同 tenant/key 调两次应只有一条记录。接口已经接收并保存 `Idempotency-Key`，问题在服务层没有拿它去重、表上也没有唯一约束。修法是给 `payment` 加 `(tenant_id, idempotency_key)` 唯一索引：先按 tenant+key 查，命中就返回原记录（金额不同返回 409）；未命中才在独立事务插入，撞唯一键后在新事务回查。
>
> **EN｜** First write a failing test: the same tenant and key used twice must produce one record. The API already accepts and stores `Idempotency-Key`; the service never uses it to deduplicate and the table has no unique constraint. I add a unique index on `(tenant_id, idempotency_key)`, pre-check by tenant and key, return the original record (409 if the amount differs), and only insert in a separate transaction on a miss; a unique-key conflict is re-read in a new transaction.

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
- `schema.sql` 没有 `(tenant_id, idempotency_key)` 唯一约束；即使先查后插，并发时两个线程仍可能都查不到并各插一条。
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

再给 `src/main/resources/schema.sql` 的建表语句后追加唯一索引：

```sql
CREATE UNIQUE INDEX uk_payment_idem ON payment (tenant_id, idempotency_key);
```

最后替换为完整的 `PaymentService.java`：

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
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key is required");
        }

        Payment existing = repo.findByTenantIdAndIdempotencyKey(tenantId, idempotencyKey)
                .orElse(null);
        if (existing != null) return sameOrConflict(existing, amount);

        try {
            return tx.execute(s -> repo.saveAndFlush(new Payment(
                    tenantId, orderId, idempotencyKey, amount, PaymentStatus.SUCCESS)));
        } catch (DataIntegrityViolationException e) {
            Payment raced = repo.findByTenantIdAndIdempotencyKey(tenantId, idempotencyKey)
                    .orElseThrow(() -> new IllegalStateException("conflict without a row", e));
            return sameOrConflict(raced, amount);
        }
    }

    private Payment sameOrConflict(Payment p, BigDecimal amount) {
        if (p.getAmount().compareTo(amount) != 0) {
            throw new ConflictException("Idempotency-Key reused with a different amount");
        }
        return p;
    }
}
```

注意：`charge` 不再标 `@Transactional`。首次插入由 `TransactionTemplate` 开启并提交独立事务；如果把它放在一个外层事务里，唯一键冲突会把外层事务标记为 rollback-only，随后回查或返回都会失败。`PaymentService` 的单构造器由 Spring 自动注入 `PaymentRepository` 与 `TransactionTemplate`。

**补测试**

- 同一 key 调两次：只有一条记录，返回同一个 paymentId。
- 同一 key 不同金额：返回 409（实现里比对金额或 request hash）。
- 并发 8 线程同 key：`CountDownLatch` 同时放行、`Future.get(15s)` 兜底，断言只有一条记录且所有请求返回同一个 id；线程池在 `finally` 里 `shutdownNow()`。
- 唯一索引：`uk_payment_idem (tenant_id, idempotency_key)`；并确认冲突回查发生在新事务里（否则 rollback-only）。

> **→** 根因是接口虽然收了 `Idempotency-Key` 并写入数据库，却没有用它查重，表上也没有唯一约束，重试会再插新记录。修法是补 `(tenant_id, idempotency_key)` 唯一索引：先查命中就返回原记录，没有就开新事务插入并刷新；撞唯一键后回查赢家记录，同 key 不同金额返回 409。
>
> **EN｜** The API already accepts and persists `Idempotency-Key`, but the service never uses it to detect duplicates and the table has no unique constraint, so retries insert new rows. I add a unique index on `(tenant_id, idempotency_key)`: a retry returns the existing row, a new request inserts and flushes in its own transaction, and a duplicate-key conflict is re-read outside that failed transaction. A replayed key with a different amount returns 409.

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

> **中**：失败测试重试同一个 key，期望一条记录却得到两条；根因是接口虽收了幂等键却没有查重，表上也没有唯一约束。修法是给支付表加 `(tenant_id, idempotency_key)` 唯一索引，先查命中返回原记录，未命中用独立事务插入并立即 flush，撞键后回查赢家；同 key 不同金额返回 409。用 8 线程测试验证。取舍是正常路径多一次查询、唯一索引增加写入开销；更高吞吐可把幂等记录拆到带 TTL 的独立表，但本题最小修复复用支付表。
>
> **EN**：The failing test retries the same key and expects one row but gets two. The key is already stored, but it is never used for deduplication and there is no unique constraint. I add a unique index on `(tenant_id, idempotency_key)`, check first and return the existing row, otherwise insert and flush in a separate transaction and re-read the winner on conflict; a different amount returns 409. Verified with an 8-thread test. The trade-off is one extra lookup plus index write overhead; at higher throughput a separate idempotency table with TTL could be used, but this minimal fix reuses the payment table.

## 2.7  R2  交易 API：均值（Transaction API: average）· 修 bug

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

## 2.8  R3  N+1 查询 / 缺索引（N+1 query / missing index）· 修 bug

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
                    return new PolicyView(p.getId(), c == null ? "UNKNOWN" : c.getName(), p.getStatus());
                })
                .toList();
    }
}
```

**补测试**

- 用 Hibernate Statistics 断言：查询次数从 1+N 降到 2。
- 返回的客户名正确（Alice / Bob / Alice）。
- 客户被删或缺失：显示 UNKNOWN，不抛异常。

> **→** 根因是循环里逐条查客户，形成 1+N。修法是先收集客户 id，`findAllById` 一次查回，用 `Collectors.toMap` 建 id 到客户的索引，再在内存里组装；查询次数从 1+N 降到 2。
>
> **EN｜** The loop queries the customer per policy, which is 1+N. I collect the distinct customer ids, batch-load them with `findAllById`, index them by id with `Collectors.toMap`, and assemble the views in memory — two queries instead of 1+N.

**口述（60 秒）**

> **中**：测试断言查询次数 ≤ 2，实际是 1+N；根因是循环里逐条查客户。修法是先收集 id、findAllById 一次查回、toMap 建索引后在内存组装；取舍是内存换查询次数。
>
> **EN**：The test asserts at most two queries but we see 1+N — the loop loads the customer per policy. I collect the ids, batch-load with findAllById, index them by id and assemble in memory: two queries, at the cost of holding one page of customers.

## 2.9  R4  刷卡跨午夜 / 时间窗口（Badge swipes across midnight）· 修 bug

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

## 2.10  R5  进出记录器并发（Entry/exit concurrency）· 修 bug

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

这里的包级构造器必须保留：`EntryExitTrackerTest` 用它注入带 `CyclicBarrier` 的 Map 来放大竞态，删掉会导致测试无法编译。但 After 不能直接保存传入的 `HashMap`，否则 `Map.putIfAbsent` 的默认实现仍是 `get` 再 `put`，测试里两个线程会同时成功；复制进 `ConcurrentHashMap` 后，`putIfAbsent`/`remove(key, value)` 才真正原子。生产路径的无参构造器也使用 `ConcurrentHashMap`。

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

## 2.11  R6  城市补全缓存失效（City autocomplete cache invalidation）· 修 bug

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

## 2.12  R7  下游重试 / 熔断（Downstream retry / circuit breaker）· 修 bug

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

## 2.13  R8  审计日志 / 软删除（Audit log / soft delete）· 功能补齐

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

## 2.14  R9  课程先修 / 拓扑排序（Course prerequisites / topological sort）· 修 bug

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

## 2.15  R10  门禁峰值 / 最大同时在场（Peak occupancy）· 修 bug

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

## 2.16  R11  文件去重 / 软链接（File dedup / symlink）· 修 bug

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

    public Map<Long, List<String>> findDuplicates(List<FileInfo> files) {
        Map<Long, List<String>> bySize = new HashMap<>();
        for (FileInfo file : files) {
            bySize.computeIfAbsent(file.size(), key -> new ArrayList<>()).add(file.path());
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
            Map<String, List<String>> byHash = new HashMap<>();
            for (FileInfo file : sameSize) {
                if (file.size() == 0) continue;   // 3) 空文件跳过：软链接省不了空间
                String key = file.size() + ":" + sha256(file.content());
                byHash.computeIfAbsent(key, k -> new ArrayList<>()).add(file.path());
            }
            byHash.values().removeIf(paths -> paths.size() < 2);
            groups.putAll(byHash);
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
根因是用 `size` 当唯一性判断，`size` 只是内容的必要条件。修法分两步：先按 `size` 粗筛，只对同 size 的文件算内容哈希，用 `size:hash` 做 key，必要时再逐字节确认；空文件跳过，因为软链接省不了空间。建链前重新校验源文件，缩小 TOCTOU 窗口。  
The root cause is treating size as identity, but size is only necessary, not sufficient. I filter by size first, hash only the same-size candidates, key the group by `size:hash`, and optionally confirm byte-for-byte. Empty files are skipped because a symlink saves nothing. I re-check the source before linking to narrow the TOCTOU window.

**口述（60 秒）**

> **中**：同大小不同内容的测试期望空却拿到一组；根因是只按 size 分组。修法是按 (size, 内容哈希) 分组，大文件流式哈希，建链前再校验以缩小 TOCTOU。
>
> **EN**：Same-size files with different content are grouped as duplicates — the key is size only. I group by (size, content hash), hash large files as a stream, and re-check before linking to narrow the TOCTOU window.

## 2.17  代码质量与边界清单

*清单 2-3  Real-World Coding 边界清单*

- **输入**：null、空、超长、非法枚举、负数、超大数
- **业务**：重复提交、状态非法流转、权限/租户隔离、金额精度
- **并发**：check-then-act、重复扣款、乐观锁/唯一约束
- **数据**：分页边界、N+1、索引、事务边界、软删除过滤
- **错误**：4xx/5xx 语义、错误码、日志、traceId
- **兼容**：老客户端、老数据、迁移/回滚、feature flag

## 2.18  一套 30 分钟模拟

用 R1 + R2 组合练：先修重复扣款，再给交易列表加分页/过滤。限时 30 分钟，最后 3 分钟口述。

- 0–5 min：读代码、跑测试，指出哪个 case 失败。
- 5–12 min：修 R1 的幂等，补并发测试。
- 12–22 min：修 R2 平均值分母；有余力再聊分页思路。
- 22–27 min：补边界测试，跑全量。
- 27–30 min：口述 diff、tradeoff、如果上线怎么灰度。

## 2.19  功能扩展练习：F1 支付账本部分退款

当前截图把 **adding functionality to an existing codebase** 与 debugging 放在同等重要的位置。R1–R11 大多从一个已经有缺陷的实现出发；为了专门练“旧功能全绿，在此基础上加新功能”，仓库新增了自编练习 [F1 支付账本部分退款](problems/f1-payment-refunds/README.md)。它不属于原始面经编号，也不代表正式考题。

- **起点**：`problems/f1-payment-refunds/` 的支付记录、商户汇总和查询都能工作，已有 JUnit 测试全绿；只有新功能入口 `PaymentLedger.refund(...)` 尚未实现。
- **任务**：实现部分/全额退款，支持重试幂等、拒绝同一退款 ID 的冲突复用、禁止超额退款，并让净收款金额反映已退款金额；旧接口和旧行为不能回归。
- **怎么练**：先跑 `mvn test` 确认基线全绿，读 README 的验收规则，先补会失败的新功能测试，再用最小改动实现，最后跑全量并口述幂等、边界和兼容性取舍。
- **建议时限**：30 分钟；若只练设计，可用 5 分钟先说出数据模型、幂等键作用域和异常策略，再动手。

**现有代码（节选）**

`PaymentLedger` 已有 `payments` / `refunds` 两个 `LinkedHashMap`，以及 `record`、`getPayment`、`refundsFor`、`refundedCentsFor`、`capturedCentsFor`、`netCapturedCentsFor`。起始代码只缺写路径：

```java
public Refund refund(String refundId, String paymentId, long amountCents) {
    throw new UnsupportedOperationException("Partial refunds are not implemented yet");
}
```

**实现思路**

1. **先校验基本输入**：`refundId`、`paymentId` 非 null 且非空白，`amountCents > 0`，否则 `IllegalArgumentException`。
2. **先查幂等键，再判断额度**：`refundId` 在整个账本内唯一。已经成功处理过的同 `refundId`、同 `paymentId`、同金额，直接返回原 `Refund`；即使该支付已经退完，重试仍成功且不重复记账。同 ID 但不同支付或不同金额，抛 `IllegalStateException`。
3. **新退款校验支付存在**：用已有 `getPayment(paymentId)`，不存在抛 `NoSuchElementException`。
4. **禁止超额**：剩余可退额度 = `payment.capturedCents() - refundedCentsFor(paymentId)`。新金额大于余额时抛 `IllegalArgumentException`，不写入 `refunds`，也不占用该 `refundId`。
5. **成功后只写一次**：把 `new Refund(refundId, paymentId, amountCents)` 放进已有 `refunds` Map。查询和净额方法会自动反映这笔退款，不需要改旧方法和旧测试。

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
- **复杂度**：命中幂等重试平均 `O(1)`（HashMap 查找）；新退款因起始代码的 `refundedCentsFor` 会遍历已有退款，所以最坏 `O(R)`，`R` 为账本累计退款条数，额外空间 `O(1)`。生产环境可用数据库唯一约束、按支付的已退累计字段/索引和事务锁，避免扫描和并发超退。

**补测试（完整验收测试）**

把下面的完整文件放到 `problems/f1-payment-refunds/src/test/java/com/example/refunds/RefundAcceptanceTest.java`，保留原 `PaymentLedgerTest` 不改。参考实现下应有 **12 个测试全绿**（原有 6 + 新增 6）。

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

## 2.20  功能扩展练习：F2 商品目录过滤与键集分页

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
- **复杂度**：设商品数为 `N`，过滤并排序的时间 `O(N log N)`、额外空间 `O(N)`；`limit` 最多 100，但排序仍在截断前完成。生产数据库可建覆盖过滤和排序的复合索引（例如按 `(active, category, price_cents, sku)` 并针对查询形态调整），用 `WHERE ... AND sku > ? ORDER BY sku LIMIT ?` 的键集分页把访问降到约 `O(log N + limit)`；具体索引顺序取决于哪些过滤是必选、选择性如何。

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

---

# 第 3 章  基础题库：算法手感与追问弹药

当前截图列出的评估环节是 System Design 与 Real-World Backend Coding，没有把算法列为独立环节；这些基础结构仍可能用于实作编码、读码或设计追问。本章只做两件事：**保温**和**查漏**，不再逐题展开。

## 3.1  怎么用

- 每天 20–30 分钟，挑 1–2 个结构手写核心操作，保持手感。
- 重点：HashMap、滑窗、堆、二分、BFS、LRU、排序复杂度。
- 不要刷 hard DP、复杂图论；性价比低。
- 被追问时，能说出“为什么用这个结构 + 复杂度 + 边界”即可。

## 3.2  A 类 9 题速查

*清单 3-1  A 类速查*

- **A1 概念** — 一句话结论：O(n²) 小 n 可接受；in-place ≠ O(1)，递归栈要算 · 复杂度 / 代价：平均 O(1)、最坏 O(n)
- **A2 优先队列** — 一句话结论：朴素改优先级 O(n)；indexed heap 用 map 存下标到 O(log n) · 复杂度 / 代价：O(n) 额外 map
- **A3 重复计数** — 一句话结论：unique 列表 O(n²)；哈希 O(n) · 复杂度 / 代价：O(n) 空间
- **A4 单链表** — 一句话结论：只有 head 全 O(n)；tail + 双向链表 + 哈希才 O(1) · 复杂度 / 代价：O(n) 索引
- **A5 子串** — 一句话结论：朴素 O(n·m)；KMP O(n + m) · 复杂度 / 代价：O(m) 前缀表
- **A6 图** — 一句话结论：邻接表 O(V + E)；矩阵 O(V²) · 复杂度 / 代价：O(V) visited
- **A7 排序** — 一句话结论：归并/堆 O(n log n)；快排最坏 O(n²) · 复杂度 / 代价：稳定性/空间取舍
- **A8 LRU** — 一句话结论：list O(n)；HashMap + 双向链表 O(1) · 复杂度 / 代价：O(capacity)
- **A9 Two Sum** — 一句话结论：暴力 O(n²)；排序+双指针 O(n log n)；哈希 O(n) · 复杂度 / 代价：O(n) 哈希

## 3.3  B 类 6 组速查

*清单 3-2  B 类速查*

- **B1 城市补全**
  - 结构：排序 + lowerBound；动态 Trie
  - 复杂度：O(log n + k)；O(L + k)
  - 最容易漏：空格前缀、重复、locale
- **B2 棋盘**
  - 结构：枚举 + Set；BFS + visited
  - 复杂度：O(dieSides)；O(V×dieSides)
  - 最容易漏：boardSize−1、传送门回跳
- **B3 网格**
  - 结构：行列扫描；BFS 按层
  - 复杂度：O(mn)
  - 最容易漏：空网格、角落是 '+'
- **B4 刷卡**
  - 结构：分组 + 排序 + 三窗口；跨午夜 +1440
  - 复杂度：O(R log R)
  - 最容易漏：重复、恰好 60、取模排序
- **B5 进出**
  - 结构：HashMap 状态机
  - 复杂度：add O(1)；query O(M)
  - 最容易漏：连续 IN/OUT、并发
- **B6 宝藏**
  - 结构：反向图 BFS；visited 判环
  - 复杂度：O(V + E)
  - 最容易漏：死路不是环、环内有宝藏

## 3.4  C 类 4 组速查

*清单 3-3  C 类速查*

- **C1 交易均值**
  - 考点：聚合 / 精度
  - 一句话：分母用该客户笔数；按分累加；空客户判空
- **C2 嵌套列表**
  - 考点：递归 / 迭代器
  - 一句话：递归展开；迭代器用显式栈，摊还 O(1)
- **C3 单词前缀**
  - 考点：Trie / 二分
  - 一句话：节点存 count；排序 + 二分 O(log N + k)
- **C4 士兵反转**
  - 考点：区间 / 离线
  - 一句话：小数组直接反转；大 N 单点倒推或区间结构

## 3.5  复杂度速查

*清单 3-4  复杂度速查*

- **数组：访问 / 查找 / 插删**
  - 平均：O(1) / O(n) / O(n)
  - 最坏：同左
  - 备注：缓存友好
- **HashMap：get/put**
  - 平均：O(1)
  - 最坏：O(n)
  - 备注：冲突严重时退化
- **平衡 BST**
  - 平均：O(log n)
  - 最坏：O(log n)
  - 备注：有序遍历 O(n)
- **堆：peek / push / pop**
  - 平均：O(1) / O(log n) / O(log n)
  - 最坏：同左
  - 备注：build O(n)
- **Trie：插入 / 前缀查询**
  - 平均：O(L) / O(L + k)
  - 最坏：O(L)
  - 备注：内存换速度
- **归并 / 快排 / 堆排**
  - 平均：O(n log n)
  - 最坏：快排 O(n²)
  - 备注：稳定性/空间不同
- **图 BFS/DFS（邻接表）**
  - 平均：O(V + E)
  - 最坏：O(V + E)
  - 备注：矩阵 O(V²)

## 3.6  从算法题到真实代码

*清单 3-5  算法结构在业务里的对应*

- **A8 LRU**：缓存淘汰、Caffeine/Guava、Redis maxmemory-policy
- **A2 优先队列**：任务调度、延迟队列、超时重试
- **B1 城市补全**：搜索建议、前缀缓存、Trie + 失效
- **B4 刷卡**：风控规则、时间窗口聚合、跨时区/午夜
- **B5 进出**：状态机、并发 check-then-act、幂等
- **C1 交易均值**：报表聚合、精度、空值、重复数据
- **A6 图**：依赖关系、工作流、环检测、拓扑排序

## 3.7  English one-liners（A/B/C）

被追问时，用一句英文收尾即可；不需要把中文答案逐字翻译。

*清单 3-6  A/B/C 英文一句话*

- **A1**：Big-O compares growth; O(n²) is acceptable for small n, and in-place does not always mean O(1) because of the recursion stack.
- **A2**：Naive heap update is O(n); an indexed heap with an id-to-index map makes it O(log n).
- **A3**：Linear scan of the unique list is O(n²); a hash map gives O(n) average.
- **A4**：With only a head pointer all operations are O(n); tail plus a doubly linked list and a hash map make them O(1).
- **A5**：Naive substring search is O(n·m); KMP is O(n+m).
- **A6**：Adjacency-list BFS/DFS is O(V+E); an adjacency matrix is O(V²).
- **A7**：Merge and heap sort are O(n log n); quicksort averages O(n log n) with O(n²) worst case.
- **A8**：A list-based LRU is O(n); a hash map plus a doubly linked list gives O(1).
- **A9**：Brute force is O(n²); sort plus two pointers is O(n log n); a hash map is O(n).
- **B1**：Sort plus lowerBound gives O(log n + k); a trie gives O(L + k) for dynamic data.
- **B2**：Enumerate one roll with a set; use BFS with visited for any number of rolls.
- **B3**：Scan rows and columns in O(mn); BFS by layers finds the nearest corner.
- **B4**：Group, sort, and check every three consecutive timestamps; for midnight, duplicate the list with +1440.
- **B5**：Keep a hash map state machine; use atomic putIfAbsent/remove or a DB constraint for concurrency.
- **B6**：Build a reverse graph and BFS from treasure rooms; detect cycles with visited.
- **C1**：Group by customer; divide by the customer's count; handle empty input and rounding.
- **C2**：Flatten recursively; implement the iterator with an explicit stack.
- **C3**：Store counts at trie nodes, or sort plus binary search for prefix counts.
- **C4**：Simulate small arrays; for huge N, map a single position backwards or use an interval structure.

## 3.8  三道保温题（只写核心）

**LRU：HashMap + 双向链表**

**LRU 核心（伪代码）**

```text
get(key):
  node = map.get(key)
  if node == null: return -1
  moveToHead(node); return node.value

put(key, value):
  if map has key: update + moveToHead
  else: addToHead; map.put
        if size > capacity: removeTail; map.remove(tail.key)
```

**Indexed Heap：map 存下标**

**Indexed heap 核心（伪代码）**

```text
update(id, p):
  i = index.get(id)
  old = heap[i].priority
  heap[i].priority = p
  if p < old: siftUp(i) else siftDown(i)
// 每次 swap 同步 index
```

**lowerBound：前缀查询的起点**

**lowerBound（Java 节选）**

```text
int lowerBound(String key) {
    int lo = 0, hi = list.size();
    while (lo < hi) {
        int mid = (lo + hi) >>> 1;
        if (list.get(mid).lowerName.compareTo(key) < 0)
            lo = mid + 1;
        else hi = mid;
    }
    return lo;
}
```

---

## 3.9  代码审查 & 复杂度小题（读码/追问练习）

这类题不写新算法，只问“这段代码会 work 吗 / 复杂度是多少”。旧笔记称可能出现在开场的基础知识环节；当前截图未列出独立环节，因此作为读陌生代码与复杂度追问的补充练习即可。

**① 城市计数：这段代码能 work 吗？**

> 给一段“用哈希表统计城市出现次数”的代码，问会不会 work、为什么。

答：**不行，除非先归一化**。输入里有 `New York`、`NEW YORK`、`New York `，直接用原始字符串做 key 会拆成多个桶。修法：入 map 前 `trim().toLowerCase(Locale.ROOT)`，并把连续空格压成一个；输出用规范名。复杂度 O(n)，空间 O(distinct cities)。

**② 优先队列三步的复杂度**

| 操作 | 做法 | 复杂度 |
|---|---|---|
| 新增任务 | 堆尾插入 + 上浮 | O(log n) |
| 修改优先级 | 线性查找 O(n) + 重建堆 O(n) | **O(n)** |
| 取最高优先级 | 弹出堆顶 + 下沉 | O(log n) |

追问：改成**索引堆**（`Map<taskId, heapIndex>`）定位 O(1)、上浮/下沉 O(log n)，总 O(log n)；或用 `TreeMap<priority, Set<task>>` + 懒删除。

**English one-liners**

- "It only works after normalization: trim, lowercase, collapse spaces — otherwise `New York` and `NEW YORK` land in different buckets."
- "Insert is O(log n); updating a priority is O(n) as written because you scan the heap and re-heapify; retrieval is O(log n). An indexed heap makes the update O(log n)."

# 第 4 章  面试实战

这一章只保留最能提分的内容：自我介绍、20+30 时间分配、英文模板和考前清单。

## 4.1  自我介绍：60 秒讲清三件事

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

## 4.2  20 + 30 分钟怎么分配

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

## 4.3  英文模板：设计、调试、加功能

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

## 4.4  考前清单

*清单 4-4  考前清单*

- **考前 7 天**
  - 任务：S1–S8 + R1–R4 各过一遍 + F1、F2 至少各完整做 1 遍（时间紧先保 F1）
  - 完成标准：每题能 3 分钟说清；每个案例能写出最小 diff；F1、F2 能在旧测试全绿的前提下实现新功能
- **考前 3 天**
  - 任务：S9–S12 + R5–R8 速记；回看 F1 的幂等/金额边界与 F2 的游标/过滤边界；1 次 30 分钟模拟
  - 完成标准：模拟中不静默、主动测试、能答追问；能区别“修 bug”和“加功能”的验证思路
- **考前一天**
  - 任务：用真实履历填好自我介绍并录音；看边界清单；确认设备/网络
  - 完成标准：60 秒内讲完；网络/摄像头正常
- **当天**
  - 任务：只看自我介绍、英文短句、易错点
  - 完成标准：不学新知识，保持状态

> **面试当天的三件事**
>
> 开口先说思路，再写代码；写完主动测试。
>
> 遇到不会的，先给一个能工作的简单方案，再补扩展。
>
> 每个回答留一句 tradeoff；每个案例留一句“我会加什么测试/监控”。

## 4.5  行为面 STAR 故事准备：真实经历模板（Behavioral）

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

## 4.6  补测试练习（Regression test）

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

## 4.7  出声演练（Think aloud，录音）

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

# 附录 A  原始题目截图存档

以下截图按原稿阅读顺序归档，正文已逐段转写，截图仅用于核对原始措辞与版式。纯标题类截图（如“A-Q2”“B-Q1”小标题）与正文标题重复，已省略；其余全部保留。

图号与本版题号的对应关系写在各图说明里；如果正文与截图有冲突，以**正文的题目原文与代码**为准。

![图 A-01  A1 基础概念六问](images/figure-01.png)

*图 A-01  A1 基础概念六问*

![图 A-02  B1 Part 1 原题](images/figure-02.png)

*图 A-02  B1 Part 1 原题*

![图 A-03  B1 Part 2 原题](images/figure-03.png)

*图 A-03  B1 Part 2 原题*

![图 A-04  B1 Part 2 加分回答](images/figure-04.png)

*图 A-04  B1 Part 2 加分回答*

![图 A-05  B1 Part 2 核心缺陷](images/figure-05.png)

*图 A-05  B1 Part 2 核心缺陷*

![图 A-06  B1 Part 2 总结与正确方案](images/figure-06.png)

*图 A-06  B1 Part 2 总结与正确方案*

![图 A-07  A2 三步复杂度答案](images/figure-07.png)

*图 A-07  A2 三步复杂度答案*

![图 A-08  A2 追问与 indexed heap](images/figure-08.png)

*图 A-08  A2 追问与 indexed heap*

![图 A-09  A2 优化后的复杂度](images/figure-09.png)

*图 A-09  A2 优化后的复杂度*

![图 A-10  A2 缺陷与优化口述](images/figure-10.png)

*图 A-10  A2 缺陷与优化口述*

![图 A-11  A3 原题](images/figure-11.png)

*图 A-11  A3 原题*

![图 A-12  A3 答案与优化](images/figure-12.png)

*图 A-12  A3 答案与优化*

![图 A-13  A4 原题](images/figure-13.png)

*图 A-13  A4 原题*

![图 A-14  A4 复杂度与优化](images/figure-14.png)

*图 A-14  A4 复杂度与优化*

![图 A-15  A5 原题与答案](images/figure-15.png)

*图 A-15  A5 原题与答案*

![图 A-16  A6 原题与答案](images/figure-16.png)

*图 A-16  A6 原题与答案*

![图 A-17  A7 排序复杂度](images/figure-17.png)

*图 A-17  A7 排序复杂度*

![图 A-18  A8 原题与答案](images/figure-18.png)

*图 A-18  A8 原题与答案*

![图 A-19  A8 英文口述](images/figure-19.png)

*图 A-19  A8 英文口述*

![图 A-20  A9 Two Sum](images/figure-20.png)

*图 A-20  A9 Two Sum*

![图 A-21  统一答题套路](images/figure-21.png)

*图 A-21  统一答题套路*

![图 A-22  高频英文短句](images/figure-22.png)

*图 A-22  高频英文短句*

![图 A-23  B2 题组说明](images/figure-23.png)

*图 A-23  B2 题组说明*

![图 A-24  B2-Q1 中文题意](images/figure-24.png)

*图 A-24  B2-Q1 中文题意*

![图 A-25  B2-Q2 题意 + B3 标题](images/figure-25.png)

*图 A-25  B2-Q2 题意 + B3 标题*

![图 A-26  B3-Q1 题意 + B3-Q2 标题](images/figure-26.png)

*图 A-26  B3-Q1 题意 + B3-Q2 标题*

![图 A-27  B3-Q2 题意与考点总结](images/figure-27.png)

*图 A-27  B3-Q2 题意与考点总结*

![图 A-28  B2/B3 追问](images/figure-28.png)

*图 A-28  B2/B3 追问*

![图 A-29  B2/B3 代码说明](images/figure-29.png)

*图 A-29  B2/B3 代码说明*

![图 A-30  B2/B3 口述要点](images/figure-30.png)

*图 A-30  B2/B3 口述要点*

![图 A-31  LRU 题组（与 A8 同源）](images/figure-31.png)

*图 A-31  LRU 题组（与 A8 同源）*

![图 A-32  LRU Q2](images/figure-32.png)

*图 A-32  LRU Q2*

![图 A-33  B6 Q1 题组说明](images/figure-33.png)

*图 A-33  B6 Q1 题组说明*

![图 A-34  B6 Q2](images/figure-34.png)

*图 A-34  B6 Q2*

![图 A-35  C1 Q1 原题](images/figure-35.png)

*图 A-35  C1 Q1 原题*

![图 A-36  C1 Q2 原题](images/figure-36.png)

*图 A-36  C1 Q2 原题*

![图 A-37  C2 Q1 原题](images/figure-37.png)

*图 A-37  C2 Q1 原题*

![图 A-38  C2 Q2 原题](images/figure-38.png)

*图 A-38  C2 Q2 原题*

![图 A-39  C3 Q1 原题](images/figure-39.png)

*图 A-39  C3 Q1 原题*

![图 A-40  C3 Q2 原题](images/figure-40.png)

*图 A-40  C3 Q2 原题*

![图 A-41  C4 原题](images/figure-41.png)

*图 A-41  C4 原题*

![图 A-42  独立复杂度小题 + 出题套路](images/figure-42.png)

*图 A-42  独立复杂度小题 + 出题套路*

![图 A-43  B4 题面](images/figure-43.png)

*图 A-43  B4 题面*

![图 A-44  B4 示例输入](images/figure-44.png)

*图 A-44  B4 示例输入*

![图 A-45  B4 Part 2 示例](images/figure-45.png)

*图 A-45  B4 Part 2 示例*

![图 A-46  B4 约束与思路](images/figure-46.png)

*图 A-46  B4 约束与思路*

![图 A-47  B4 Part 2 思路](images/figure-47.png)

*图 A-47  B4 Part 2 思路*

![图 A-48  B4 追问](images/figure-48.png)

*图 A-48  B4 追问*

![图 A-49  B5 Q1](images/figure-49.png)

*图 A-49  B5 Q1*

![图 A-50  B5 Q1 答案](images/figure-50.png)

*图 A-50  B5 Q1 答案*

![图 A-51  B5 Q2](images/figure-51.png)

*图 A-51  B5 Q2*

![图 A-52  B5 边界](images/figure-52.png)

*图 A-52  B5 边界*

![图 A-53  B5 追问](images/figure-53.png)

*图 A-53  B5 追问*

![图 A-54  B5 变体](images/figure-54.png)

*图 A-54  B5 变体*

![图 A-55  B6 题组与 Q1](images/figure-55.png)

*图 A-55  B6 题组与 Q1*

![图 A-56  B6 Q1 题意](images/figure-56.png)

*图 A-56  B6 Q1 题意*

![图 A-57  B6 Q2](images/figure-57.png)

*图 A-57  B6 Q2*

![图 A-58  B6 追问与复杂度](images/figure-58.png)

*图 A-58  B6 追问与复杂度*
