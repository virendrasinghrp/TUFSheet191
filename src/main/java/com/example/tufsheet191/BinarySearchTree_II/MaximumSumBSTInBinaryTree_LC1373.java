package com.example.tufsheet191.BinarySearchTree_II;

import java.util.LinkedList;
import java.util.Queue;

public class MaximumSumBSTInBinaryTree_LC1373 {
    public static void main(String[] args) {
        Integer[] levelOrder = {1,4,3,2,4,2,5,null,null,null,null,null,null,4,6};
        /**
         *            1
         *        /     \
         *       4       3
         *      / \     / \
         *     2   4   2   5
         *                  / \
         *                 4   6
         * */

        maxSum = 0;
        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        int result = maxSumBST(root);//Output: 20 (Maximum sum in a valid Binary search tree is obtained in root node with key equal to 3.)
        System.out.println("Maximum Sum of BST is: " + result);


        Integer[] levelOrder2 = {4,3,null,1,2};
        /**
         *             4
         *           /
         *         3
         *       / \
         *      1   2
         *
         * */
        maxSum = 0;
        TreeNode root2 = buildTreeFromLevelOrder(levelOrder2);
        int result2 = maxSumBST(root2);//Output: 2 (Maximum sum in a valid Binary search tree is obtained in a single root node with key equal to 2.)
        System.out.println("Maximum Sum of BST is: " + result2);

        Integer[] levelOrder3 = {-4,-2,-5};
        /**
         *        -4
         *       /  \
         *     -2   -5
         * */
        maxSum = 0;
        TreeNode root3 = buildTreeFromLevelOrder(levelOrder3);
        int result3 = maxSumBST(root3);//Output: 0 (All values are negatives. Return an empty BST.)
        System.out.println("Maximum Sum of BST is: " + result3);
    }

    private static int maxSum = 0;

    public static int maxSumBST(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    private static NodeValue dfs(TreeNode node) {
        // Base case: null subtree is a valid BST with sum = 0
        if (node == null) {
            return new NodeValue(true, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }

        NodeValue left = dfs(node.left);
        NodeValue right = dfs(node.right);

        // If both subtrees are BSTs and current node respects BST property
        if (left.isBST && right.isBST &&
                node.val > left.max && node.val < right.min) {

            int sum = left.sum + right.sum + node.val;
            maxSum = Math.max(maxSum, sum);

            return new NodeValue(
                    true,
                    Math.min(node.val, left.min),   // update min
                    Math.max(node.val, right.max),  // update max
                    sum
            );
        }

        // If not a BST, return invalid marker
        return new NodeValue(false, 0, 0, 0);
    }

    // Helper class to store information about a subtree
    private static class NodeValue {
        boolean isBST;
        int min;
        int max;
        int sum;

        NodeValue(boolean isBST, int min, int max, int sum) {
            this.isBST = isBST;
            this.min = min;
            this.max = max;
            this.sum = sum;
        }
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
