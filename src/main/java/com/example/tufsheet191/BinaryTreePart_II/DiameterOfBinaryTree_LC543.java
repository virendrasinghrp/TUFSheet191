package com.example.tufsheet191.BinaryTreePart_II;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class DiameterOfBinaryTree_LC543 {
    private static int maxDiameter = 0;

    public static void main(String[] args) {

        Integer[] levelOrder = {1, 2, 3, null, null, 4, 7, 5, null, null, 8, 6, null, null, 9};

        /**
         *           1
         *          / \
         *         2   3
         *            / \
         *           4   7
         *          /     \
         *         5       8
         *        /         \
         *       6           9
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        Integer result = diameterOfBinaryTree(root);//Output: 6
        System.out.print("Max Height of the Binary Tree is: " + result);
        
    }

    public static int diameterOfBinaryTree(TreeNode root) {
        maxDiameter = 0;
        height(root);
        return maxDiameter;
    }

    public static int height(TreeNode node) {
        if(node == null) return 0;

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        // update max diameter at each node
        maxDiameter = Math.max(maxDiameter, leftHeight + rightHeight);

        // return height of this node
        return 1 + Math.max(leftHeight, rightHeight);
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
