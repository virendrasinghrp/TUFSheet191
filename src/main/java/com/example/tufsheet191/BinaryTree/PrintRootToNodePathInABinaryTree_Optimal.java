package com.example.tufsheet191.BinaryTree;

import java.util.*;

public class PrintRootToNodePathInABinaryTree_Optimal {
    public static void main(String[] args) {
        Integer[] levelOrder = {1, 2, 3, 4, 5, null, null, null, null, 6, 7};
        /**
         *            1
         *          /   \
         *         2     3
         *        / \
         *       4   5
         *          / \
         *         6   7
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<Integer> result = rootToNodePathInABinaryTree_optimal(root, 7);//Output:[1, 2, 5, 7]
        result.stream().forEach(val -> System.out.print(val + " "));
    }

    public static List<Integer> rootToNodePathInABinaryTree_optimal(TreeNode root, Integer targetNode) {
        List<Integer> result = new ArrayList<>();
        getPath(root, result, targetNode);
        return result;
    }

    public static boolean getPath(TreeNode root, List<Integer> result, Integer targetNode) {
        if(root == null) return false;
        result.add(root.val);
        if(root.val == targetNode) return true;
        if(getPath(root.left, result, targetNode) || getPath(root.right, result, targetNode))
            return true;
        result.remove(result.size()-1);
        return false;
    }

    public static class Pair<T, T1> {
        TreeNode node;
        TreeNode parent;

        public Pair(TreeNode node, TreeNode parent) {
            this.node = node;
            this.parent = parent;
        }

        public TreeNode getKey() {
            return node;
        }

        public TreeNode getParent() {
            return parent;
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
