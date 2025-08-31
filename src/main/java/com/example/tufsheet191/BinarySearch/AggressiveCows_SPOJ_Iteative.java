package com.example.tufsheet191.BinarySearch;

import java.util.Arrays;

/**
 * Aggressive Cows : Detailed Solution
 *
 *
 * Problem Statement: You are given an array 'arr' of size 'n' which denotes the position of stalls.
 * You are also given an integer 'k' which denotes the number of aggressive cows.
 * You are given the task of assigning stalls to 'k' cows such that the minimum distance between any two of them is
 * the maximum possible.
 * Find the maximum possible minimum distance.
 *
 * Examples:
 *
 * Example 1:
 * Input Format: N = 6, k = 4, arr[] = {0,3,4,7,10,9}
 * Result: 3
 * Explanation: The maximum possible minimum distance between any two cows will be 3 when 4 cows are placed at
 * positions {0, 3, 7, 10}. Here the distances between cows are 3, 4, and 3 respectively. We cannot make the
 * minimum distance greater than 3 in any ways.
 */
public class AggressiveCows_SPOJ_Iteative {
    public static void main(String[] args) {
        int[] stalls = {0, 3, 4, 7, 10, 9};
        int k = 4;
        int ans = aggressiveCows(stalls, k);
        System.out.println("The maximum possible minimum distance is: " + ans);
    }

    private static int aggressiveCows(int[] stalls, int aggCows) {
        Arrays.sort(stalls);
        int low = 1;
        int high = stalls[stalls.length - 1] - stalls[0];
        int ans = 0;

        for (int i = low; i <= high; i++) {
            int cowCount = getCowCount(stalls, i);
            if(cowCount >= aggCows)
                ans = i;
            else
                break;
        }
        return ans;
    }

    private static int getCowCount(int[] stalls, int distance) {
        int cowCount = 1;
        int lastPlaced = stalls[0];
        for(int i = 1; i < stalls.length; i++) {
            if(stalls[i] - lastPlaced >= distance){
                cowCount++;
                lastPlaced = stalls[i];
            }
        }
        return cowCount;
    }

}
