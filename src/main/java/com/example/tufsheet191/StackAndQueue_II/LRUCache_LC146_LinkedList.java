package com.example.tufsheet191.StackAndQueue_II;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class LRUCache_LC146_LinkedList {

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
    }

    private static class LRUCache {
        private class Node {
            int key, value;
            Node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }


        private static int capacity;
        private static LinkedList<Node> doublyLL;
        private static Map<Integer, Node> map;
        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.doublyLL = new LinkedList<>();
            this.map = new HashMap<>();
        }

        public int get(int key) {
            if (!map.containsKey(key))
                return -1;
            Node node = map.get(key);
            doublyLL.remove(node);
            doublyLL.addFirst(node);
            return node.value;
        }

        public void put(int key, int value) {
            if(map.containsKey(key)) {
                Node node = map.get(key);
                node.value = value;
                doublyLL.remove(node);
                doublyLL.addFirst(node);
            } else {
                if(map.size() == capacity) {
                    Node lru = doublyLL.removeLast();
                    map.remove(lru.key);
                }
                Node newNode = new Node(key, value);
                doublyLL.addFirst(newNode);
                map.put(key, newNode);
            }

        }
    }
}
