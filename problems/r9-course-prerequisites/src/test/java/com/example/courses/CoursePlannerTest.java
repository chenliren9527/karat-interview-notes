package com.example.courses;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CoursePlannerTest {

    private final CoursePlanner planner = new CoursePlanner();

    @Test
    void acceptsAValidPlan() {
        assertThat(planner.canFinish(4, new int[][]{{1, 0}, {2, 0}, {3, 1}})).isTrue();
    }

    @Test
    void rejectsACyclicPlan() {
        assertThat(planner.canFinish(2, new int[][]{{1, 0}, {0, 1}})).isFalse();
    }
}
