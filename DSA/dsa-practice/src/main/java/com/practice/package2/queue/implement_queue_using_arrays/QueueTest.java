package com.practice.package2.queue.implement_queue_using_arrays;

public class QueueTest {
    public static void main(String[] args) {

        MyQueue q = new MyQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue()); // 10
        System.out.println(q.peek());    // 20

        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);
        q.enqueue(70);   // If full: "Queue is Full"

        while (!q.isEmpty()) {
            System.out.print(q.dequeue() + " ");
        }
    }
}
