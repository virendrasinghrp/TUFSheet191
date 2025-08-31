package com.example.tufsheet191.BinaryTreesMiscellaneous;

import java.util.Collections;
import java.util.PriorityQueue;

public class FindMedianFromDataStream_LC295 {

    public static void main(String[] args) {
        MedianFinder medianFinder = new MedianFinder();
        medianFinder.addNum(1);    // arr = [1]
        medianFinder.addNum(2);    // arr = [1, 2]
        medianFinder.findMedian(); // return 1.5 (i.e., (1 + 2) / 2)
        medianFinder.addNum(3);    // arr[1, 2, 3]
        medianFinder.findMedian(); // return 2.0
    }

    static class MedianFinder {
        private PriorityQueue<Integer> maxHeap; // left half
        private PriorityQueue<Integer> minHeap; // right half

        public MedianFinder() {
            maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // max-heap
            minHeap = new PriorityQueue<>(); // min-heap
        }

        public void addNum(int num) {
            // Step 1: Add to maxHeap (left side)
            maxHeap.offer(num);

            // Step 2: Balance - ensure all left <= all right
            minHeap.offer(maxHeap.poll());

            // Step 3: Balance sizes (maxHeap may have 1 extra)
            if (maxHeap.size() < minHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
        }

        public double findMedian() {
            if (maxHeap.size() == minHeap.size()) {
                System.out.println("Median value is: " + (maxHeap.peek() + minHeap.peek()) / 2.0);
                return (maxHeap.peek() + minHeap.peek()) / 2.0;
            } else {
                System.out.println("Median value is: " + maxHeap.peek());
                return maxHeap.peek();
            }
        }
    }

}
