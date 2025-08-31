package com.example.tufsheet191.BinarySearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class AllocateBooks_InterviewBit_Binary {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(25, 46, 28, 49, 24));
        int n = 5;
        int m = 4;
        int ans = findPages(arr, n, m);
        System.out.println("The answer is: " + ans);
    }

    private static int findPages(ArrayList<Integer> books, int booksCount, int students) {
        if (booksCount < students)
            return -1;
        int low = Collections.max(books);
        int high = books.stream().mapToInt(Integer::intValue).sum();
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(countStudents(books, mid) == students)
                return mid;
            else if (countStudents(books, mid) > students)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    private static int countStudents(ArrayList<Integer> books, int mid) {
        int studentCount = 1;
        int currPagecount = 0;
        for(int i = 0; i < books.size(); i++) {
            if(currPagecount + books.get(i) <= mid) {
                currPagecount += books.get(i);
            } else {
                studentCount++;
                currPagecount = books.get(i);
            }
        }
        return studentCount;
    }
}
