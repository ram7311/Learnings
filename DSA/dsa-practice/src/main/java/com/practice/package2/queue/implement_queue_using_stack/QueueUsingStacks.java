package com.practice.package2.queue.implement_queue_using_stack;

import java.util.Stack;

public class QueueUsingStacks {

    Stack<Integer> s1 = new Stack<>(); // main stack to push
    Stack<Integer> s2 = new Stack<>(); // helper stack for pop/peek

    // Enqueue: add element to queue
    public void enqueue(int x) {
        s1.push(x);   // always push into s1
    }

    // Dequeue: remove element from queue
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        // If s2 is empty, move all elements from s1 to s2
        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        // Now top of s2 is the front of the queue
        return s2.pop();
    }

    // Peek: return front element without removing
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.peek();
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return s1.isEmpty() && s2.isEmpty();
    }

    // Size of queue
    public int size() {
        return s1.size() + s2.size();
    }

    // Test it
    public static void main(String[] args) {

        QueueUsingStacks q = new QueueUsingStacks();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue()); // 10
        System.out.println(q.peek());    // 20

        q.enqueue(40);

        System.out.println(q.dequeue()); // 20
        System.out.println(q.dequeue()); // 30
        System.out.println(q.dequeue()); // 40

        System.out.println("Empty? " + q.isEmpty());
    }
}