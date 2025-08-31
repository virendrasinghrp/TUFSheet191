package com.example.tufsheet191.Recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SubsetSum_using_BitMasking {
    public static void main(String[] args) {
        //int[] arr = {2, 3};
        int[] arr = {5,2,1};
        List<Integer> sums = subsetSums(arr);
        System.out.println(sums);  // Output: [0, 2, 3, 5] Output: [0,1,2,3,5,6,7,8]
    }

    private static List<Integer> subsetSums(int[] arr) {
        int n = arr.length;
        List<Integer> result = new ArrayList<>();

        // Binary shift operators shift all the bits of the input value
        // either to the left or right based on the shift operator.
        //value <operator> <number_of_times>

        /**
         * x << n = x × 2^n
         * 5 << 3 = 5 × 2^3
         * = 5 × 8
         * = 40
         *
         * Similarly,
         * 1 << n = 1x2^n
         * = 2^n
         */
        for(int i = 0; i < (1 << n); i++ ) {
            int sum = 0;
            for(int j = 0; j < n; j++) {
                if((i & (1 << j)) != 0) {
                    sum += arr[j];
                }
            }
            result.add(sum);
        }
        Collections.sort(result);
        return result;
    }
}

/**
 * Check the below code to understand how Bitwise shoft operator works in Java.
 *
 * class Scratch {
 *     public static void main(String[] args) {
 *         int value = 5;
 *         int result = 1 << 5;
 *         System.out.println("result is: " + result);//32
 *
 *         int valu2 = 1;
 *         int result2 = 5 << 1;//00101 => 01010 =
 *         System.out.println("result2 is: " + result2);//10
 *
 *         System.out.println("---------------------------------------------------");
 *         printBinaryNumbers(32);
 *     }
 *
 *     private static void printBinaryNumbers(int n) {
 *         for(int i = 0; i <= n; i++) {
 *             System.out.println("Binary of " + i + " is: " + Integer.toBinaryString(i));
 *         }
 *     }
 * }
 */