package com.example.tufsheet191.BinaryTreePart_II;

import java.util.*;

public class BinaryTreeZigzagLevelOrderTraversal_LC103 {
    public static void main(String[] args) {
        Integer[] levelOrder = {3, 9, 20, null, null, 15, 7};

        /**
         *             3
         *           /   \
         *         9      20
         *               / \
         *             15   7
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<List<Integer>> result = zigzagLevelOrder(root);//[[3],[20,9],[15,7]]
        result.stream().forEach(x -> System.out.print(x + " "));
    }

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int count = 0;
        while(!queue.isEmpty()) {
            List<Integer> currlevel = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                currlevel.add(node.val);
                if(node.left != null) queue.offer(node.left);
                if(node.right != null) queue.offer(node.right);
            }
            count++;
            if(count%2 != 0)
                result.add(currlevel);
            else {
                Collections.reverse(currlevel);
                result.add(currlevel);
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
}
