package org.leetcode.graph;

import org.omg.CORBA.FREE_MEM;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Traverse {

    List<Boolean> onPath;

    boolean hasCycle = false;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        onPath = new ArrayList<>();
        LinkedList<Integer>[] graph = buildGraph(prerequisites);
        for (int i = 0; i < numCourses; i++) {
            traverse(graph, i);
        }
        return hasCycle;
    }

    public void traverse(LinkedList<Integer>[] graph, int node) {
        if (hasCycle) {
            return;
        }
        if (onPath.contains(node)) {
            hasCycle = true;
        }
        onPath.set(node, true);
        for (int nextnode: graph[node]) {
            traverse(graph, nextnode);
        }
        onPath.set(node, false);
    }

    public LinkedList<Integer>[] buildGraph(int[][] map) {
        LinkedList<Integer>[] graph = new LinkedList[map.length];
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

    }
}
