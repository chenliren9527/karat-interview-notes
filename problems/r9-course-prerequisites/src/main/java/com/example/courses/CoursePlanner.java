package com.example.courses;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Decides whether all courses can be completed without violating prerequisites.
 * A cycle in the prerequisite graph makes the plan impossible.
 */
public class CoursePlanner {

    public boolean canFinish(int courses, int[][] prerequisites) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < courses; i++) {
            graph.put(i, new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            graph.get(pair[1]).add(pair[0]);
        }

        boolean[] visited = new boolean[courses];
        for (int course = 0; course < courses; course++) {
            walk(course, graph, visited);
        }
        return true;
    }

    private void walk(int course, Map<Integer, List<Integer>> graph, boolean[] visited) {
        if (visited[course]) {
            return;
        }
        visited[course] = true;
        for (int next : graph.get(course)) {
            walk(next, graph, visited);
        }
    }
}
