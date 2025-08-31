package com.example.tufsheet191.BinaryTreesMiscellaneous;

import java.util.PriorityQueue;

public class KthLargestElementInStream_LC703 {

    public static void main(String[] args) {
        KthLargest kthLargest = new KthLargest(3, new int[]{4, 5, 8, 2});
        System.out.println("Kth Largest value  is: " + kthLargest.add(3)); // return 4
        System.out.println("Kth Largest value  is: " + kthLargest.add(5)); // return 5
        System.out.println("Kth Largest value  is: " + kthLargest.add(10)); // return 5
        System.out.println("Kth Largest value  is: " + kthLargest.add(9)); // return 8
        System.out.println("Kth Largest value  is: " + kthLargest.add(4)); // return 8
    }

    static class KthLargest {
        private PriorityQueue<Integer> minHeap;
        private int k;

        public KthLargest(int k, int[] nums) {
            this.k = k;
            this.minHeap = new PriorityQueue<>();

            // Add all numbers initially
            for (int num : nums) {
                add(num);
            }
        }

        public int add(int val) {
            minHeap.offer(val);
            if (minHeap.size() > k) {
                minHeap.poll(); // remove smallest
            }
//            System.out.println("Kth Largest value  is: " + minHeap.peek());
            return minHeap.peek(); // kth largest
        }
    }
}
