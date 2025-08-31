package com.example.tufsheet191.StackAndQueue_II;

import java.util.HashMap;
import java.util.Map;

public class LRUCache_LC146 {
    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(2);
        lruCache.put(1, 1);
        lruCache.put(2, 2);
        System.out.println(lruCache.get(1));
        lruCache.put(3, 3);
        System.out.println(lruCache.get(2));
        lruCache.put(4, 4);
        System.out.println(lruCache.get(1));
        System.out.println(lruCache.get(3));
        System.out.println(lruCache.get(4));
        //Output: [null, null, null, 1, null, -1, null, -1, 3, 4]
        // 1 -1 -1 3 4
    }

    private static class LRUCache {
        Node head = new Node(0, 0);
        Node tail = new Node(0, 0);

        private class Node {
            int key, value;
            Node prev, next;
            Node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }

        private static int capacity;
        private static Map<Integer, Node> map;
        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.map = new HashMap<>();
            head.next = tail;
            tail.prev = head;
        }

        public int get(int key) {
            if (!map.containsKey(key))
                return -1;
            Node node = map.get(key);
            remove(node);
            addFirst(node);
            return node.value;
        }

        private void addFirst(Node node) {
            map.put(node.key, node);
            node.next = head.next;
            head.next.prev = node;
            node.prev = head;
            head.next = node;
        }

        private void remove(Node node) {
            map.remove(node.key);
            node.prev.next = node.next;
            node.next.prev = node.prev;
            node.prev = null;
            node.next = null;
        }

        public void put(int key, int value) {
            if(map.containsKey(key)) {
                remove(map.get(key));
            }
            if(map.size() == capacity) {
                remove(tail.prev);
            }
            Node newNode = new Node(key, value);
            addFirst(newNode);
        }
    }
}
