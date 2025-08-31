package com.example.tufsheet191.BinarySearch;

public class NthRoot_Binary {
    public static void main(String[] args) {
        int n = 3, m = 27;
        int ans = NthRoot(n, m);
        System.out.println("The answer is: " + ans);
    }

    private static int NthRoot(int n, int m) {
        int left = 0;
        int right = m;
        while (left <= right) {
            int mid = left + (right - left)/2;
            long midPow = 1;
            for(int i = 0; i < n; i++) {
                midPow *= mid;
                if(midPow > m) break;
            }
            if(midPow == m) return mid;
            else if (midPow < m) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

//    private static int NthRoot(int n, int m) {
//        int left = 0;
//        int right = m;
//        while (left <= right) {
//            int mid = (left + right)/2;
//            if((int)Math.pow(mid, n) == m) return mid;
//            else if ((int)Math.pow(mid, n) < m) left = mid + 1;
//            else right = mid - 1;
//        }
//        return -1;
//    }
//    /**
//     * 🧠 Explanation:
//     * Avoids floating-point imprecision by not using Math.pow().
//     *
//     * Uses long to safely calculate mid^n.
//     *
//     * Proper binary search loop with left <= right.
//     */
}
