package com.example.tufsheet191.BinarySearchTree;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class InorderSuccessorInBST_LC285 {
    public static void main(String[] args) {
        Integer[] levelOrder = {5, 2, 10, 1, 4, 7, 12};

        /**
         *             5
         *           /   \
         *         2      10
         *       / \     / \
         *      1   4   7   12
         *
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<Integer> result = succPredBST(root, 10);//Output: [7, 12]
        System.out.println("Inorder successor and predecessor are: ");
        result.stream().forEach(x -> System.out.print(x + " "));

        List<Integer> result2 = succPredBST(root, 12);//Output : [10, -1]
        System.out.println("Inorder successor and predecessor are: ");
        result2.stream().forEach(x -> System.out.print(x + " "));
    }

    public static List<Integer> succPredBST(TreeNode root, int key) {
        Integer successor = -1;
        Integer predecessor = -1;

        // Find successor
        TreeNode curr = root;
        while (curr != null) {
            if (curr.val <= key) {
                curr = curr.right;
            } else {
                successor = curr.val;
                curr = curr.left;
            }
        }

        // Find predecessor
        curr = root; // reset pointer
        while (curr != null) {
            if (curr.val >= key) {
                curr = curr.left;
            } else {
                predecessor = curr.val;
                curr = curr.right;
            }
        }

        return List.of(predecessor, successor);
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
