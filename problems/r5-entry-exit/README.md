# Entry / Exit Tracker

> **练习类型：修 bug · 并发。** 对应当前 GCB5 口径中的 *debugging*：修复已有进出记录器在并发进入时的原子性问题。起始测试有预期失败项。

Tracks who is currently in the office, based on turnstile events.

`enter` is accepted only when the employee is outside; `exit` only when inside.
Rejected events return `false`.

## Build and test

```bash
mvn test
```

## Usage

```java
EntryExitTracker tracker = new EntryExitTracker();
tracker.enter("e1");
tracker.exit("e1");
```

## Layout

```
src/main/java/com/example/access/
└── EntryExitTracker.java
```

Background and a longer walkthrough: [main notes](../../README.md) §2.10.

## 中文说明

**题意**：同一员工的并发进入只能成功一次。

**要求**：`enter` 只有在“不在里面”时成功；`exit` 只有在“在里面”时成功，并发下也不能重复。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- for an employee already inside, reuse the package-private constructor with a mutable map whose `get` waits on a `CyclicBarrier` (the same technique as the existing enter test), then have two threads call `exit` concurrently → exactly one returns `true` and `isInside` is `false`. A barrier only before calling `exit` is not enough to guarantee exposing the old check-then-act race.
