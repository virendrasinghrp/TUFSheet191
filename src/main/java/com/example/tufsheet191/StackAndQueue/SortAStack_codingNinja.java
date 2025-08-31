package com.example.tufsheet191.StackAndQueue;

import java.util.Stack;
import java.util.stream.Collectors;

public class SortAStack_codingNinja {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(5);
        stack.push(-2);
        stack.push(9);
        stack.push(-7);
        stack.push(3);

        sortStack(stack);//Output: [9 5 3 -2 -7]

        System.out.println(stack.stream()
                .map(Object::toString)
                .collect(Collectors.joining(", "))
                .toString());
    }

    public static void sortStack(Stack<Integer> stack) {
        if(!stack.isEmpty()) {
            int top = stack.pop();
            sortStack(stack);
            insertInSortedOrder(stack, top);

        }
    }

    private static void insertInSortedOrder(Stack<Integer> stack, int value) {
        if(stack.isEmpty() || stack.peek() >= value) {
            stack.push(value);
            return;
        }

        int top = stack.pop();
        insertInSortedOrder(stack, value);
        stack.push(top);
    }
}
