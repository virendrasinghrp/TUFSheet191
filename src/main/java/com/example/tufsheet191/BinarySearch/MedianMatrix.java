package com.example.tufsheet191.BinarySearch;

import java.util.*;

public class MedianMatrix {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 3, 5},
                {2, 6, 9},
                {3, 6, 9}
        };

        int R = 3, C = 3;
        System.out.println("Median is: " + findMedian(matrix, R, C));
    }

    public static int findMedian(int[][] matrix, int R, int C) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int i = 0; i < R; i++) {
            low = Math.min(low, matrix[i][0]);
            high = Math.max(high, matrix[i][C - 1]);
        }

        int desired = (R * C + 1) / 2;

        while (low < high) {
            int mid = (low + high) / 2;
            int count = 0;

            for (int i = 0; i < R; i++) {
                count += countSmallerOrEqual(matrix[i], mid);
            }

            if (count < desired)
                low = mid + 1;
            else
                high = mid;
        }

        return low;
    }

    public static int countSmallerOrEqual(int[] row, int target) {
        int low = 0, high = row.length;
        while (low < high) {
            int mid = (low + high) / 2;
            if (row[mid] <= target) low = mid + 1;
            else high = mid;
        }
        return low; // number of elements ≤ target
    }

}
