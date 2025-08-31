package com.example.tufsheet191.BinaryTreePart_II;

import java.util.LinkedList;
import java.util.Queue;

public class SameTree_LC100 {
    public static void main(String[] args) {
        Integer[] levelOrder1 = {1, 2, 3};
        Integer[] levelOrder2 = {1, 2, 3};
        /**
         *             1          1
         *           /   \      /   \
         *         2      3    2      3
         * */
        TreeNode root1 = buildTreeFromLevelOrder(levelOrder1);
        TreeNode root2 = buildTreeFromLevelOrder(levelOrder2);
        boolean result1 = isSameTree(root1, root2);//Output: true
        System.out.println("isSameTree: " + result1);

        Integer[] levelOrder3 = {1, 2};
        Integer[] levelOrder4 = {1, null, 2};
        /**
         *             1          1
         *            /            \
         *           2              2
         * */
        TreeNode root3 = buildTreeFromLevelOrder(levelOrder3);
        TreeNode root4 = buildTreeFromLevelOrder(levelOrder4);
        boolean result2 = isSameTree(root3, root4);//Output: false
        System.out.println("isSameTree: " + result2);
        
    }

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null) return true;
        if(p == null || q == null) return false;

        boolean left = isSameTree(p.left, q.left);
        boolean right = isSameTree(p.right, q.right);

        return (p.val == q.val) && left && right;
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
