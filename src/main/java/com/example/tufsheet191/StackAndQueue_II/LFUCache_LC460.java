package com.example.tufsheet191.StackAndQueue_II;

import java.util.HashMap;
import java.util.Map;

public class LFUCache_LC460 {
    public static void main(String[] args) {
        LFUCache lfuCache = new LFUCache(2);
        lfuCache.put(1, 1);
        lfuCache.put(2, 2);
        System.out.println(lfuCache.get(1));
        lfuCache.put(3, 3);
        System.out.println(lfuCache.get(2));
        System.out.println(lfuCache.get(3));
        lfuCache.put(4, 4);
        System.out.println(lfuCache.get(1));
        System.out.println(lfuCache.get(3));
        System.out.println(lfuCache.get(4));
        //Output: [null, null, null, 1, null, -1, 3, null, -1, 3, 4]
        // 1 -1 3 -1 3 4
    }

    private static class LFUCache {

        class Node {
            int key, value, freq;
            Node prev, next;

            Node(int key, int value) {
                this.key = key;
                this.value = value;
                this.freq = 1;
            }
        }

        class DoublyLinkedList {
            Node head, tail;
            int size;

            DoublyLinkedList() {
                head = new Node(0, 0); // dummy head
                tail = new Node(0, 0); // dummy tail
                head.next = tail;
                tail.prev = head;
                size = 0;
            }

            void addNode(Node node) {
                // Add to the front (right after head)
                node.next = head.next;
                node.prev = head;
                head.next.prev = node;
                head.next = node;
                size++;
            }

            void removeNode(Node node) {
                node.prev.next = node.next;
                node.next.prev = node.prev;
                size--;
            }

            Node removeLast() {
                if (size > 0) {
                    Node last = tail.prev;
                    removeNode(last);
                    return last;
                }
                return null;
            }

            boolean isEmpty() {
                return size == 0;
            }
        }

        private final int capacity;
        private int minFreq;
        private final Map<Integer, Node> keyToNode;
        private final Map<Integer, DoublyLinkedList> freqToList;

        public LFUCache(int capacity) {
            this.capacity = capacity;
            this.minFreq = 0;
            this.keyToNode = new HashMap<>();
            this.freqToList = new HashMap<>();
        }

        public int get(int key) {
            if (!keyToNode.containsKey(key)) return -1;
            Node node = keyToNode.get(key);
            updateFreq(node);
            return node.value;
        }

        public void put(int key, int value) {
            if (capacity == 0) return;

            if (keyToNode.containsKey(key)) {
                Node node = keyToNode.get(key);
                node.value = value;
                updateFreq(node);
            } else {
                if (keyToNode.size() == capacity) {
                    DoublyLinkedList minList = freqToList.get(minFreq);
                    Node evicted = minList.removeLast();
                    keyToNode.remove(evicted.key);
                }

                Node newNode = new Node(key, value);
                keyToNode.put(key, newNode);
                freqToList.computeIfAbsent(1, f -> new DoublyLinkedList()).addNode(newNode);
                minFreq = 1;
            }
        }

        private void updateFreq(Node node) {
            int oldFreq = node.freq;
            DoublyLinkedList oldList = freqToList.get(oldFreq);
            oldList.removeNode(node);

            if (oldFreq == minFreq && oldList.isEmpty()) {
                minFreq++;
            }

            node.freq++;
            freqToList.computeIfAbsent(node.freq, f -> new DoublyLinkedList()).addNode(node);
        }
    }
}
