package com.example.tufsheet191.StackAndQueue_II;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class StockSpanner_LC901 {
    public static void main(String[] args) {
        StockSpanner stockSpanner = new StockSpanner();
        stockSpanner.next(100); // return 1
        stockSpanner.next(80);  // return 1
        stockSpanner.next(60);  // return 1
        stockSpanner.next(70);  // return 2
        stockSpanner.next(60);  // return 1
        stockSpanner.next(75);  // return 4, because the last 4 prices (including today's price of 75) were less than or equal to today's price.
        stockSpanner.next(85);  // return 6
    }
}

class StockSpanner {
    Stack<Integer> stack;
    List<Integer> list;
    public StockSpanner() {
        stack = new Stack<>();
        list = new ArrayList<>();
    }

    public int next(int price) {
        list.add(price);
        int currIndex = list.size()-1;
        int stockSpan = currIndex - getNextGreaterElementIndex(currIndex);
        System.out.println("Stock span is: " + stockSpan);
        return stockSpan;
    }

    public int getNextGreaterElementIndex(int currIndex) {
        while(!stack.isEmpty() && list.get(stack.peek()) <= list.get(currIndex)) {
            stack.pop();
        }

        int ansIndex = -1;
        if(stack.isEmpty()) {
            stack.push(currIndex);
        }
        else {
            ansIndex = stack.peek();
            stack.push(currIndex);
        }
        return ansIndex;
    }
}
