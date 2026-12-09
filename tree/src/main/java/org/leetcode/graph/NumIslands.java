package org.leetcode.graph;

import java.util.LinkedList;

public class NumIslands {
    public int x;
    public int y;
    boolean[][] visited;
    public int count;

    public int numIslands(char[][] grid) {
        x = grid.length;
        y = grid[0].length;
        visited = new boolean[x][y];
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                if (grid[i][j] == '1') {
                    if (!visited[i][j]) {
                        count++;
                    }
                    traverse(grid, i, j);
                }
            }
        }
        return count;
    }

    public void traverse(char[][] grid, int x, int y) {
        if (x < 0 || x >= grid.length || y >= grid[0].length || y < 0 || grid[x][y] == '0' || visited[x][y]) {
            return;
        }
        visited[x][y] = true;
        traverse(grid, x+1, y);
        traverse(grid, x-1, y);
        traverse(grid, x, y+1);
        traverse(grid, x, y-1);
    }

    public static void main(String[] args) {
        char[][] grid = new char[][]{
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}};
        char[][] grid2 = new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}};
        NumIslands numIslands = new NumIslands();
        int count = numIslands.numIslands(grid2);
        System.out.println(count);
    }
}
