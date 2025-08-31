package com.example.tufsheet191.Recursion;
import java.util.*;

public class SubsetsII_LC90_Optimal_Iterative {
    public static void main(String args[]) {
        int nums[]={1,2,2};
        List<List<Integer>> ans = subsetsWithDup(nums);
        printAns(ans);
    }

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());

        int start = 0, end = 0;

        for (int i = 0; i < nums.length; i++) {
            start = 0;

            // If duplicate, only use subsets created in last step
            if (i > 0 && nums[i] == nums[i - 1]) {
                start = end + 1;
            }

            end = result.size() - 1;

            int size = result.size();
            for (int j = start; j < size; j++) {
                List<Integer> subset = new ArrayList<>(result.get(j));
                subset.add(nums[i]);
                result.add(subset);
            }
        }

        return result;
    }

    static void printAns(List<List<Integer>> ans) {
        System.out.println("The unique subsets are ");
        System.out.println(ans.toString().replace(",", " "));
    }

}
