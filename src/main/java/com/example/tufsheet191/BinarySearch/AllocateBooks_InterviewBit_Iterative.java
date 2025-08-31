package com.example.tufsheet191.BinarySearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class AllocateBooks_InterviewBit_Iterative {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(25, 46, 28, 49, 24));
        int n = 5;
        int m = 4;
        int ans = findPages(arr, n, m);
        System.out.println("The answer is: " + ans);
    }

    private static int findPages(ArrayList<Integer> books, int booksCount, int students) {
        if(students > booksCount)
            return -1;
        int low = Collections.max(books);
        int high = books.stream().mapToInt(Integer::intValue).sum();
        for(int pages = low; pages <= high; pages++) {
            if(countStudents(books, pages) == students)
                return pages;
        }
        return low;
    }

    private static int countStudents(ArrayList<Integer> books, int pages) {
        int studentCount = 1;
        int currPages = 0;
        for(int i = 0; i < books.size(); i++) {
            if(currPages + books.get(i) <= pages) {
                currPages += books.get(i);
            } else {
                studentCount++;
                currPages = books.get(i);
            }
        }
        return studentCount;
    }
}
