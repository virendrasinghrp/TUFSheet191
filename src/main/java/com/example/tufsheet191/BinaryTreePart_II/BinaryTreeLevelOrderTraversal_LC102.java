package com.example.tufsheet191.BinaryTreePart_II;

import com.example.tufsheet191.BinaryTree.PrintRootToNodePathInABinaryTree_Optimal;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeLevelOrderTraversal_LC102 {
    public static void main(String[] args) {
        Integer[] levelOrder = {4, 2, 5, 3, null, 7, 6, null, 9, null, null, 8, null, 1};
        /**
         *              4
         *            /   \
         *          2       5
         *         /       / \
         *        3       7   6
         *         \         /
         *          9       8
         *         /
         *        1
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<List<Integer>> result = levelOrder(root);//Output:[ [4],[ 2, 5 ],[ 3, 7, 6],[ 9, 8],[ 1 ]]
        result.stream().forEach(val -> System.out.print(val + " "));
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        if(root == null) return result;

        while(!queue.isEmpty()) {
            List<Integer> currLevel = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                currLevel.add(node.val);
                if(node.left != null) queue.offer(node.left);
                if(node.right != null) queue.offer(node.right);
            }
            result.add(currLevel);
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
