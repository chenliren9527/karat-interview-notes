package com.example.swipes;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class SwipeAnalyzerTest {

    private final SwipeAnalyzer analyzer = new SwipeAnalyzer();

    @Test
    void flagsThreeSwipesWithinSixtyMinutes() {
        Map<String, List<Integer>> result = analyzer.findSuspicious(List.of(
                new Swipe("e1", 1330),
                new Swipe("e1", 1315),
                new Swipe("e1", 1355)));

        assertThat(result).containsEntry("e1", List.of(1315, 1330, 1355));
    }

    @Test
    void flagsThreeSwipesAcrossMidnight() {
        Map<String, List<Integer>> result = analyzer.findSuspicious(List.of(
                new Swipe("e1", 1430),
                new Swipe("e1", 10),
                new Swipe("e1", 20)));

        assertThat(result).containsEntry("e1", List.of(10, 20, 1430));
    }
}
