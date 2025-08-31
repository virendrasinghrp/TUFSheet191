package com.example.tufsheet191.BinarySearch;

import java.util.Arrays;

public class AggressiveCows_SPOJ_Binary {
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

        while (low <= high) {
            int mid = low + (high - low)/2;
            int cowCount = getCowCount(stalls, mid);
            if(cowCount >= aggCows) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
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
