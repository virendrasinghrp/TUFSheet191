package com.example.tufsheet191.BinaryTreePart_III;

import java.util.*;

public class ConstructBinaryTreeFromInorderAndPostorderTraversal_LC106 {
    public static void main(String[] args) {
        int[] postOrder = {9,15,7,20,3};
        int[] inOrder = {9, 3, 15, 20, 7};
        /**
         *              3
         *           /    \
         *         9       20
         *                /  \
         *               15   7
         * */

        int[] postOrder2 = {40, 50, 20, 60, 30, 10};
        int[] inOrder2 = {40, 20, 50, 10, 60, 30};
        /**
         *             10
         *           /   \
         *         20     30
         *        / \     /
         *      40   50  60
         * */


        TreeNode result = buildTree(inOrder, postOrder);//Output: [3,9,20,null,null,15,7]
        System.out.print("Generated Tree is:  ");
        traverseTree(result);

        TreeNode result2 = buildTree(inOrder2, postOrder2);//Output: [10, 20, 30, 40, 50, 60]
        System.out.print("Generated Tree is:  ");
        traverseTree(result2);
        
    }

    public static TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        TreeNode root = buildTree(postorder, 0, postorder.length-1, inorder, 0,
                inorder.length-1, map);
        return root;
    }

    private static TreeNode buildTree(int[] postorder, int postStart, int postEnd, int[] inorder, int inStart,
                                      int inEnd, Map<Integer, Integer> map) {
        if(postStart > postEnd || inStart > inEnd) return null;

        TreeNode root = new TreeNode(postorder[postEnd]);
        int inRootIdx = map.get(root.val);
        int numsLeft = inRootIdx - inStart;

        root.left = buildTree(postorder, postStart, postStart+numsLeft-1, inorder, inStart, inRootIdx-1, map);
        root.right = buildTree(postorder, postStart+numsLeft, postEnd-1, inorder, inRootIdx+1, inEnd, map);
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
