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
