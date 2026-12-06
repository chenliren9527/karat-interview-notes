package com.example.occupancy;

import java.util.List;

public class OccupancyAnalyzer {

    public int maxConcurrent(List<BadgeEvent> events) {
        int current = 0;
        int peak = 0;
        for (BadgeEvent event : events) {
            if (event.type() == BadgeEvent.Type.IN) {
                current++;
                peak = Math.max(peak, current);
            } else {
                current--;
            }
        }
        return peak;
    }
}
