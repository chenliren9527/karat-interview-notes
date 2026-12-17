# File Deduplication

> **练习类型：修 bug · 误判/哈希。** 对应当前 GCB5 口径中的 *debugging*：修复已有去重逻辑仅按文件大小分组导致的误判。起始测试有预期失败项。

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

## 中文说明

**题意**：找出内容重复的文件，用于建软链接。

**要求**：只有内容完全相同才算重复；同大小不同内容不能判重。实现上建议先按 `size` 粗筛，再对同 size 的文件算内容哈希；空文件跳过，因为软链接省不了空间。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- two empty files with the same content → skipped, not reported as a duplicate group. (The starter groups them by size `0`; the existing same-size/different-content test is already red, so add this distinct boundary after fixing.)

Background and a longer walkthrough: [main notes](../../README.md) §2.16.
