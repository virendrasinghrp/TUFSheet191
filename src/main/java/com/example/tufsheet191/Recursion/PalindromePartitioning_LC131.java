package com.example.tufsheet191.Recursion;

import java.util.ArrayList;
import java.util.List;

public class PalindromePartitioning_LC131 {
    public static void main(String args[]) {
        String s = "aabb";
        List<List<String>> ans = partition(s);
        int n = ans.size();
        System.out.println("The Palindromic partitions are :-");
        System.out.print(" [ ");
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("[ ");
            for (int j = 0; j < ans.get(i).size(); j++) {
                System.out.print(ans.get(i).get(j) + ", ");
            }
            System.out.print("] ");
        }
        System.out.print("]");
    }

    public static List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> path = new ArrayList<>();
        partitionHelper(0, s, path, result);
        return result;
    }

    public static void partitionHelper(int start, String str, List<String> path, List<List<String>> result) {
        if(start == str.length()) {
            result.add(new ArrayList<>(path));
            return;
        }

        for(int end = start; end < str.length(); end++) {
            if(isPalindrome(str, start, end)){
                path.add(str.substring(start, end + 1));
                partitionHelper(end + 1, str, path, result);
                path.remove(path.size() - 1);
            }
        }
    }

    public static Boolean isPalindrome(String str, int start, int end) {
        while(start < end) {
            if(str.charAt(start) != str.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }
}
