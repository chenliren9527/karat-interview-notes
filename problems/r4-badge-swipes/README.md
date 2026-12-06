# Badge Swipe Analyzer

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
