package com.example.tufsheet191.StackAndQueue;

import java.util.Stack;

public class ImplementQueueUsingStacks {
    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);

        System.out.println("Peek item: " + queue.peek());
        System.out.println("Queue size is: " + queue.size());

        System.out.println("Dequeue item: " + queue.dequeue());
        System.out.println("Queue size is: " + queue.size());

        System.out.println("Peek item: " + queue.peek());
        System.out.println("Queue size is: " + queue.size());
    }

    private static class MyQueue {
        Stack<Integer> stackIn;
        Stack<Integer> stackOut;

        public MyQueue() {
            stackIn = new Stack<>();
            stackOut = new Stack<>();
        }

        public void enqueue(int x) {
            stackIn.push(x);
        }

        public int dequeue() {
            if(stackOut.size() > 0)
                return stackOut.pop();
            while(!stackIn.empty()) {
                stackOut.push(stackIn.pop());
            }
            return stackOut.pop();
        }

        public int peek() {
            if(stackOut.size() > 0)
                return stackOut.peek();
            while(!stackIn.empty()) {
                stackOut.push(stackIn.pop());
            }
            return stackOut.peek();
        }

        public boolean empty() {
            return stackIn.empty() && stackOut.empty();
        }

        public int size() {
            return stackIn.size() + stackOut.size();
        }
    }
}
