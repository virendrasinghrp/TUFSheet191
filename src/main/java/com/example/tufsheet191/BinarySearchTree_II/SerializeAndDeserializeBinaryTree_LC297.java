package com.example.tufsheet191.BinarySearchTree_II;

import java.util.LinkedList;
import java.util.Queue;

import static com.example.tufsheet191.BinarySearchTree_II.SerializeAndDeserializeBinaryTree_LC297.Codec.inorder;

public class SerializeAndDeserializeBinaryTree_LC297 {
    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);

        Codec ser = new Codec();;
        System.out.print("Orignal Tree: ");
        inorder(root);
        System.out.println();

        String serialized = ser.serialize(root);
        System.out.println("Serialized: " + serialized);

        Codec deser = new Codec();
        TreeNode deserialized = deser.deserialize(serialized);
        System.out.print("Tree after deserialization: ");
        inorder(deserialized);
        System.out.println();
    }

    public static class Codec {

        // Encodes the tree into a single string
        public static String serialize(TreeNode root) {
            // Check if the tree is empty
            if (root == null) {
                return "";
            }

            // Initialize an empty string
            // to store the serialized data
            StringBuilder sb = new StringBuilder();
            // Use a queue for
            // level-order traversal
            Queue<TreeNode> q = new LinkedList<>();
            // Start with the root node
            q.offer(root);

            // Perform level-order traversal
            while (!q.isEmpty()) {
                // Get the front node in the queue
                TreeNode curNode = q.poll();

                // Check if the current node is
                // null and append "#" to the string
                if (curNode == null) {
                    sb.append("#,");
                } else {
                    // Append the value of the
                    // current node to the string
                    sb.append(curNode.val).append(",");
                    // Push the left and right children
                    // to the queue for further traversal
                    q.offer(curNode.left);
                    q.offer(curNode.right);
                }
            }

            // Return the
            // serialized string
            return sb.toString();
        }

        // Decode the encoded
        // data to a tree
        public static TreeNode deserialize(String data) {
            // Check if the
            // serialized data is empty
            if (data.isEmpty()) {
                return null;
            }

            // Use a StringBuilder to
            // tokenize the serialized data
            StringBuilder s = new StringBuilder(data);
            // Read the root value
            // from the serialized data
            int commaIndex = s.indexOf(",");
            String str = s.substring(0, commaIndex);
            s.delete(0, commaIndex + 1);
            TreeNode root = new TreeNode(Integer.parseInt(str));

            // Use a queue for
            // level-order traversal
            Queue<TreeNode> q = new LinkedList<>();
            // Start with the root node
            q.offer(root);

            // Perform level-order traversal
            // to reconstruct the tree
            while (!q.isEmpty()) {
                // Get the front node in the queue
                TreeNode node = q.poll();

                // Read the value of the left
                // child from the serialized data
                commaIndex = s.indexOf(",");
                str = s.substring(0, commaIndex);
                s.delete(0, commaIndex + 1);
                // If the value is not "#", create a new
                // left child and push it to the queue
                if (!str.equals("#")) {
                    TreeNode leftNode = new TreeNode(Integer.parseInt(str));
                    node.left = leftNode;
                    q.offer(leftNode);
                }

                // Read the value of the right child
                // from the serialized data
                commaIndex = s.indexOf(",");
                str = s.substring(0, commaIndex);
                s.delete(0, commaIndex + 1);
                // If the value is not "#", create a
                // new right child and push it to the queue
                if (!str.equals("#")) {
                    TreeNode rightNode = new TreeNode(Integer.parseInt(str));
                    node.right = rightNode;
                    q.offer(rightNode);
                }
            }

            // Return the reconstructed
            // root of the tree
            return root;
        }

        public static void inorder(TreeNode root) {
            if (root == null) {
                return;
            }
            inorder(root.left);
            System.out.print(root.val + " ");
            inorder(root.right);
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
