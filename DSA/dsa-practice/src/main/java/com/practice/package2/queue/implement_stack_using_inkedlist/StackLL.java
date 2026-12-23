package com.practice.package2.queue.implement_stack_using_inkedlist;


class StackLL {

    private Node head; // head = top of stack
    private int size;  // track size of stack

    StackLL() {
        head = null;
        size = 0;
    }

    // Push element onto stack (O(1))
    public void push(int x) {
        Node newNode = new Node(x);
        newNode.next = head;   // point new node to current top
        head = newNode;        // new node becomes top
        size++;
    }

    // Pop element from stack (O(1))
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        int value = head.data; // value to return
        head = head.next;      // remove top element
        size--;
        return value;
    }

    // Peek top element without removing (O(1))
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return head.data;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return head == null;
    }

    // Get size
    public int size() {
        return size;
    }

    public static void main(String[] args) {
        StackLL st = new StackLL();

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st.peek());  // 30
        System.out.println(st.pop());   // 30
        System.out.println(st.peek());  // 20
        System.out.println(st.size());  // 2

        st.push(40);
        System.out.println(st.pop());   // 40
        System.out.println(st.pop());   // 20
        System.out.println(st.pop());   // 10

        System.out.println("Empty? " + st.isEmpty());
    }
}
