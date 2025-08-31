package com.example.tufsheet191.Heaps;


import java.util.Collections;
import java.util.PriorityQueue;

public class KthLargestElementInAnArray_LC215_PriorityQueue {
    public static void main(String[] args) {
        int[] nums = {3,2,1,5,6,4};
        int k = 2; // output = 5
        int ans = findKthLargest(nums, k);
        System.out.println("The kth largest element is: " + ans);
    }
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>(Collections.reverseOrder());
        for(int i = 0; i < nums.length; i++) {
            pq.add(nums[i]);
        }

        int kMinusOneelement = k-1;
        while(kMinusOneelement > 0) {
            pq.poll();
            kMinusOneelement--;
        }
        return pq.peek();
    }

}
