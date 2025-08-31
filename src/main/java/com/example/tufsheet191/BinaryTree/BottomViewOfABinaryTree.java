package com.example.tufsheet191.BinaryTree;


import java.util.*;

public class BottomViewOfABinaryTree {
    public static void main(String[] args) {
        Integer[] levelOrder = {1, 2, 3, 4, 10, 9, 11, null, 5, null, null, null, null, null, null, null, 6};
        /**
         *                1
         *              /   \
         *            2       3
         *          /   \    /  \
         *        4    10  9    11
         *         \
         *          5
         *           \
         *            6
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<Integer> result = bottomView(root);//Output:  [4, 5, 6, 3, 11]
        result.stream().forEach(val -> System.out.print(val + " "));
        
    }

    private static List<Integer> bottomView (TreeNode root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) {
            return result; // Return empty list if tree is empty
        }

        Queue<Pair<TreeNode, Integer>> queue = new LinkedList<>();
        queue.offer(new Pair<>(root, 0));

        Map<Integer, Integer> map = new TreeMap<>(); // <-- FIXED

        while(!queue.isEmpty()) {
            Pair<TreeNode, Integer> pair = queue.poll();
            TreeNode currentNode = pair.getKey();
            int horizontalDistance = pair.getValue();

            map.put(horizontalDistance, currentNode.val);

            // Add left child to queue
            if(currentNode.left != null) {
                queue.offer(new Pair<>(currentNode.left, horizontalDistance - 1));
            }

            // Add right child to queue
            if(currentNode.right != null) {
                queue.offer(new Pair<>(currentNode.right, horizontalDistance + 1));
            }

        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            result.add(entry.getValue());
        }

        return result;
    }

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static class Pair<T, I extends Number> {
        TreeNode node;
        int value;

        public Pair(TreeNode node, int value) {
            this.node = node;
            this.value = value;
        }

        public TreeNode getKey() {
            return node;
        }

        public int getValue() {
            return value;
        }
    }

    // Build tree from level order array
    public static TreeNode buildTreeFromLevelOrder(Integer[] input) {
        if (input == null || input.length == 0 || input[0] == null) return null;

        TreeNode root = new TreeNode(input[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (i < input.length) {
            TreeNode current = queue.poll();

            if (i < input.length && input[i] != null) {
                current.left = new TreeNode(input[i]);
                queue.offer(current.left);
            }
            i++;

            if (i < input.length && input[i] != null) {
                current.right = new TreeNode(input[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }
}
