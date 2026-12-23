package com.practice.package2.stack.implementstackusingarray;

public class MyStack {

    private int[] stack;
    private int capacity;
    private int top;
    public MyStack(int capacity){
        stack = new int[capacity];
        this.capacity=capacity;
        this.top = -1;
    }

    public void push(int element){
        if(isFull()){
            System.out.println("Stack overflow");
            return;
        }
        stack[++top]=element;
    }
    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        int e = stack[top];
        stack[top--] = 0;
        return e;
    }
    public int peek(){
       return stack[top];
    }

    public int size(){
        return top+1;
    }
    public boolean isFull(){
        return size()==capacity;
    }

    public boolean isEmpty(){
        return top == -1;
    }

}
