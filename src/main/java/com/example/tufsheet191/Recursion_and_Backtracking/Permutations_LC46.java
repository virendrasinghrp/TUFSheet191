package com.example.tufsheet191.Recursion_and_Backtracking;

import java.util.ArrayList;
import java.util.List;

public class Permutations_LC46 {
    public static void main(String[] args) {
        int nums[] = {1,2,3};
        List<List<Integer>> ls = permute(nums);
        System.out.println("All Permutations are");
        for (int i = 0; i < ls.size(); i++) {
            for (int j = 0; j < ls.get(i).size(); j++) {
                System.out.print(ls.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentComb = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        permuteHelper(nums, currentComb, result, used);
        return result;
    }

    private static void permuteHelper(int[] nums, List<Integer> currentComb, List<List<Integer>> result, boolean[] used) {
        if(currentComb.size() == nums.length){
            result.add(new ArrayList<>(currentComb));
            return;
        }
        for(int i = 0; i < nums.length; i++) {
            if(!used[i]) {
                currentComb.add(nums[i]);
                used[i] = true;
                permuteHelper(nums, currentComb, result, used);
                currentComb.remove(currentComb.size() - 1);
                used[i] = false;
            }
        }
    }
}
