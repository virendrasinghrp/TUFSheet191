package com.example.tufsheet191.Recursion_and_Backtracking;

import java.util.*;

public class M_Coloring_GFG {
    public static void main(String[] args) {
        int N = 4, M = 3;
        List<Integer>[] G = new ArrayList[N];
        for (int i = 0; i < N; i++) {
            G[i] = new ArrayList<>();
        }
        G[0].add(1);
        G[1].add(0);
        G[1].add(2);
        G[2].add(1);
        G[2].add(3);
        G[3].add(2);
        G[3].add(0);
        G[0].add(3);
        G[0].add(2);
        G[2].add(0);
        int[] color = new int[N];
        boolean ans = graphColoring(G, color, 0, M);
        if (ans == true)
            System.out.println("1");
        else
            System.out.println("0");
    }

    private static boolean graphColoring(List<Integer>[] graph, int[] color, int node, int maxColor) {
        if(node == graph.length)
            return true;
        for(int possibleColor = 1; possibleColor <= maxColor; possibleColor++) {
            if(isValidColor(graph, color, node, possibleColor)) {
                color[node] = possibleColor;
                if(graphColoring(graph, color, node + 1, maxColor))
                    return true;
                color[node] = 0;
            }
        }
        return false;
    }

    private static boolean isValidColor(List<Integer>[] graph, int[] color, int node, int newColor) {
        for(int vertex: graph[node]) {
            if(newColor == color[vertex])
                return false;
        }
        return true;
    }
}
