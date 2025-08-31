package com.example.tufsheet191.StackAndQueue;

public class ImplementQueueUsingArrays {
    public static void main(String[] args) {
        int size = 5;
        CustomQueue queue = new CustomQueue(size);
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

    private static class CustomQueue {
        int[] arr;
        int front;
        int rear;
        public CustomQueue(int size) {
            arr = new int[size];
            front = -1;
            rear = -1;
        }

        public void enqueue(int num) {
            if(isFull()) {
                System.out.println("Queue is already full.");
            } else {
                if(front == -1)
                    front = 0;
                rear = (rear + 1)%arr.length;
                arr[rear] = num;
            }
        }

        public int dequeue() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return Integer.MIN_VALUE;
            } else {
                int result = arr[front];
                if(front == rear)
                    front = rear = -1;
                else
                    front = (front + 1)%arr.length;
                return result;
            }
        }

        public int peek() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return Integer.MIN_VALUE;
            } else {
                return arr[front];
            }
        }

        public int size() {
            return rear - front + 1 ;
        }

        private boolean isEmpty() {
            return front == -1 && rear == -1;
        }

        private boolean isFull() {
            return (rear + 1)% arr.length == front;
        }

    }
}
