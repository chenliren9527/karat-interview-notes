# File Deduplication

Finds groups of duplicate files so the storage layer can replace them with a
symlink to one copy.

A `FileInfo` is a path, a size in bytes and the file content. Two files are
duplicates only when their content is identical.

## Build and test

```bash
mvn test
```

## Usage

```java
var duplicates = new Deduper().findDuplicates(files);
```

The result groups duplicate paths. The key identifies the group by content — a
content hash, or the content itself, optionally combined with the size.

## Layout

```
src/main/java/com/example/files/
├── Deduper.java
└── FileInfo.java
```
