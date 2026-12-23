package com.practice.package2.linkedlist;

public class NodeTest {
    public static void main(String[] args) {

        Node head = new Node(10);
        Node node2 = new Node(20);
        head.next = node2;
        node2.next = new Node(30);

        print(head);
        System.out.println("\n--------------");
        insertAtBegin(head);
        System.out.println("\n--------------");
        insertAtEnd(head);
        System.out.println("\n--------------");
        insertAtMiddle(head);

    }

    static void print(Node head) {

        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    static void insertAtBegin(Node head){

        Node firstNode = new Node(5);
        firstNode.next = head;

        while (firstNode != null) {
            System.out.print(firstNode.data + " ");
            firstNode = firstNode.next;
        }
    }

    static void insertAtEnd(Node head){

        Node lastNode = new Node(40);
        head.next.next.next = lastNode;

        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    static void insertAtMiddle(Node head){

        Node middleNode = new Node(15);
        middleNode.next = head.next;
        head.next = middleNode;


        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

}
