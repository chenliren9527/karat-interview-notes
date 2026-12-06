package com.example.files;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DeduperTest {

    private final Deduper deduper = new Deduper();

    @Test
    void groupsIdenticalFiles() {
        List<FileInfo> files = List.of(
                new FileInfo("/a/one.txt", 5, "hello"),
                new FileInfo("/b/two.txt", 5, "hello"));

        assertThat(deduper.findDuplicates(files)).hasSize(1);
    }

    @Test
    void ignoresSameSizeDifferentContent() {
        List<FileInfo> files = List.of(
                new FileInfo("/a/one.txt", 5, "hello"),
                new FileInfo("/b/two.txt", 5, "world"));

        assertThat(deduper.findDuplicates(files)).isEmpty();
    }
}
