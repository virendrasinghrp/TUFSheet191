package com.example.tufsheet191.BinarySearchTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ConstructBinarySearchTreeFromPreorderTraversal_LC1008 {
    public static void main(String[] args) {
        int[] preorder = {8, 5, 1, 7, 10, 12};
        /**
         *              8
         *           /    \
         *         5      10
         *       /  \      \
         *      1    7     12
         *
         * */

        TreeNode result = bstFromPreorder(preorder);
        //Output: [8,5,10,1,7,null,12]
        System.out.print("Generated Tree is: ");
        traverseTree(result);
    }

//    public static TreeNode bstFromPreorder(int[] preorder) {
//        return buildBST(preorder, 0, preorder.length-1);
//    }
//
//    private static TreeNode buildBST(int[] preorder, int start, int end) {
//        if(start > end) return null;
//        if(start == end) return new TreeNode(preorder[start]);
//
//        TreeNode root = new TreeNode(preorder[start]);
//        int rightStartIndex = start+1;
//        while(rightStartIndex <= end && preorder[rightStartIndex] < preorder[start]) {
//            rightStartIndex++;
//        }
//        root.left = buildBST(preorder, start + 1, rightStartIndex-1);
//        root.right = buildBST(preorder, rightStartIndex, end);
//
//        return root;
//    }

    private static int idx = 0;

    public static TreeNode bstFromPreorder(int[] preorder) {
        return build(preorder, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static TreeNode build(int[] preorder, int lower, int upper) {
        if (idx == preorder.length) return null;

        int val = preorder[idx];
        if (val < lower || val > upper) return null;

        idx++;
        TreeNode root = new TreeNode(val);
        root.left = build(preorder, lower, val);
        root.right = build(preorder, val, upper);
        return root;
    }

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
