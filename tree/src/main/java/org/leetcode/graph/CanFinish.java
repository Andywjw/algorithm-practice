package org.leetcode.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CanFinish {
    int[] onPath;
    boolean[] visited;

    boolean hasCycle = false;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        onPath = new int[numCourses];
        visited = new boolean[numCourses];
        LinkedList<Integer>[] graph = buildGraph(prerequisites, numCourses);
        for (int i = 0; i < numCourses; i++) {
            traverse(graph, i);
        }
        return !hasCycle;
    }

    public void traverse(LinkedList<Integer>[] graph, int node) {
        if (hasCycle) {
            return;
        }
        if (onPath[node] == 1) {
            hasCycle = true;
            return;
        }
        if (visited[node]) {
            // 不用再重复遍历已遍历过的节点
            return;
        }
        onPath[node] = 1;
        visited[node] = true;
        for (int nextnode: graph[node]) {
            traverse(graph, nextnode);
        }
        onPath[node] = 0;
    }

    public LinkedList<Integer>[] buildGraph(int[][] map, int num) {
        LinkedList<Integer>[] graph = new LinkedList[num];
        for (int i = 0; i < num; i++) {
            graph[i] = new LinkedList<>();
        }
        for (int i = 0; i < map.length; i++) {
            int[] mapI = map[i];
            if (mapI.length == 0) {
                continue;
            }
            LinkedList<Integer> graphI = graph[mapI[0]];
            for (int j = 1; j < mapI.length; j++) {
                graphI.add(mapI[j]);
            }
        }
        return graph;
    }

    public static void main(String[] args) {
        CanFinish canFinish = new CanFinish();
        int[][] graph = new int[][]{{1,0},{0,1}};
        boolean b = canFinish.canFinish(2, graph);
        System.out.println(b);
    }
}
