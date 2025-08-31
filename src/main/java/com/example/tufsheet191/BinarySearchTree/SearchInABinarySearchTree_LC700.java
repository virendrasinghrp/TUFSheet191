package com.example.tufsheet191.BinarySearchTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class SearchInABinarySearchTree_LC700 {
    public static void main(String[] args) {
        Integer[] levelOrder = {4, 2, 7, 1, 3};
        /**
         *              4
         *           /    \
         *         2       7
         *       /  \
         *      1    3
         *
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        TreeNode result = searchBST(root, 2);//Output: [2, 1, 3]
        System.out.print("Generated Tree is: ");
        traverseTree(result);
        
    }

    // Recursive Solution
    public static TreeNode searchBST(TreeNode root, int val) {
        if (root == null || root.val == val) return root;

        if (val < root.val) {
            return searchBST(root.left, val);
        } else {
            return searchBST(root.right, val);
        }
    }

//    // Iterative Solution
//    public static TreeNode searchBST(TreeNode root, int val) {
//        while (root != null && root.val != val) {
//            root = (val < root.val) ? root.left : root.right;
//        }
//        return root;
//    }

    private static void traverseTree(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()) {
            int size = queue.size();
            for(int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node != null) {
                    result.add(node.val);
                    queue.offer(node.left);
                    queue.offer(node.right);
                } else {
                    result.add(null);
                }
            }
        }

        // ✅ Trim trailing nulls
        int i = result.size() - 1;
        while (i >= 0 && result.get(i) == null) {
            result.remove(i--);
        }


        result.stream().forEach(x -> System.out.print(x + " "));
    }

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode next;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right, TreeNode next) {
            this.val = val;
            this.left = left;
            this.right = right;
            this.next = next;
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
