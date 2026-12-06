# Course Planner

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
