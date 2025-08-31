package com.example.tufsheet191.Heaps;

import java.util.*;
import java.util.stream.Collectors;

public class MaximumSumCombinations {
    public static void main(String[] args) {
//        //Input 1:
//        int[] A = {3, 2};
//        int[] B = {1, 4};
//        int C = 2; // [7, 6]

        //Input 2:
        int[] A = {1, 4, 2, 3};
        int[] B = {2, 5, 1, 6};
        int C = 4; // [10, 9, 9, 8]

        ArrayList<Integer> result = solve((ArrayList<Integer>) Arrays.stream(A).boxed().collect(Collectors.toList()),
                (ArrayList<Integer>) Arrays.stream(B).boxed().collect(Collectors.toList()), C);

        String output = result.stream().map(Objects::toString).collect(Collectors.joining(", ", "[", "]"));
        System.out.println(String.format("The top %s maximum sum combinations are: %s", C, output));


    }
    public static ArrayList<Integer> solve(ArrayList<Integer> A, ArrayList<Integer> B, int C) {
        Collections.sort(A, Collections.reverseOrder());
        Collections.sort(B, Collections.reverseOrder());

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[0]-a[0]);
        Set<String> visited = new HashSet<>();

        int i=0, j=0;
        maxHeap.add(new int[]{A.get(i) + B.get(j), i, j});
        visited.add(i + "," + j);

        ArrayList<Integer> result = new ArrayList<>();

        while(C--  > 0 && !maxHeap.isEmpty()) {
            int[] top = maxHeap.poll();
            result.add(top[0]);
            int x = top[1];
            int y = top[2];

            // Try (x+1, y)
            if( (x+1) < A.size() && visited.add((x+1) + "," + y)) {
                maxHeap.add(new int[]{A.get(x + 1) + B.get(y), x+1, y});
            }

            // Try (x, y+1)
            if( (y+1) < B.size() && visited.add(x + "," + (y+1))) {
                maxHeap.add(new int[]{A.get(x) + B.get(y+1), x, y+1});
            }
        }
        return result;
    }
}
