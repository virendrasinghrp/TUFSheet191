package com.example.tufsheet191.BinaryTreePart_III;

import java.util.LinkedList;
import java.util.Queue;

public class RootEqualsSumOfChildren_LC2236 {
    public static void main(String[] args) {
        Integer[] levelOrder = {2, 35, 10, 2, 3, 5, 2};
        /**
         *              2
         *           /    \
         *         35      10
         *       /  \     /  \
         *      2    3   5    2
         * */

        Integer[] levelOrder2 = {45, 35, 10, 30, 5, 8, 2};
        /**
         *             45
         *           /    \
         *         35      10
         *       /  \     /  \
         *     30    5   8    2
         * */


        TreeNode root1 = buildTreeFromLevelOrder(levelOrder);
        Boolean result = checkTree(root1);//Output: false
        System.out.println("Generated Tree satisfies Children Sum property: " + result);

        TreeNode root2 = buildTreeFromLevelOrder(levelOrder2);
        Boolean result2 = checkTree(root2);//Output: true
        System.out.println("Generated Tree satisfies Children Sum property: " + result2);
    }

    public static boolean checkTree(TreeNode root) {
        // If root is null or leaf node, it's valid
        if (root == null || (root.left == null && root.right == null)) return true;

        int leftVal = root.left != null ? root.left.val : 0;
        int rightVal = root.right != null ? root.right.val : 0;

        // Check current node and recurse
        return (root.val == leftVal + rightVal) &&
                checkTree(root.left) &&
                checkTree(root.right);
    }

    public static boolean checkTreeMine(TreeNode root) {
        if(root == null) return true;
        int sum = checkSum(root);
        return sum >= 0;
    }

    private static int checkSum(TreeNode root) {
        if (root == null) return 0;

        int leftSum = checkSum(root.left);
        if(leftSum == -1) return -1;

        int rightSum = checkSum(root.right);
        if(rightSum == -1) return -1;

        if(leftSum + rightSum != root.val && (root.left != null || root.right != null)) return -1;

        return root.val;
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
