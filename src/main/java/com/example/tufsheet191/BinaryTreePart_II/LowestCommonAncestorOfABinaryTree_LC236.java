package com.example.tufsheet191.BinaryTreePart_II;

import java.util.LinkedList;
import java.util.Queue;

public class LowestCommonAncestorOfABinaryTree_LC236 {
    public static void main(String[] args) {
        Integer[] levelOrder = {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4};

        /**
         *             3
         *           /   \
         *         5      1
         *       / \     / \
         *      6   2   0   8
         *         / \
         *        7   4
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        TreeNode result1 = lowestCommonAncestor(root, root.left, root.right);//Output: 3
        System.out.println("LCA is: " + result1.val);

        TreeNode result2 = lowestCommonAncestor(root, root.left.left, root.left.right.right);//Output: 5
        System.out.println("LCA is: " + result2.val);
        
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) {
            return root; // This node is the lowest common ancestor
        }

        return left != null ? left : right;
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
