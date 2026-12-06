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

The result groups duplicate paths. The key identifies the group; it currently
uses the file size and, once content is compared, also includes a content hash.

## Layout

```
src/main/java/com/example/files/
├── Deduper.java
└── FileInfo.java
```

## 中文说明

**题意**：找出内容重复的文件，用于建软链接。

**要求**：只有内容完全相同才算重复；同大小不同内容不能判重。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- two files with the same size but different content → no duplicates.
