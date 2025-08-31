package com.example.tufsheet191.String_Part_II;

public class CountAndSay_LC38 {
    public static void main(String[] args) {
        System.out.println(countAndSay(1)); // "1"
        System.out.println(countAndSay(2)); // RLE of "1" = "11"
        System.out.println(countAndSay(3)); // RLE of "11" = "21"
        System.out.println(countAndSay(4)); // RLE of "21" = "1211"
        System.out.println(runLengthEncoding("3322251")); // RLE of "3322251" = "23321511"
        System.out.println(runLengthEncoding("21"));
    }

    public static String countAndSay(int n) {
        if(n == 1)
            return "1";
        return runLengthEncoding(countAndSay(n-1));
    }

    private static String  runLengthEncoding(String str) {
        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                result.append(count).append(str.charAt(i - 1));
                count = 1;
            }
        }

        // Append the last group
        result.append(count).append(str.charAt(str.length() - 1));
        return result.toString();
    }
}