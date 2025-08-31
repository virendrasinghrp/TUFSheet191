package com.example.tufsheet191.Recursion_and_Backtracking;

import java.util.*;

public class WordBreak_PrintAllWays {

    // Test it
    public static void main(String[] args) {
        String s = "catsanddog";
        List<String> dict = Arrays.asList("cat", "cats", "and", "sand", "dog");

        List<List<String>> allWays = wordBreak(s, dict);
        List<String> joined = joinResults(allWays);

        System.out.println("All possible ways to segment the string:");
        for (String sentence : joined) {
            System.out.println(sentence);
        }
    }

    public static List<List<String>> wordBreak(String s, List<String> wordDict) {
        List<List<String>> result = new ArrayList<>();
        Set<String> wordSet = new HashSet<>(wordDict);
        backtrack(0, s, wordSet, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int start, String s, Set<String> wordSet,
                                  List<String> path, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String prefix = s.substring(start, end);
            if (wordSet.contains(prefix)) {
                path.add(prefix);
                backtrack(end, s, wordSet, path, result);
                path.remove(path.size() - 1); // backtrack
            }
        }
    }

    // Optional helper to convert list of words into joined sentences
    public static List<String> joinResults(List<List<String>> combinations) {
        List<String> sentences = new ArrayList<>();
        for (List<String> list : combinations) {
            sentences.add(String.join(" ", list));
        }
        return sentences;
    }
}
