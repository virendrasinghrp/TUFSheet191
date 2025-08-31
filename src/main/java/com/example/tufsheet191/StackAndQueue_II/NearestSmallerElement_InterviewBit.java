package com.example.tufsheet191.StackAndQueue_II;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Stack;
import java.util.stream.Collectors;

public class NearestSmallerElement_InterviewBit {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>(Arrays.asList(4, 5, 2, 10, 8));
        ArrayList<Integer> result = prevSmaller(arrayList); //Output: G = [-1, 4, -1, 2, 2]
        System.out.println(result.stream().map(Objects::toString).collect(Collectors.joining(", ")).toString());
    }

    public static ArrayList<Integer> prevSmaller(ArrayList<Integer> arrayList) {
        ArrayList<Integer> result = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        for (Integer val : arrayList) {
            while(!stack.isEmpty() && stack.peek() > val) {
                stack.pop();
            }
            result.add(stack.isEmpty() ? -1 : stack.peek());
            stack.push(val);
        }
        return result;
    }
}
