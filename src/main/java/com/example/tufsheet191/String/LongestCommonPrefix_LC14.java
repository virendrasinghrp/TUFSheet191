package com.example.tufsheet191.String;

import java.util.Arrays;

public class LongestCommonPrefix_LC14 {
    public static void main(String[] args) {
        String[] strArr1 = {"flower","flow","flight"};// "fl"
        System.out.println("String arr: " + Arrays.toString(strArr1)
                + " | longestCommonPrefix: " + longestCommonPrefix(strArr1));

        String[] strArr2 = {"dog","racecar","car"};// ""
        System.out.println("String arr: " + Arrays.toString(strArr2)
                + " | longestCommonPrefix: " + longestCommonPrefix(strArr2));
    }

    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        if (strs.length == 1) return strs[0];

        StringBuilder longestCommonPrefix = new StringBuilder();
        int index = 0;
        boolean abort = false;

        while (!abort) {
            // Prevent index out of bounds for the first string
            if (index >= strs[0].length()) break;

            char currentChar = strs[0].charAt(index);

            for (int i = 1; i < strs.length; i++) {
                if (index >= strs[i].length() || strs[i].charAt(index) != currentChar) {
                    abort = true;
                    break;
                }
            }

            if (!abort) {
                longestCommonPrefix.append(currentChar);
                index++;
            }
        }

        return longestCommonPrefix.toString();
    }
}
