package com.example.tufsheet191.String;

import java.util.Map;

public class RomanToInt {
    /*
     * 1 <= s.length <= 15
     * s contains only the characters ('I', 'V', 'X', 'L', 'C', 'D', 'M').
     * It is guaranteed that s is a valid roman numeral in the range [1, 3999].
     *
     * I can be placed before V (5) and X (10) to mhhekake 4 and 9.
     * X can be placed before L (50) and C (100) to make 40 and 90.
     * C can be placed before D (500) and M (1000) to make 400 and 900.
     *
     * */

    private static final Map<Character, Integer> ROMAN = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000);

    public static void main(String[] args) {
        String roman = "MCMXCIV";
        //Output: 1994
        //Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.
        int integer = romanToInt(roman);
        System.out.println("Roman Number: " + roman + " | Integer number: " + integer);
    }

    public static int romanToInt(String s) {
        int n = s.length();
        int total = 0;

        for(int i = 0; i < n; i++) {
            int curVal = ROMAN.get(s.charAt(i));
            int nextVal = (i + 1 < n) ? ROMAN.get(s.charAt(i + 1)) : 0;
            if (curVal < nextVal) {          // subtractive case
                total -= curVal;
            } else {                         // normal additive case
                total += curVal;
            }
        }
        return total;
    }
}
