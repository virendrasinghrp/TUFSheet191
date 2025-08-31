package com.example.tufsheet191.Recursion_and_Backtracking;

import java.util.ArrayList;

public class RatInAMaze_GFG {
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

        ArrayList<String> result = new ArrayList<>();
        if(maze[0][0] == 1) findPathHelper(0, 0, maze, new StringBuilder(), result, visited);
        return result;
    }

    private static void findPathHelper(int row, int col, int[][] maze, StringBuilder currPath,
                                       ArrayList<String> result, int[][] visited) {
        if(row == maze.length - 1 && col == maze.length - 1) {
            result.add(currPath.toString());
            return;
        }

        // Downward
        if(row + 1 < maze.length && visited[row + 1][col] == 0 && maze[row + 1][col] == 1) {
            visited[row][col] = 1;
            findPathHelper(row + 1, col, maze, currPath.append("D"), result, visited);
            visited[row][col] = 0;
            currPath.deleteCharAt(currPath.length() - 1);
        }

        // Left
        if(col - 1 >= 0 && visited[row][col - 1] == 0 && maze[row][col - 1] == 1) {
            visited[row][col] = 1;
            findPathHelper(row, col - 1, maze, currPath.append("L"), result, visited);
            visited[row][col] = 0;
            currPath.deleteCharAt(currPath.length() - 1);
        }

        // Right
        if(col + 1 < maze.length && visited[row][col + 1] == 0 && maze[row][col + 1] == 1) {
            visited[row][col] = 1;
            findPathHelper(row, col + 1, maze, currPath.append("R"), result, visited);
            visited[row][col] = 0;
            currPath.deleteCharAt(currPath.length() - 1);
        }

        // upward
        if(row - 1 >= 0 && visited[row - 1][col] == 0 && maze[row - 1][col] == 1) {
            visited[row][col] = 1;
            findPathHelper(row - 1, col, maze, currPath.append("D"), result, visited);
            visited[row][col] = 0;
            currPath.deleteCharAt(currPath.length() - 1);
        }

    }
}
