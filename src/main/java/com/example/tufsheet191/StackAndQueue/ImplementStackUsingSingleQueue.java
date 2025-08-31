package com.example.tufsheet191.StackAndQueue;

import java.util.ArrayDeque;
import java.util.Queue;

public class ImplementStackUsingSingleQueue {
    public static void main(String[] args) {
        MyStack stack = new MyStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println("Peek item: " + stack.top());
        System.out.println("Stack size is: " + stack.size());

        System.out.println("Pop item: " + stack.pop());
        System.out.println("Stack size is: " + stack.size());

        System.out.println("Peek item: " + stack.top());
        System.out.println("Stack size is: " + stack.size());
    }

    private static class MyStack {
        Queue queue;

        public MyStack() {
            queue = new ArrayDeque();
        }

        public void push(int x) {
            queue.offer(x);
            for (int i = 0; i < queue.size() - 1; i++) {
                queue.offer(queue.poll());
            }
        }

        public int pop() {
            return (int) queue.poll();
        }

        public int top() {
            return (int) queue.peek();
        }

        public int size() {
            return queue.size();
        }
    }
}
