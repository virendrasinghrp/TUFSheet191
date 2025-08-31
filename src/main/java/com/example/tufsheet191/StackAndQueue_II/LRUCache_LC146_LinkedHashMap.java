package com.example.tufsheet191.StackAndQueue_II;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache_LC146_LinkedHashMap {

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

    private static class LRUCache extends LinkedHashMap<Integer, Integer> {
        private final int capacity;

        private LRUCache(int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
        }

        public int get(int key) {
            return super.getOrDefault(key, -1);
        }

        public void put(int key, int value) {
            super.put(key, value);
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
            return size() > capacity;
        }
    }
}
