package com.example.tufsheet191.BinaryTreePart_III;

import java.util.*;

public class ConstructBinaryTreefromPreorderAndInorderTraversal_LC105 {
    public static void main(String[] args) {
        int[] preOrder = {3, 9, 20, 15, 7};
        int[] inOrder = {9, 3, 15, 20, 7};
        /**
         *              3
         *           /    \
         *         9       20
         *                /  \
         *               15   7
         * */

        int[] preOrder2 = {10, 20, 40, 50, 30, 60};
        int[] inOrder2 = {40, 20, 50, 10, 60, 30};
        /**
         *             10
         *           /   \
         *         20     30
         *        / \     /
         *      40   50  60
         * */


        TreeNode result = buildTree(preOrder, inOrder);//Output: [3,9,20,null,null,15,7]
        System.out.print("Generated Tree is:  ");
        traverseTree(result);

        TreeNode result2 = buildTree(preOrder2, inOrder2);//Output: [10, 20, 30, 40, 50, 60]
        System.out.print("Generated Tree is:  ");
        traverseTree(result2);
    }

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i =0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        TreeNode root = buildTree(preorder, 0, preorder.length-1, inorder, 0,
                inorder.length-1, map);
        return root;
    }

    private static TreeNode buildTree(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart,
                                      int inEnd, Map<Integer, Integer> map) {
        if(preStart > preEnd || inStart > inEnd) return null;
        TreeNode root = new TreeNode(preorder[preStart]);
        int inRootIdx = map.get(root.val);
        int numsLeft = inRootIdx-inStart;
        root.left = buildTree(preorder, preStart + 1, preStart+numsLeft, inorder, inStart, inRootIdx-1, map);
        root.right = buildTree(preorder, preStart+numsLeft+1, preEnd, inorder, inRootIdx + 1, inEnd, map);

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
