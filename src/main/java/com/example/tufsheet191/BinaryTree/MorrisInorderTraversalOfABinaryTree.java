package com.example.tufsheet191.BinaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class MorrisInorderTraversalOfABinaryTree {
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
        List<Integer> result = morrisInOrderTraversal(root);//Output: [4,2,6,5,7,1,3,9,8]
//        result.stream().forEach(System.out::print);
        result.stream().forEach(val -> System.out.print(val + " "));
//        printMorrisInOrder(root);

    }

    public static List<Integer> morrisInOrderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode curr = root;
        while(curr != null) {
            if(curr.left == null) {
                result.add(curr.val);
                curr = curr.right;
            } else {
                TreeNode prev = curr.left;
                while (prev.right != null && prev.right != curr) {
                    prev = prev.right;
                }

                if(prev.right == null) {
                    prev.right = curr;
                    curr = curr.left;
                } else {
                    prev.right = null;
                    result.add(curr.val);
                    curr = curr.right;
                }
            }
        }
        return result;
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

    public static void printMorrisInOrder(TreeNode root) {
        if (root == null) return;
        printMorrisInOrder(root.left);
        System.out.print(root.val + " ");
        printMorrisInOrder(root.right);
    }
}
