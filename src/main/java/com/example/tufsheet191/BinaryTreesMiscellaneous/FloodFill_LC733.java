package com.example.tufsheet191.BinaryTreesMiscellaneous;

import java.util.Arrays;

public class FloodFill_LC733 {
    public static void main(String[] args) {
        int[][] image = {{1,1,1},{1,1,0},{1,0,1}};
        int sr = 1;
        int sc = 1;
        int color = 2;
        int[][] result1 = floodFill(image, sr, sc, color);
        System.out.println("Resulting image is: " + Arrays.deepToString(result1));
        //Output: [[2,2,2],[2,2,0],[2,0,1]]
    }

    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int srcColor = image[sr][sc];
        return dfs(image, sr, sc, srcColor, color);
    }

    private static int[][] dfs(int[][] image, int sr, int sc, int srcColor, int color) {
        while(sr < image.length && sc < image[0].length
                && sr >= 0 && sc >= 0) {
            if (image[sr][sc] == srcColor) {
                image[sr][sc] = color;
            } else {
                return image;
            }
            dfs(image, sr, sc + 1, srcColor, color);
            dfs(image, sr + 1, sc, srcColor, color);
            dfs(image, sr, sc - 1, srcColor, color);
            dfs(image, sr - 1, sc, srcColor, color);
        }
        return image;
    }

}
