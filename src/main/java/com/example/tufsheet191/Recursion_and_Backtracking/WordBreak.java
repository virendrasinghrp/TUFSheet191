package com.example.tufsheet191.Recursion_and_Backtracking;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.*;

public class WordBreak {
    public static void main(String[] args) {
        String s = "applepenapple";
        List<String> wordDict = new ArrayList<>(Arrays.asList("apple","pen"));
        boolean ans = wordBreak(s, wordDict);
        System.out.println("Can the provided string be broken using wordDict words? : " + ans);
    }
    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        return wordBreakHelper(0, s, wordSet);
    }

    private static boolean wordBreakHelper(int start, String str, Set<String> wordSet) {
        if(start == str.length()) {
            return true;
        }
        for(int end = start + 1; end <= str.length(); end++) {
            String prefix = str.substring(start, end);
            if(wordSet.contains(prefix) && wordBreakHelper(end, str, wordSet))
                return true;
        }
        return false;
    }

}
