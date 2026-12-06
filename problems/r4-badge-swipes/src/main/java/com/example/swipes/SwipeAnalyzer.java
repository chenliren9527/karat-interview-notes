package com.example.swipes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Flags employees who badged in three times within 60 minutes.
 * Times are minutes from midnight (0-1439); input order is not guaranteed.
 */
public class SwipeAnalyzer {

    public Map<String, List<Integer>> findSuspicious(List<Swipe> swipes) {
        Map<String, List<Integer>> byEmployee = new HashMap<>();
        for (Swipe swipe : swipes) {
            byEmployee.computeIfAbsent(swipe.employeeId(), k -> new ArrayList<>())
                    .add(swipe.minuteOfDay());
        }

        Map<String, List<Integer>> result = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : byEmployee.entrySet()) {
            List<Integer> times = new ArrayList<>(entry.getValue());
            Collections.sort(times);

            for (int i = 0; i + 2 < times.size(); i++) {
                if (times.get(i + 2) - times.get(i) <= 60) {
                    result.put(entry.getKey(), List.of(times.get(i), times.get(i + 1), times.get(i + 2)));
                    break;
                }
            }
        }
        return result;
    }
}
