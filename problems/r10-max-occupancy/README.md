# Office Occupancy

Computes the maximum number of employees inside the office from badge events.

A `BadgeEvent` is an employee id, a type (`IN` / `OUT`) and a minute of day.
Events are not guaranteed to be ordered.

Events in the same minute are processed with `IN` before `OUT`, so a same-minute
turnaround counts the arriving employee before the departure. Empty input
returns `0`.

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
