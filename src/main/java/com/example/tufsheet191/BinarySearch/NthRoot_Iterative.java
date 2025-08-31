package com.example.tufsheet191.BinarySearch;

public class NthRoot_Iterative {
    public static void main(String[] args) {
        int n = 3, m = 27;
        int ans = NthRoot(n, m);
        System.out.println("The answer is: " + ans);
    }

    private static int NthRoot(int n, int m) {
        for(int i = 1; i <= m; i++) {
            long value = (long) Math.pow(i, n); // Can also use "Power exponential method"
            if(value == (long)m) return i;
            else if(value > m) break;
        }
        return -1;
    }

//    // Power exponential method:
//    public static long power(int b, int exp) {
//        long  ans = 1;
//        long base = b;
//        while (exp > 0) {
//            if (exp % 2 == 1) {
//                exp--;
//                ans = ans * base;
//            } else {
//                exp /= 2;
//                base = base * base;
//            }
//        }
//        return ans;
//    }

}
