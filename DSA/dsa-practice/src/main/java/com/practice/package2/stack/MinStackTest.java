package com.practice.package2.stack;

public class MinStackTest {
    public static void main(String[] args) {
        MinStack minStack = new MinStack();

        minStack.push(2);
        minStack.push(3);
        minStack.push(1);
        minStack.push(6);
        minStack.pop();
        minStack.pop();

        System.out.println("Minimum value : "+minStack.getMin());
    }
}
