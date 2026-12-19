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
Map<String, List<String>> duplicates = new Deduper().findDuplicates(files);
```

The result groups duplicate paths. The map key identifies a group by content
hash, with file size used only as a cheap pre-filter. Two files are duplicates
only when their bytes are identical; same-size files with different content must
not be grouped. Empty files are skipped because a symlink saves no space.

## Layout

```
src/main/java/com/example/files/
├── Deduper.java
└── FileInfo.java
```
