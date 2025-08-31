package com.example.tufsheet191.Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum_II__LC40 {
    public static void main(String args[]) {
        int candidates[] = {10,1,2,7,6,1,5}; // Output: [ [ 1 1 6 ][ 1 2 5 ][ 1 7 ][ 2 6 ] ]
        int target = 8;
        List <List<Integer>> ans = combinationSum2(candidates, target);
        printAns(ans);
    }
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        helperCombinationSum2(0, 0, candidates, target, new ArrayList<>(), result);
        return result;
    }

    public static void helperCombinationSum2(int ind, int currSum, int[] candidates, int target,
                                             List<Integer> currList , List<List<Integer>> result) {
        // Base Case: Found a valid combination
        if (currSum == target) {
            result.add(new ArrayList<>(currList));
            return;
        }

        for(int i = ind; i < candidates.length; i++) {
            if(i > ind && candidates[i] == candidates[i-1])
                continue;
            if (currSum + candidates[i] > target)
                break;

            // Include current number
            currList.add(candidates[i]);
            helperCombinationSum2(i + 1, currSum + candidates[i], candidates, target, currList, result);
            currList.remove(currList.size() - 1); // Backtrack
        }
    }

    static void printAns(List<List<Integer>> ans) {
        System.out.println("The unique subsets are ");
        System.out.println(ans.toString().replace(",", " "));
    }
}
