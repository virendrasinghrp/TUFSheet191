package com.example.tufsheet191.Recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SubsetSum_using_Recursion {
    public static void main(String[] args) {
        //int[] arr = {2, 3};
        int[] arr = {5,2,1};
        List<Integer> sums = subsetSums(arr);
        System.out.println(sums);  // Output: [0, 2, 3, 5] Output: [0,1,2,3,5,6,7,8]
    }

    private static List<Integer> subsetSums(int[] arr) {
        List<Integer> result = new ArrayList<>();
        helperSubsetSum(0, 0, arr, result);
        Collections.sort(result);
        return result;
    }

    private static void helperSubsetSum(int index, int currsum, int[] arr, List<Integer> result) {
        if(index == arr.length) {
            result.add(currsum);
            return;
        }

        helperSubsetSum(index + 1, currsum + arr[index], arr, result);

        helperSubsetSum(index + 1, currsum, arr, result);

    }
}
