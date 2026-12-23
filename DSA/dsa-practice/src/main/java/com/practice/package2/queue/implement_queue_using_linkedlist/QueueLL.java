package com.practice.package2.queue.implement_queue_using_linkedlist;

class QueueLL {

    private Node front;  // front of queue
    private Node rear;   // rear of queue
    private int size;    // track size

    public QueueLL() {
        front = null;
        rear = null;
        size = 0;
    }

    // Enqueue: add element at rear (O(1))
    public void enqueue(int x) {
        Node newNode = new Node(x);

        // If queue is empty
        if (rear == null) {
            front = rear = newNode;
            size++;
            return;
        }

        rear.next = newNode;   // link new node at end
        rear = newNode;        // update rear
        size++;
    }

    // Dequeue: remove element from front (O(1))
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        int value = front.data;
        front = front.next;    // move front forward

        // If queue becomes empty
        if (front == null) {
            rear = null;
        }

        size--;
        return value;
    }

    // Peek: return front element without removing
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return front.data;
    }

    // Check if empty
    public boolean isEmpty() {
        return front == null;
    }

    // Get size
    public int size() {
        return size;
    }

    public static void main(String[] args) {

        QueueLL q = new QueueLL();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue()); // 10
        System.out.println(q.peek());    // 20

        q.enqueue(40);

        System.out.println(q.dequeue()); // 20
        System.out.println(q.dequeue()); // 30
        System.out.println(q.dequeue()); // 40

        System.out.println("Empty? " + q.isEmpty()); // true
    }
}
