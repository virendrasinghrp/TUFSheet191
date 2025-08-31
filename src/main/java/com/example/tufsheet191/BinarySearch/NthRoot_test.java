package com.example.tufsheet191.BinarySearch;

public class NthRoot_test {
    public static void main(String[] args) {
        int n = 3, m = 27;
        System.out.println("Nth root is: " + NthRoot(n, m)); // Output: 3
    }
    public static int NthRoot(int n, int m) {
        int temp = n;
        float mF = m;
        while(n -1 > 0) {
            mF /= temp;
            n--;
        }
        if(mF%1 == 0) return (int)mF;
        return -1;
    }
}
/**
 * ❌ Bug in Logic:
 * You're dividing m by n repeatedly — but that doesn't help us find the Nth root.
 *
 * You're doing something like:
 * root = 𝑚/𝑛/𝑛/𝑛…
 *
 * But the Nth root means:
 * x^n=m ⇒ x=m^1/n
 *
 * So the base stays constant, and the operation is not repeated division by n, but rather looking for a number x
 * that when multiplied with itself n times gives m.
 *
 * 🔍 Example of Failure:
 * Let’s try your code with n = 3, m = 27:
 *
 * temp = 3, mF = 27
 *
 * mF = 27 / 3 = 9
 *
 * mF = 9 / 3 = 3
 *
 * ✅ Works here by coincidence.
 *
 * But try with n = 2, m = 16:
 *
 * mF = 16 / 2 = 8 → mF % 1 == 0 → returns 8 ❌ (should be 4)
 *
 * So, it fails on this input.
 */