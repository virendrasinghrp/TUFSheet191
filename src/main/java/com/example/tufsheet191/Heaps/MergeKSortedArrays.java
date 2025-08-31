package com.example.tufsheet191.Heaps;

import java.util.*;

/**
 * Good explaination on:
 * https://medium.com/@amitrajit_bose/merge-k-sorted-arrays-6f9427661e67#:~:text=So%20basically%20you%20put%20all,(nk%20log(nk)).
 */
public class MergeKSortedArrays {
    public static void main(String[] args) {
        int[] arr1 = {10,40,70}, arr2 = {20,50,80}, arr3 = {30,60,90};
//        int[] arr1 = {}, arr2 = {}, arr3 = {};
//        int[] arr1 = {1}, arr2 = {2}, arr3 = {};
//        int[] arr1 = {1}, arr2 = {2,4}, arr3 = {3,5};
//        int[] arr1 = {1,13,27,45}, arr2 = {2}, arr3 = {3,5,11,14,17,19,22};

        List<int[]> list = Arrays.asList(arr1, arr2, arr3);
        List<Integer> result = mergeKSortedArrays(list);
        System.out.println(result);
    }

    private static List<Integer> mergeKSortedArrays(List<int[]> list) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        List<Integer> result = new ArrayList<>();

        int count = 0;
        while(true) {
            for(int[] arr: list) {
                if(count < arr.length)
                    minHeap.add(arr[count]);
            }
            count++;
            if(!minHeap.isEmpty()) {
                result.add(minHeap.poll());
            } else {
                break;
            }
        }
        return result;
    }
}
