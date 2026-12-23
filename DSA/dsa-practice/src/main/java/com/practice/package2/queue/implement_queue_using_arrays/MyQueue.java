package com.practice.package2.queue.implement_queue_using_arrays;

public class MyQueue {

    private int[] Q;
    private int capacity;//5
    private int front;
    private int rear;
    private int size;

    public MyQueue(int capacity){
        this.Q= new int[capacity];
        this.capacity = capacity;
        this.front=0;
        this.rear =0;
    }

    public void enqueue(int element){
        if(isFull()){
            System.out.println("MyQueue is full");
            return;
        }
        Q[rear]=element;
        rear = (rear+1)%capacity; // circular increment
        size++;
    }
    public int dequeue(){
        if(isEmpty()){
            System.out.println("MyQueue is empty");
            return -1;
        }

        int e = Q[front];
        front = (front+1)%capacity; // circular increment
        size--;
        return e;
    }

    public int peek(){
        return Q[front];
    }

    public int size(){
        return rear +1;
    }
    public boolean isFull(){
        return size == capacity;
    }

    public boolean isEmpty(){
        return size == 0;
    }

}
