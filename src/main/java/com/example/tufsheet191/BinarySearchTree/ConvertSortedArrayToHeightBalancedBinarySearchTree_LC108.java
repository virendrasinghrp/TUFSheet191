package com.example.tufsheet191.BinarySearchTree;

import java.util.*;

public class ConvertSortedArrayToHeightBalancedBinarySearchTree_LC108 {
    public static void main(String[] args) {
        int[] levelOrder = {-10, -3, 0, 5, 9};
        /**
         *              0
         *           /    \
         *        -3       9
         *       /        /
         *     -10       5
         *
         * */

//        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        TreeNode result = sortedArrayToBST(levelOrder);
        //Output: [0,-3,9,-10,null,5]
        //Explanation: [0,-10,5,null,-3,null,9] is also accepted:
        System.out.print("Generated Tree is: ");
        traverseTree(result);
    }

    /**
     *     public TreeNode sortedArrayToBST(int[] nums) {
     *         return buildBST(nums, 0, nums.length - 1);
     *     }
     *
     *     private TreeNode buildBST(int[] nums, int left, int right) {
     *         if (left > right) return null;
     *
     *         int mid = left + (right - left) / 2;
     *         TreeNode root = new TreeNode(nums[mid]);
     *
     *         root.left = buildBST(nums, left, mid - 1);
     *         root.right = buildBST(nums, mid + 1, right);
     *
     *         return root;
     *     }
     * */

    public static TreeNode sortedArrayToBST(int[] nums) {
        if(nums.length == 1) return new TreeNode(nums[0]);
        if(nums.length == 2) return new TreeNode(nums[0], null, new TreeNode(nums[1]));
        int left = 0;
        int right = nums.length;
        int mid = left + (right-left)/2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = sortedArrayToBST(Arrays.copyOfRange(nums, left, mid));
        root.right = sortedArrayToBST(Arrays.copyOfRange(nums, mid + 1, right));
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
