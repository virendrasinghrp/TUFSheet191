package com.example.tufsheet191.BinaryTreePart_II;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BoundaryTraversalOfABinaryTree_LC545 {
    public static void main(String[] args) {
        Integer[] levelOrder = {10, 5, 20, 3, 8, 18, 25, null, null, 7, null};
        /**
         *             10
         *           /    \
         *         5       20
         *       / \      /  \
         *      3   8    18   25
         *         /
         *        7
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<Integer> result = boundaryOfBinaryTree(root);//Output: [10, 5, 3, 7, 8, 18, 25, 20]
        result.stream().forEach(x -> System.out.print(x + " "));
    }

    public static List<Integer> boundaryOfBinaryTree(TreeNode root) {
        List<Integer> boundary = new ArrayList<>();
        if (root == null) return boundary;

        if (!isLeaf(root)) boundary.add(root.val);

        addLeftBoundary(root.left, boundary);
        addLeaves(root, boundary);
        addRightBoundary(root.right, boundary);

        return boundary;
    }

    private static boolean isLeaf(TreeNode node) {
        return node.left == null && node.right == null;
    }

    private static void addLeftBoundary(TreeNode node, List<Integer> boundary) {
        while (node != null) {
            if (!isLeaf(node)) boundary.add(node.val);
            node = (node.left != null) ? node.left : node.right;
        }
    }

    private static void addRightBoundary(TreeNode node, List<Integer> boundary) {
        List<Integer> temp = new ArrayList<>();
        while (node != null) {
            if (!isLeaf(node)) temp.add(node.val);
            node = (node.right != null) ? node.right : node.left;
        }
        // Reverse and add
        for (int i = temp.size() - 1; i >= 0; i--) {
            boundary.add(temp.get(i));
        }
    }

    private static void addLeaves(TreeNode node, List<Integer> boundary) {
        if (isLeaf(node)) {
            boundary.add(node.val);
            return;
        }
        if (node.left != null) addLeaves(node.left, boundary);
        if (node.right != null) addLeaves(node.right, boundary);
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
