package com.example.tufsheet191.BinarySearchTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class PopulatingNextRightPointersInEachNode_LC116 {
    public static void main(String[] args) {
        Integer[] levelOrder = {1, 2, 3, 4, 5, 6, 7};
        /**
         *              1           |           1 --> NULL
         *           /    \         |        /    \
         *         2       3        |      2------>3 --> NULL
         *       /  \     /  \      |    /  \    /  \
         *      4    5   6    7     |   4-->5-->6-->7 --> NULL
         *
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        TreeNode result = connect(root);//Output: [1,#,2,3,#,4,5,6,7,#]
        System.out.print("Generated Tree is: ");
        traverseTree(result);
        
    }

    // Time: O(n) & Space: O(n)
//    public static TreeNode connect(TreeNode root) {
//        if(root == null) return null;
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//        while(!queue.isEmpty()) {
//            int size = queue.size();
//            for(int i = 0; i < size; i++) {
//                TreeNode node = queue.poll();
//                TreeNode next = i < size-1 ? queue.peek() : null;
//                node.next = next;
//
//                if(node.left != null) queue.offer(node.left);
//                if(node.right != null) queue.offer(node.right);
//            }
//        }
//        return root;
//    }

    // Space Optimized O(1) solution
    public static TreeNode connect(TreeNode root) {
        if (root == null) return null;

        TreeNode levelStart = root;

        // Traverse level by level starting from the root
        while (levelStart.left != null) {
            TreeNode curr = levelStart;

            while (curr != null) {
                // Connect left -> right
                curr.left.next = curr.right;

                // Connect right -> next left
                if (curr.next != null) {
                    curr.right.next = curr.next.left;
                }

                curr = curr.next;
            }

            // Move to the next level
            levelStart = levelStart.left;
        }

        return root;
    }

//    // Recursive Solution
//    public static TreeNode connect(TreeNode root) {
//        if (root == null || root.left == null) return root;
//
//        // Connect left -> right
//        root.left.next = root.right;
//
//        // Connect right -> next left (if exists)
//        if (root.next != null) {
//            root.right.next = root.next.left;
//        }
//
//        // Recur on left and right children
//        connect(root.left);
//        connect(root.right);
//
//        return root;
//    }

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
        TreeNode next;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right, TreeNode next) {
            this.val = val;
            this.left = left;
            this.right = right;
            this.next = next;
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
