package com.example.tufsheet191.Recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PermutationSequence_LC60 {
    public static void main(String args[]) {
        int n = 3, k = 3;
        String ans = getPermutation(n, k);
        System.out.println("The Kth permutation sequence is " + ans); // Should be "213"
    }
    public static String getPermutation(int n, int k) {
        List<String> result = new ArrayList<>();
        boolean[] used = new boolean[n + 1]; // 1-indexed
        permutationHelper(n, new StringBuilder(), result, used);
        //Collections.sort(result);
        //result.stream().forEach(System.out::println);
        return result.get(k-1);
    }

    private static void permutationHelper(int n, StringBuilder currNum, List<String> result, boolean[] used) {
        if(currNum.length() == n) {
            result.add(currNum.toString());
            return;
        }

        for(int i = 1; i <= n ; i++) {
            if (!used[i]) {
                used[i] = true;
                currNum.append(i);
                permutationHelper(n, currNum, result, used);
                currNum.deleteCharAt(currNum.length() - 1);
                used[i] = false;
            }
        }
    }


}
