package com.example.tufsheet191.StackAndQueue;

public class ImplementStackUsingArray {
    public static void main(String[] args) {
        int size = 5;
        CustomStack stack = new CustomStack(size);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println("Peek item: " + stack.peek());
        System.out.println("Stack size is: " + stack.size());

        System.out.println("Pop item: " + stack.pop());
        System.out.println("Stack size is: " + stack.size());

        System.out.println("Peek item: " + stack.peek());
        System.out.println("Stack size is: " + stack.size());


    }

    private static class CustomStack {
        int[] arr;
        int top;
        public CustomStack(int size) {
            arr = new int[size];
            top = -1;
        }

        public void push(int num) {
            if(top == arr.length-1)
                System.out.println("Stack overflow");
            else
                arr[++top] = num;
        }

        public int pop() {
            if(top == -1) {
                System.out.println("Stack is Empty.");
                return Integer.MIN_VALUE;
            }
            return arr[top--];
        }

        public int peek() {
            if(top == -1) {
                System.out.println("Stack is Empty.");
                return Integer.MIN_VALUE;
            }
            return arr[top];
        }

        public int size() {
            return top + 1 ;
        }

    }
}
