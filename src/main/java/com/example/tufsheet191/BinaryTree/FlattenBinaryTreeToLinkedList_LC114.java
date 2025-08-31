package com.example.tufsheet191.BinaryTree;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FlattenBinaryTreeToLinkedList_LC114 {
    public static void main(String[] args) {
        Integer[] levelOrder = {1,2,3,4,5,null,8,null,null,6,7,9};
        /**
         *           1
         *         /   \
         *        2     3
         *       / \     \
         *      4   5     8
         *         / \     \
         *        6   7     9
         *
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        flatten(root);//Output: [4,2,6,5,7,1,3,9,8]
//        result.stream().forEach(System.out::print);
//        result.stream().forEach(val -> System.out.print(val + " "));
        while(root != null) {
            System.out.print(root.val + " ");
            root = root.right;
        }
    }

    public static void flatten(TreeNode root) {
        while(root != null) {
            if(root.left == null) {
                root = root.right;
            } else {
                TreeNode prev = root.left;
                while(prev.right != null) {
                    prev = prev.right;
                }
                prev.right = root.right;
                root.right = root.left;
                root.left = null;
                root = root.right;
            }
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
