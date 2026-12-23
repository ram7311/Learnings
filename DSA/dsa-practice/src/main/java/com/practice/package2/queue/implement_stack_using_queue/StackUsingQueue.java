package com.practice.package2.queue.implement_stack_using_queue;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueue {
    private Queue<Integer> q;

    public StackUsingQueue() {
        q = new LinkedList<>();
    }

    // Push element x onto stack (costly: O(n))
    public void push(int x) {
        // 1) add x to back of queue
        q.offer(x);

        // 2) rotate previous elements to move x to front
        //    i.e., perform (size-1) times: remove front and add it to back
        int sz = q.size();
        for (int i = 0; i < sz - 1; i++) {
            q.offer(q.poll());
        }
    }

    // Remove the element on top of the stack and return it (O(1))
    public int pop() {
        if (q.isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return q.poll(); // front is the stack top
    }

    // Get the top element without removing (O(1))
    public int top() {
        if (q.isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return q.peek();
    }

    // Check if stack is empty (O(1))
    public boolean isEmpty() {
        return q.isEmpty();
    }

    // Current size of stack (O(1))
    public int size() {
        return q.size();
    }

    // --- simple test ---
    public static void main(String[] args) {
        StackUsingQueue s = new StackUsingQueue();

        s.push(10);
        s.push(20);
        s.push(30);      // stack top is 30

        System.out.println(s.top());   // 30
        System.out.println(s.pop());   // 30
        System.out.println(s.top());   // 20

        s.push(40);
        System.out.println(s.pop());   // 40
        System.out.println(s.pop());   // 20
        System.out.println(s.pop());   // 10
        System.out.println("Empty? " + s.isEmpty()); // true
    }
}
