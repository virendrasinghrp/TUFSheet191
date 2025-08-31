package com.example.tufsheet191.Recursion;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum_LC39 {

    public static void main(String args[]) {
        int candidates[] = {2,3,6,7}; // Output: [[2,2,3],[7]]
        int target = 7;
        List <List<Integer>> ans = combinationSum(candidates, target);
        printAns(ans);
    }
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        helperCombinationSum(0, 0, candidates, target, new ArrayList<>(), result);
        return result;
    }

    public static void helperCombinationSum(int ind, int currSum, int[] candidates, int target,
                                       List<Integer> currList , List<List<Integer>> result) {
        // Base Case: Found a valid combination
        if (currSum == target) {
            result.add(new ArrayList<>(currList));
            return;
        }

        // Base Case: Exceeded the target
        if (currSum > target || ind == candidates.length) return;

        // Include current number
        currList.add(candidates[ind]);
        helperCombinationSum(ind, currSum + candidates[ind], candidates, target, currList, result);  // Same index, can reuse
        currList.remove(currList.size() - 1); // Backtrack

        // Exclude current number, move to next index
        helperCombinationSum(ind + 1, currSum, candidates, target, currList, result);
    }

    static void printAns(List<List<Integer>> ans) {
        System.out.println("The unique subsets are ");
        System.out.println(ans.toString().replace(",", " "));
    }
}
