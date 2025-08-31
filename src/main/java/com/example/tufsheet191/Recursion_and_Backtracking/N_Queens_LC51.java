package com.example.tufsheet191.Recursion_and_Backtracking;

import java.util.ArrayList;
import java.util.List;

public class N_Queens_LC51 {
    public static void main(String args[]) {
        int N = 4;
        List<List<String>> queen = solveNQueens(N);
        int i = 1;
        for (List<String> it: queen) {
            System.out.println("Arrangement " + i++);
            for (String s: it) {
                System.out.println(s);
            }
            System.out.println();
        }
    }

    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        queensHelper(0, board, result);
        return result;
    }
    public static void queensHelper(int col, char[][] board, List<List<String>> result) {
        if(col == board.length) {
            result.add(construct(board));
            return;
        }
        for(int row = 0; row < board.length; row++) {
            if(validate(board, row , col)) {
                board[row][col] = 'Q';
                queensHelper(col + 1, board, result);
                board[row][col] = '.';
            }
        }
    }

    private static boolean validate(char[][] board, int row, int col) {
        int dupRow = row;
        int dupCol = col;

        // Checking the upper-left Diagonal
        while(row >= 0 && col >= 0) {
            if(board[row][col] == 'Q') return false;
            row--;
            col--;
        }

        // Checking the left side in same row
        row = dupRow;
        col = dupCol;
        while(col >= 0) {
            if(board[row][col] == 'Q') return false;
            col--;
        }

        // Checking the lower-left diagonal
        row = dupRow;
        col = dupCol;
        while(row < board.length && col >= 0) {
            if(board[row][col] == 'Q') return false;
            row++;
            col--;
        }
        return true;
    }

    private static List<String> construct(char[][] board) {
        List<String> result = new ArrayList<>();
        for(int i = 0; i< board.length; i++) {
            StringBuilder row = new StringBuilder();
            for(int j = 0; j < board[0].length; j++) {
                row.append(board[i][j]);
            }
            result.add(row.toString());
        }
        return result;
    }

}
