# Entry / Exit Tracker

Tracks who is currently in the office, based on turnstile events.

`enter` is accepted only when the employee is outside; `exit` only when inside.
Rejected events return `false`.

## Concurrency

`enter`, `exit` and `isInside` may be called concurrently for the same or
different employees. For one employee, concurrent `enter` calls must accept
exactly one caller and concurrent `exit` calls must accept exactly one caller.
The tracker is in-memory and does not provide cross-process coordination.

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
