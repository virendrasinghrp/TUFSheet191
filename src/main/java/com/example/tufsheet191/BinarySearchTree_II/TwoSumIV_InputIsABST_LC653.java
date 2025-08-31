package com.example.tufsheet191.BinarySearchTree_II;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class TwoSumIV_InputIsABST_LC653 {
    public static void main(String[] args) {
        Integer[] levelOrder = {5,3,6,2,4,null,7};
        /**
         *             5
         *           /   \
         *         3      6
         *       /  \      \
         *      2    4      7
         *
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        Boolean result = findTarget(root, 9);//Output: true
        System.out.println("kth smallest value is: " + result);

        Boolean result2 = findTarget(root, 28);//Output: false
        System.out.println("kth smallest value is: " + result2);
    }

    public static boolean findTarget(TreeNode root, int k) {
        if (root == null) return false;

        BSTIterator leftIter = new BSTIterator(root, true);   // smallest → largest
        BSTIterator rightIter = new BSTIterator(root, false); // largest → smallest

        int leftVal = leftIter.next();
        int rightVal = rightIter.next();

        while (leftVal < rightVal) { // stop when iterators cross
            int sum = leftVal + rightVal;
            if (sum == k) return true;
            if (sum < k) {
                if (leftIter.hasNext()) leftVal = leftIter.next();
                else break;
            } else {
                if (rightIter.hasNext()) rightVal = rightIter.next();
                else break;
            }
        }
        return false;
    }

    public static class BSTIterator {
        private Stack<TreeNode> stack = new Stack<>();
        private boolean reverse;

        public BSTIterator(TreeNode root, boolean isReverse) {
            this.reverse = isReverse;
            pushAll(root);
        }

        // Get next smallest (if forward = true) or largest (if forward = false)
        public int next() {
            TreeNode node = stack.pop();
            if (reverse) {
                pushAll(node.right);
            } else {
                pushAll(node.left);
            }
            return node.val;
        }

        public boolean hasNext() {
            return !stack.isEmpty();
        }

        private void pushAll(TreeNode node) {
            while (node != null) {
                stack.push(node);
                node = reverse ? node.left : node.right;
            }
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
