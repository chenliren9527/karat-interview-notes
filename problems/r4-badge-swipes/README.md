# Badge Swipe Analyzer

> **练习类型：修 bug · 时间边界。** 对应当前 GCB5 口径中的 *debugging*：修复已有滑窗统计对跨午夜场景的遗漏。起始测试有预期失败项。

Detects suspicious badge activity from turnstile readers.

A swipe is an employee id and a minute of day (`0`–`1439`). The analyzer reports
employees with at least three swipes inside a 60-minute window.

## Build and test

```bash
mvn test
```

## Usage

```java
Map<String, List<Integer>> suspicious = new SwipeAnalyzer().findSuspicious(swipes);
```

The value is the three matching swipe minutes, sorted ascending (a window may cross
midnight). If several windows match, report the earliest one on the clock face.
Input order is not guaranteed.

## Layout

```
src/main/java/com/example/swipes/
├── Swipe.java
└── SwipeAnalyzer.java
```

Background and a longer walkthrough: [main notes](../../README.md) §2.9.

## 中文说明

**题意**：识别 60 分钟内三次刷卡的员工，窗口可能跨午夜。

**要求**：返回最早命中的三次分钟数，升序；恰好 60 分钟算命中，61 分钟不算。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- a window that crosses midnight and is exactly 60 minutes wide, e.g. `1430, 10, 50` → `[10, 50, 1430]` is flagged; widening it to 61 minutes (e.g. `1430, 10, 51`) → no hit. (The existing tests cover ordinary triples and one easy cross-midnight example; this adds the crossing boundary.)
