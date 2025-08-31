package com.example.tufsheet191.Heaps;

import java.util.Arrays;

public class MaxHeap {
    public static void main(String[] args) {
//        int[] arr = {0, 3, 4, 7, 10, 9};
        int[] arr = {3, 5, 9, 6, 8, 20, 10, 12, 18, 9};
        buildMaxHeap(arr);
        System.out.println("The max-heap values are as follows: " + Arrays.toString(arr));
    }

    private static void buildMaxHeap(int[] arr) {
        int firstNonLeafIndex = arr.length/2 - 1;
        for(int i = firstNonLeafIndex; i >= 0; i--) {
            maxHeapify(arr, i);
        }
    }

    private static void maxHeapify(int[] arr, int i) {
        int left = 2*i + 1;
        int right = 2*i + 2;

        int largest = i;
        if(left < arr.length && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < arr.length && arr[right] > arr[largest]) {
            largest = right;
        }

        if(i != largest) {
            int temp = arr[largest];
            arr[largest] = arr[i];
            arr[i] = temp;

            maxHeapify(arr, largest);
        }
    }
}
