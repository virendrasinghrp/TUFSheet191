package com.example.tufsheet191.StackAndQueue;

import java.util.Stack;

public class NextGreaterElement_LC503 {
    public static void main(String args[]) {
        int arr[]={5,7,1,2,6,0}; // Output: [7 -1 2 6 7 5]

        int arr2[] = nextGreaterElements(arr);
        System.out.println("The next greater elements are ");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }

    private static int[] nextGreaterElements(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 2*n-1; i >= 0 ; i--) {
            while(!stack.isEmpty() && stack.peek() <= arr[i%n])
                stack.pop();
            if(i < n) {
                if (stack.isEmpty())
                    result[i] = -1;
                else
                    result[i] = stack.peek();
            }
            stack.push(arr[i%n]);
        }
        return result;
    }
}
