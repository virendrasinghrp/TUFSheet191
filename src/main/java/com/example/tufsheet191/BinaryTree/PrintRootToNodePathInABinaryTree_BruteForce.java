package com.example.tufsheet191.BinaryTree;

import java.util.*;

public class PrintRootToNodePathInABinaryTree_BruteForce {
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
        List<Integer> result = rootToNodePathInABinaryTree(root, 7);//Output:[1, 2, 5, 7]
        result.stream().forEach(val -> System.out.print(val + " "));
    }

    public static List<Integer> rootToNodePathInABinaryTree(TreeNode root, Integer targetNode) {
        Stack<Pair<TreeNode, TreeNode>> stack = new Stack<>();
        Map<Integer, TreeNode> map = new HashMap<>();
        stack.push(new Pair<>(root, null));
        while(!stack.isEmpty()) {
            Pair<TreeNode, TreeNode> pair = stack.pop();
            TreeNode node = pair.getKey();
            TreeNode parent = pair.getParent();
            map.put(node.val, parent);
            if(node.left != null) stack.push(new Pair<>(node.left, node));
            if(node.right != null) stack.push(new Pair<>(node.right, node));
        }

        List<Integer> result = new ArrayList<>();
        while(targetNode != null) {
            result.add(targetNode);
            targetNode = map.get(targetNode) != null ? map.get(targetNode).val : null;
        }

        Collections.reverse(result);
        return result;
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
