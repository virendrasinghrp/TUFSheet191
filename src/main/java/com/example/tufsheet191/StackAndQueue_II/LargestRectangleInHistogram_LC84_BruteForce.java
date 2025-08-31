package com.example.tufsheet191.StackAndQueue_II;

public class LargestRectangleInHistogram_LC84_BruteForce {

    public static void main(String[] args) {
        int[] heights = {2,1,5,6,2,3};
        int result = largestRectangleArea(heights);
        System.out.println("Largest rectangle area is: " + result);
    }

    public static int largestRectangleArea(int[] heights) {
        int maxArea = 0;

        for (int i = 0; i < heights.length; i++) {
            int minHeight = Integer.MAX_VALUE;
            System.out.println(String.format("Iteration %s, Height is: %s", i, heights[i]));
            for (int j = i; j < heights.length; j++) {
                minHeight = Math.min(minHeight, heights[j]);
                maxArea = Math.max(maxArea, minHeight*(j-i+1));
                System.out.println(String.format("Iteration %s, %s, minHeight is: %s. And maxArea is: %s", i, j, minHeight, maxArea));
            }
        }
        return maxArea;
    }
}
