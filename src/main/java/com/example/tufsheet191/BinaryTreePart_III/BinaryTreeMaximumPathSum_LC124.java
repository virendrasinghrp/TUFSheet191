package com.example.tufsheet191.BinaryTreePart_III;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeMaximumPathSum_LC124 {
    static int maxPath = Integer.MIN_VALUE;

    public static void main(String[] args) {
        Integer[] levelOrder = {-10,9,20,null,null,15,7};
        /**
         *             -10
         *           /    \
         *         9       20
         *                /  \
         *               15   7
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        int result = maxPathSum(root);//Output: 42
        System.out.println("Maximum Path Sum is:  " + result);
    }

    public static int maxPathSum(TreeNode root) {
        helper(root);
        return maxPath;
    }

    public static int helper(TreeNode root) {
        if(root == null) return 0;

        int leftSum = Math.max(0, helper(root.left));
        int rightSum = Math.max(0, helper(root.right));

        maxPath = Math.max(maxPath, root.val + leftSum + rightSum);

        return root.val + Math.max(leftSum, rightSum);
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
