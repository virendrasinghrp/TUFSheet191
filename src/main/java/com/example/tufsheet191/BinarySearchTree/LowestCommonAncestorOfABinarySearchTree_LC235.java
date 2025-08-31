package com.example.tufsheet191.BinarySearchTree;


import java.util.LinkedList;
import java.util.Queue;

public class LowestCommonAncestorOfABinarySearchTree_LC235 {
    public static void main(String[] args) {
        Integer[] levelOrder = {6, 2, 8, 0, 4, 7, 9, null, null, 3, 5};

        /**
         *             6
         *           /   \
         *         2      8
         *       / \     / \
         *      0   4   7   9
         *         / \
         *        3   5
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        TreeNode result1 = lowestCommonAncestor(root, root.left, root.right);//Output: 6
        System.out.println("LCA is: " + result1.val);

        TreeNode result2 = lowestCommonAncestor(root, root.left, root.left.right.right);//Output: 2
        System.out.println("LCA is: " + result2.val);
    }

//    // Brute Force: O(N) solution
//    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//        if(root == null || root == p || root == q) return root;
//
//        TreeNode left = lowestCommonAncestor(root.left, p, q);
//        TreeNode right = lowestCommonAncestor(root.right, p, q);
//
//        if(left != null && right != null) return root;
//
//        return left != null ? left : right;
//    }

    // Optimal Solution: O(H) solution
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return root;

        int curr = root.val;

        if(curr > p.val && curr > q.val)
            return lowestCommonAncestor(root.left, p, q);

        if(curr < p.val && curr < q.val)
            return lowestCommonAncestor(root.right, p, q);

        return root;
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
