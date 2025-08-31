package com.example.tufsheet191.Recursion;

import java.util.ArrayList;
import java.util.List;

public class PermutationSequence_LC60_Optimal {
    public static void main(String args[]) {
        int n = 3, k = 3;
        String ans = getPermutation(n, k);
        System.out.println("The Kth permutation sequence is " + ans); // Should be "213"
    }
    public static String getPermutation(int n, int k) {
        int fact = 1;
        List<Integer> numbers = new ArrayList<>();
        for(int i = 1; i < n; i++ ) {
            fact *= i;
            numbers.add(i);
        }
        numbers.add(n);
        String ans = "";
        k = k-1;

        while(true) {
            ans += numbers.get(k/fact);
            numbers.remove(k/fact);
            if(numbers.size() == 0) break;
            k = k%fact;
            fact = fact/numbers.size();
        }
        return ans;
    }


}
