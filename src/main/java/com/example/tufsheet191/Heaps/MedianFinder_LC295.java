package com.example.tufsheet191.Heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class MedianFinder_LC295 {
    public static void main(String[] args) {
        MedianFinder medianFinderOptimal = new MedianFinder();
        medianFinderOptimal.addNum(1);
        medianFinderOptimal.addNum(2);
        System.out.println("Median of 1, 2 is: " + medianFinderOptimal.findMedian());// Output: 1.5
        medianFinderOptimal.addNum(3);
        System.out.println("Median of 1, 2, 3 is: " + medianFinderOptimal.findMedian());// Output: 2.0
    }

    static class MedianFinder {
        PriorityQueue<Integer> leftMaxHeap;
        PriorityQueue<Integer> rightMinHeap;

        public MedianFinder() {
            leftMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
            rightMinHeap = new PriorityQueue<>();
        }

        public void addNum(int num) {
            leftMaxHeap.offer(num);
            rightMinHeap.offer(leftMaxHeap.poll());
            if(leftMaxHeap.size() < rightMinHeap.size()) {
                leftMaxHeap.offer(rightMinHeap.poll());
            }

        }

        public double findMedian() {
            if(leftMaxHeap.size() > rightMinHeap.size())
                return leftMaxHeap.peek();
            return (leftMaxHeap.peek() + rightMinHeap.peek())/2.0;
        }
    }

}


