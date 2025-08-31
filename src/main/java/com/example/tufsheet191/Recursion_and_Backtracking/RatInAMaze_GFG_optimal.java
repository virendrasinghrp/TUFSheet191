package com.example.tufsheet191.Recursion_and_Backtracking;

import java.util.ArrayList;

public class RatInAMaze_GFG_optimal {
    public static void main(String[] args) {
        int n = 4;
        int[][] a = {{1,0,0,0},{1,1,0,1},{1,1,0,0},{0,1,1,1}};

        ArrayList<String> res = findPath(a, n);
        if (res.size() > 0) {
            for (int i = 0; i < res.size(); i++)
                System.out.print(res.get(i) + " ");
            System.out.println();
        } else {
            System.out.println(-1);
        }
    }

    private static ArrayList<String> findPath(int[][] maze, int n) {
        int[][] visited = new int[n][n];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                visited[i][j] = 0;
            }
        }

        int[] dRow = {1, 0, 0, -1};
        int[] dCol = {0, -1, 1, 0};
        ArrayList<String> result = new ArrayList<>();
        if(maze[0][0] == 1) findPathHelper(0, 0, maze, new StringBuilder(), result, visited, dRow, dCol);
        return result;
    }


    private static void findPathHelper(int row, int col, int[][] maze, StringBuilder currPath,
                                       ArrayList<String> result, int[][] visited, int[] dRow, int[] dCol) {
        if(row == maze.length - 1 && col == maze.length - 1) {
            result.add(currPath.toString());
            return;
        }

        String dir = "DLRU";
        for(int i = 0; i < 4; i ++) {
            int nextRow = row + dRow[i];
            int nextCol = col + dCol[i];
            if(nextRow >= 0 && nextRow < maze.length
                    && nextCol >= 0 && nextCol < maze.length
                    && maze[nextRow][nextCol] == 1
                    && visited[nextRow][nextCol] == 0) {
                visited[row][col] = 1;
                findPathHelper(nextRow, nextCol, maze, currPath.append(dir.charAt(i)), result, visited, dRow, dCol);
                visited[row][col] = 0;
                currPath.deleteCharAt(currPath.length() - 1);
            }

        }

    }

}
