package com.example.tufsheet191.Heaps;

import java.util.*;

public class TopKFrequentElements_LC347 {

    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,3};
        int k = 2;

        int[] result = topKFrequent(nums, k);
        System.out.println(Arrays.toString(result));
    }

    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[k];

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[0] - a[0]);

        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            maxHeap.add(new int[]{entry.getValue(), entry.getKey()});
        }

        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll()[1];
        }
        return result;
    }
}
