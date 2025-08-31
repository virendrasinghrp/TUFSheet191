package com.example.tufsheet191.BinarySearchTree;

import java.util.LinkedList;
import java.util.Queue;

public class ValidateBinarySearchTree_LC98 {
    public static void main(String[] args) {
        Integer[] levelOrder = {2, 1, 3};
        /**
         *              2
         *           /    \
         *         1       3
         * */
        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        Boolean result = isValidBST(root);
        //Output: true
        System.out.println("isValidBST: " + result);

        Integer[] levelOrder2 = {5, 1, 4, null, null, 3, 6};
        /**
         *              5
         *           /    \
         *         1       4
         *                / \
         *               3   6
         *
         * */
        TreeNode root2 = buildTreeFromLevelOrder(levelOrder2);
        Boolean result2 = isValidBST(root2);
        //Output: false
        System.out.println("isValidBST: " + result2);
        
    }

    public static boolean isValidBST(TreeNode root) {
        return isValidBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static boolean isValidBST(TreeNode root, int minValue, int maxValue) {
        if(root == null) return true;
        if(root.val >= maxValue || root.val <= minValue) return false;
        return isValidBST(root.left, minValue, root.val)
                && isValidBST(root.right, root.val, maxValue);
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
