package com.example.tufsheet191.BinaryTree;

import java.util.*;

public class PreorderInorderPostorderTraversalsInOneTraversal {
    public static void main(String[] args) {
        Integer[] levelOrder = { 1, 2, 3, 4, 5, 6, 7, null, null, 8, null, null, null, 9, 10};
        /**
         *            1
         *          /   \
         *         2     3
         *        / \   / \
         *       4   5 6   7
         *          /     / \
         *         8     9  10
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<List<Integer>> result = preInPostTraversal(root);
        System.out.println("Preorder: " + result.get(0));
        System.out.println("Inorder: " + result.get(1));
        System.out.println("Postorder: " + result.get(2));
        //Output:
        // Preorder: [1, 2, 4, 5, 8, 3, 6, 7, 9, 10]
        // Inorder: [4, 2, 8, 5, 1, 6, 3, 9, 7, 10]
        // Postorder: [4, 8, 5, 2, 6, 9, 10, 7, 3, 1]
    }

    public static List<List<Integer>> preInPostTraversal(TreeNode root) {
        List<Integer> preOrder = new LinkedList<>();
        List<Integer> inOrder = new LinkedList<>();
        List<Integer> postOrder = new LinkedList<>();
        Stack<Pair<TreeNode, Integer>> stack = new Stack<>();

        stack.push(new Pair<>(root, 1));

        while(!stack.isEmpty()) {
            Pair<TreeNode, Integer> pair = stack.pop();
            TreeNode node = pair.getKey();
            Integer value = pair.getValue();

            if(value == 1) {
                preOrder.add(node.val);
                stack.push(new Pair(node, 2));
                if (node.left != null)
                    stack.push(new Pair(node.left, 1));
            }

            if(value == 2) {
                inOrder.add(node.val);
                stack.push(new Pair(node, 3));
                if(node.right != null)
                    stack.push(new Pair(node.right, 1));
            }

            if (value == 3) {
                postOrder.add(node.val);
            }
        }

        return List.of(preOrder, inOrder, postOrder);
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

    public static class Pair<T, I extends Number> {
        TreeNode node;
        int value;

        public Pair(TreeNode node, int value) {
            this.node = node;
            this.value = value;
        }

        public TreeNode getKey() {
            return node;
        }

        public int getValue() {
            return value;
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
