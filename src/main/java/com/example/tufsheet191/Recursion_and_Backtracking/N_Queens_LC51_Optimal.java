package com.example.tufsheet191.Recursion_and_Backtracking;

import java.util.ArrayList;
import java.util.List;

public class N_Queens_LC51_Optimal {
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
        int leftRow[] = new int[n];
        int upperDiagonal[] = new int[2 * n - 1];
        int lowerDiagonal[] = new int[2 * n - 1];
        queensHelper(0, board, result, leftRow, lowerDiagonal, upperDiagonal);
        return result;
    }
    public static void queensHelper(int col, char[][] board, List<List<String>> result,
                                    int leftRow[], int lowerDiagonal[], int upperDiagonal[]) {
        if(col == board.length) {
            result.add(construct(board));
            return;
        }
        for(int row = 0; row < board.length; row++) {
            if(leftRow[row] == 0 && lowerDiagonal[row + col] == 0 && upperDiagonal[board.length - 1 + col - row] == 0) {
                board[row][col] = 'Q';
                leftRow[row] = 1;
                lowerDiagonal[row + col] = 1;
                upperDiagonal[board.length - 1 + col - row] = 1;

                queensHelper(col + 1, board, result, leftRow, lowerDiagonal, upperDiagonal);

                board[row][col] = '.';
                leftRow[row] = 0;
                lowerDiagonal[row + col] = 0;
                upperDiagonal[board.length - 1 + col - row] = 0;
            }
        }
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
