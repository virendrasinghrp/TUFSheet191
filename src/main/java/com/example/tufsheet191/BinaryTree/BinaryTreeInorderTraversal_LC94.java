package com.example.tufsheet191.BinaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeInorderTraversal_LC94 {
    public static void main(String[] args) {
        /**
         * Example 1:
         * Input: root = [1,null,2,3]
         * Output: [1,3,2]
         *
         * Example 2:
         * Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
         * Output: [4,2,6,5,7,1,3,9,8]
         *
         * Example 3:
         * Input: root = []
         * Output: []
         *
         * Example 4:
         * Input: root = [1]
         * Output: [1]
         * */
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
        List<Integer> result = inorderTraversal(root);//Output: [4,2,6,5,7,1,3,9,8]
//        result.stream().forEach(System.out::print);
        result.stream().forEach(val -> System.out.print(val + " "));
    }

    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if(root == null) return result;
        if(root != null) {
            result.addAll(inorderTraversal(root.left));
            result.add(root.val);
            result.addAll(inorderTraversal(root.right));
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

    // Helper function to print inorder traversal
    public static void printInOrder(TreeNode root) {
        if (root == null) return;
        printInOrder(root.left);
        System.out.print(root.val + " ");
        printInOrder(root.right);
    }
}
