package com.example.files;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Deduper {

    public Map<Long, List<String>> findDuplicates(List<FileInfo> files) {
        Map<Long, List<String>> bySize = new HashMap<>();
        for (FileInfo file : files) {
            bySize.computeIfAbsent(file.size(), key -> new ArrayList<>()).add(file.path());
        }
        bySize.values().removeIf(paths -> paths.size() < 2);
        return bySize;
    }
}
