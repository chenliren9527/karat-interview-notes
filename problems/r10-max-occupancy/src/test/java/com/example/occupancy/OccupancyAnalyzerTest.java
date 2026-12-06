package com.example.occupancy;

import org.junit.jupiter.api.Test;

import java.util.List;

import static com.example.occupancy.BadgeEvent.Type.IN;
import static com.example.occupancy.BadgeEvent.Type.OUT;
import static org.assertj.core.api.Assertions.assertThat;

class OccupancyAnalyzerTest {

    private final OccupancyAnalyzer analyzer = new OccupancyAnalyzer();

    @Test
    void countsOverlappingVisits() {
        List<BadgeEvent> events = List.of(
                new BadgeEvent("e1", IN, 10),
                new BadgeEvent("e2", IN, 10),
                new BadgeEvent("e1", OUT, 20),
                new BadgeEvent("e2", OUT, 30));

        assertThat(analyzer.maxConcurrent(events)).isEqualTo(2);
    }

    @Test
    void handlesUnsortedEvents() {
        List<BadgeEvent> events = List.of(
                new BadgeEvent("e1", OUT, 5),
                new BadgeEvent("e1", IN, 5));

        assertThat(analyzer.maxConcurrent(events)).isEqualTo(1);
    }
}
