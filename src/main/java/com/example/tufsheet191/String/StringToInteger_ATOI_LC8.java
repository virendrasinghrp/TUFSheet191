package com.example.tufsheet191.String;

public class StringToInteger_ATOI_LC8 {
    public static void main(String[] args) {
        String s1 = "42"; // 42
        System.out.println("ASCII: " + s1 + " | Integer: " + myAtoi(s1));

        String s2 = " -042"; // -42
        System.out.println("ASCII: " + s2 + " | Integer: " + myAtoi(s2));

        String s3 = "1337c0d3"; // 1337
        System.out.println("ASCII: " + s3 + " | Integer: " + myAtoi(s3));

        String s4 = "0-1"; // 0
        System.out.println("ASCII: " + s4 + " | Integer: " + myAtoi(s4));

        String s5 = "words and 987"; // 0
        System.out.println("ASCII: " + s5 + " | Integer: " + myAtoi(s5));
    }

    public static int myAtoi(String s) {
        boolean isPositive = true;
        boolean skipLeadingSpace = true;
        boolean numberStarted = false;
        StringBuilder number = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            while(s.charAt(i) == ' ' && skipLeadingSpace == true && i < s.length()) {
                i++;
            }
            skipLeadingSpace = false;
            if(i >= s.length()) break;

            if(s.charAt(i) == '-' && numberStarted == false) {
                isPositive = false;
                numberStarted = true;
                continue;
            }
            if(!Character.isDigit(s.charAt(i))) {
                break;
            }
            numberStarted = true;
            number.append(s.charAt(i));
        }

        int result = 0;
        if(!number.isEmpty())
            result = isPositive == true ? Integer.parseInt(number.toString()) : Integer.parseInt(number.toString())*(-1);
        return result;
    }
}
