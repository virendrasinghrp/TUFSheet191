package com.example.tufsheet191.BinarySearchTree_II;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class KthSmallestElementInBST_LC230 {
    public static void main(String[] args) {
        Integer[] levelOrder = {3, 1, 4, null, 2};
        /**
         *             3
         *           /   \
         *         1      4
         *          \
         *           2
         *
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        int result = kthSmallest(root, 1);//Output: 1
        System.out.println("kth smallest value is: " + result);


        Integer[] levelOrder2 = {5, 3, 6, 2, 4, null, null, 1};
        /**
         *             5
         *           /   \
         *         3      6
         *       / \
         *      2   4
         *    /
         *   1
         *
         * */
        TreeNode root2 = buildTreeFromLevelOrder(levelOrder2);
        int result2 = kthSmallest(root2, 3);//Output: 3
        System.out.println("kth smallest value is: " + result2);
    }

    public static int kthSmallest(TreeNode root, int k) {
        int[] ktSmallestValue = new int[1];
        int[] counter = new int[1];
        inorder(root, k, counter, ktSmallestValue);
        return ktSmallestValue[0];
    }

    private static void inorder(TreeNode node, int k, int[] counter, int[] ktSmallestValue) {
        if(node == null || counter[0] >= k) return;

        inorder(node.left, k , counter, ktSmallestValue);

        counter[0]++;
        if (counter[0] == k) {
            ktSmallestValue[0] = node.val;
            return;
        }

        inorder(node.right, k, counter, ktSmallestValue);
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
