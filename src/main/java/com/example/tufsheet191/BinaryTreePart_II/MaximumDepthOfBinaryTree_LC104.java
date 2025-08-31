package com.example.tufsheet191.BinaryTreePart_II;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class MaximumDepthOfBinaryTree_LC104 {
    public static void main(String[] args) {
        Integer[] levelOrder = {1, 2, 5, null, null, 4, 6, 5};
        /**
         *              1
         *            /   \
         *          2       5
         *                 / \
         *                4   6
         *               /
         *              5
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        Integer result = maxDepth(root);//Output: 4
        System.out.print("Max Height of the Binary Tree is: " + result);
        
    }

    public static int maxDepth(TreeNode root) {
        if(root == null) return 0;
        return  1 + Math.max(maxDepth(root.left), maxDepth(root.right));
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
