# Course Planner

> **练习类型：修 bug · 环检测。** 对应当前 GCB5 口径中的 *debugging*：修复已有先修关系判断无法识别循环依赖的问题。起始测试有预期失败项。

Decides whether a set of courses can be finished given prerequisite pairs.

`prerequisites[i] = {a, b}` means course `b` must be taken before course `a`.
Courses are numbered `0..n-1`.

## Build and test

```bash
mvn test
```

## Usage

```java
boolean ok = new CoursePlanner().canFinish(4, new int[][]{{1, 0}, {2, 0}, {3, 1}});
```

## Layout

```
src/main/java/com/example/courses/CoursePlanner.java
```

## 中文说明

**题意**：判断课程先修计划能否完成。

**要求**：先修关系构成有向图；有环则返回 `false`，无环返回 `true`。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- a self-loop `{0, 0}` → `false`.

Background and a longer walkthrough: [main notes](../../README.md) §2.14.
