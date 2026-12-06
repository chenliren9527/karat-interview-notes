# Entry / Exit Tracker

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

- two concurrent exits for the same employee → only one returns `true`.
