package com.example.tufsheet191.BinaryTree;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class VerticalOrderTraversalOfABinaryTree_LC987 {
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

    public static void main(String[] args) {
        Integer[] levelOrder = {1, 2, 3, 4, 10, 9, 11, null, 5, null, null, null, null, null, null, null, 6};
        /**
         *                1
         *              /   \
         *            2       3
         *          /   \    /  \
         *        4    10  9    11
         *         \
         *          5
         *           \
         *            6
         * */

        TreeNode root = buildTreeFromLevelOrder(levelOrder);
        List<List<Integer>> result = verticalOrderTraversal(root);//Output:  [[4],[2, 5], [1, 10, 9, 6],[3],[11]]
        result.stream().forEach(val -> System.out.print(val + " "));
    }

    public static class ThreeValNode<T, I extends Number, I1 extends Number> {
        TreeNode node;
        Integer level;
        Integer depth;

        public ThreeValNode(TreeNode node, Integer level, Integer depth) {
            this.node = node;
            this.level = level;
            this.depth = depth;
        }

        public TreeNode getNode() {
            return node;
        }

        public int getLevel() {
            return level;
        }

        public int getDepth() {
            return depth;
        }
    }

    public static List<List<Integer>> verticalOrderTraversal(TreeNode root) {
        Map<Integer, Map<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        Queue<ThreeValNode<TreeNode, Integer, Integer>> queue = new LinkedList<>();

        queue.offer(new ThreeValNode<>(root, 0, 0));

        while(!queue.isEmpty()) {
            ThreeValNode<TreeNode, Integer, Integer> threeValNode = queue.poll();
            TreeNode node = threeValNode.getNode();
            Integer level = threeValNode.getLevel();
            Integer depth = threeValNode.getDepth();

            if(!map.containsKey(level))
                map.put(level, new TreeMap<>());
            if(!map.get(level).containsKey(depth))
                map.get(level).put(depth, new PriorityQueue<>());
            map.get(level).get(depth).offer(node.val);

            if(node.left != null) queue.offer(new ThreeValNode(node.left, level-1, depth+1));
            if(node.right != null) queue.offer(new ThreeValNode(node.right, level+1, depth+1));
        }

        return map.entrySet().stream()
                .map(columnEntry ->
                        columnEntry.getValue().entrySet().stream()
                                .flatMap(rowEntry -> {
                                    PriorityQueue<Integer> pq = rowEntry.getValue();
                                    List<Integer> sortedValues = new ArrayList<>();
                                    while (!pq.isEmpty()) {
                                        sortedValues.add(pq.poll());
                                    }
                                    return sortedValues.stream();
                                })
                                .collect(Collectors.toList())
                )
                .collect(Collectors.toList());
    }
}
