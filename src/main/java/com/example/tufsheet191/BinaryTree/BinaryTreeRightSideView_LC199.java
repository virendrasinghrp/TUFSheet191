package com.example.tufsheet191.BinaryTree;

import java.util.*;

public class BinaryTreeRightSideView_LC199 {
    public static void main(String[] args) {
        Integer[] levelOrder = {1,2,3,4,null,null,null,5};
        /**
         *           1
         *         /   \
         *        2     3
         *       /
         *      4
         *     /
         *    5
         *
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<Integer> result = rightSideView(root);//Output: [1,3,4,5]
        result.stream().forEach(val -> System.out.print(val + " "));
        
    }

    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        dfs(root, 0, result);
        return result;
    }

    private static void dfs(TreeNode node, int depth, List<Integer> result) {
        if(node == null) return;
        if(depth == result.size())
            result.add(node.val);
        dfs(node.right, depth+1, result);
        dfs(node.left, depth+1, result);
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
