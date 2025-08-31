package com.example.tufsheet191.BinaryTreePart_II;

import java.util.LinkedList;
import java.util.Queue;

public class BalancedBinaryTree_LC110 {
    public static void main(String[] args) {
        Integer[] levelOrder = {3, 9, 20, null, null, 15, 7};

        /**
         *           3
         *          / \
         *         9   20
         *            / \
         *          15   7
         *
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        Boolean result = isBalanced(root);//Output: true
        System.out.print("isBalanced: " + result);
        
    }

    public static boolean isBalanced(TreeNode root) {
        if(root == null) return true;
        return false;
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
