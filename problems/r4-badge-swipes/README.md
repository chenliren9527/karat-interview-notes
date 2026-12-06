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

The value is the first matching window, as minutes of day, sorted ascending.
Input order is not guaranteed; a window may cross midnight.

## Layout

```
src/main/java/com/example/swipes/
├── Swipe.java
└── SwipeAnalyzer.java
```
