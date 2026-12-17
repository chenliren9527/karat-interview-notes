# Office Occupancy

> **练习类型：修 bug · 排序/边界。** 对应当前 GCB5 口径中的 *debugging*：修复已有门禁峰值统计对乱序事件及边界顺序处理错误的问题。起始测试有预期失败项。

Computes the maximum number of employees inside the office from badge events.

A `BadgeEvent` is an employee id, a type (`IN` / `OUT`) and a minute of day.
Events are not guaranteed to be ordered.

## Build and test

```bash
mvn test
```

## Usage

```java
int peak = new OccupancyAnalyzer().maxConcurrent(events);
```

## Layout

```
src/main/java/com/example/occupancy/
├── BadgeEvent.java
└── OccupancyAnalyzer.java
```

## 中文说明

**题意**：从门禁事件计算最大同时在场人数。

**要求**：事件可能乱序；同一分钟按“先 IN 后 OUT”处理；空列表返回 0。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- three unsorted events where an `OUT` arrives first, e.g. `(e1, OUT, 5)`, `(e2, IN, 5)`, `(e1, IN, 5)` → under the stated same-minute IN-before-OUT rule the two IN events are counted first, so peak is `2` (the starter returns `1`). The existing test only covers one OUT and one IN in the same minute.

Background and a longer walkthrough: [main notes](../../README.md) §2.15.
