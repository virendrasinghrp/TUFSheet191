package com.example.tufsheet191.BinaryTreePart_III;

import java.util.LinkedList;
import java.util.Queue;

public class SymmetricTree_LC101 {
    public static void main(String[] args) {
        Integer[] levelOrder = {1,2,2,3,4,4,3};
        /**
         *              1
         *           /    \
         *         2       2
         *       /  \     /  \
         *      3    4   4    3
         * */

        Integer[] levelOrder2 = {1,2,2,null,3,null,3};
        /**
         *             1
         *           /   \
         *         2      2
         *          \      \
         *           3      3
         * */


        TreeNode root1 = buildTreeFromLevelOrder(levelOrder);
        Boolean result = isSymmetric(root1);//Output: true
        System.out.println("Generated Tree isSymmetric: " + result);

        TreeNode root2 = buildTreeFromLevelOrder(levelOrder2);
        Boolean result2 = isSymmetric(root2);//Output: false
        System.out.println("Generated Tree isSymmetric: " + result2);

    }

    public static boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isSym(root.left, root.right);
    }

    private static boolean isSym(TreeNode leftTree, TreeNode rightTree) {
        if(leftTree == null && rightTree == null) return true;
        if(leftTree == null || rightTree == null) return false;
//        if(leftTree.val != rightTree.val) return false;
        boolean leftSym = isSym(leftTree.left, rightTree.right);
        boolean rightSym = isSym(leftTree.right, rightTree.left);

        return (leftTree.val == rightTree.val) && leftSym && rightSym;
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
