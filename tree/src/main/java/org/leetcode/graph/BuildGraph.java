package org.leetcode.graph;

import java.util.LinkedList;

public class BuildGraph {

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
}
