package com.example.tufsheet191.StackAndQueue;

import java.util.Stack;

public class ValidParentheses_LC20 {
    public static void main(String[] args) {
        String str1 = "()";
        System.out.println(String.format("Does string: %s contains valid parenthesis: %s", str1,  isValid(str1)));

        String str2 = "()[]{}";
        System.out.println(String.format("Does string: %s contains valid parenthesis: %s", str2,  isValid(str2)));

        String str3 = "(]";
        System.out.println(String.format("Does string: %s contains valid parenthesis: %s", str3,  isValid(str3)));

        String str4 = "([])";
        System.out.println(String.format("Does string: %s contains valid parenthesis: %s", str4,  isValid(str4)));

    }

    public static boolean isValid(String str) {
        Stack<Character> stack = new Stack<>();

        for(char c : str.toCharArray()) {
            if(c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if(stack.isEmpty()) return false;
                char out = stack.pop();
                if ((out == '(' && c == ')') || (out == '[' && c == ']') || (out == '{' && c == '}'))
                    continue;
                else
                    return false;
            }
        }
        return stack.isEmpty();
    }
}
