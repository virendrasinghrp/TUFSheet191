package com.example.tufsheet191.LinkedList;

public class Reverse_LL_in_K_groups {
    public static void main(String[] args) {
        Node head = new Node(1,
                new Node(2, new Node(3, new Node(4,
                        new Node(5, new Node(6, new Node(7,
                                new Node(8, new Node(9, new Node(10))))))))));
        Node newHead =  reverseKnodes(head, 3);
        while(newHead != null) {
            System.out.println(newHead.data);
            newHead = newHead.next;
        }
    }

    public static Node reverseKnodes(Node head, int k) {
        Node temp = head;
        Node prevLast = null;
        while(temp != null) {
            Node KthNode = getKthNode(temp, k);
            if(KthNode == null) {
                if(prevLast != null) prevLast.next = temp;
                break;
            }
            Node nextNode = KthNode.next;
            KthNode.next = null;
            Node lastNode = reverseLL(temp);
            if(temp == head) head = lastNode;
            else prevLast.next = KthNode;
            prevLast = temp;
            temp = nextNode;
        }
        return head;
    }

    public static Node getKthNode(Node temp, int k){
        k -= 1;
        while(temp != null && k>0) {
            temp = temp.next;
            k--;
        }
        return temp;
    }

    public static Node reverseLL(Node head){
        Node prev = null;
        Node curr = head;
        while(curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    static class Node {
        int data;
        Node next;

        public Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }

        public Node(int data) {
            this.data = data;
        }
    }
}

