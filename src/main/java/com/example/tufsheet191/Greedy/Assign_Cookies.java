package com.example.tufsheet191.Greedy;

import java.util.Arrays;

public class Assign_Cookies {
    public static void main(String[] args) {
        int[] g = {10,9,8,7};
        int[] s = {5,6,7,8};
        int output = findContentChildren(g, s);
        System.out.println(output);
    }

    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i=0;
        int j=0;
        int count = 0;
        while(i<g.length && j<s.length) {
            if(g[i] <= s[i]) {
                i++;
                j++;
                count++;
            } else {
                j++;
            }
        }
        return count;
    }
}
