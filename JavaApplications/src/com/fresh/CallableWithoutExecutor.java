package com.fresh;

import java.util.concurrent.Callable;

class MyCallable implements Callable{
    @Override
    public Integer call() throws Exception {
        System.out.println("Performing a task...");
        Thread.sleep(1000); // Simulate work
        return 42; // Return a result
    }
}
class MyThread extends Thread{
    MyCallable task;
    public MyThread(MyCallable task){
        this.task =task;
    }
    @Override
    public void run() {
        Integer result = null;
        try {
            result = task.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        System.out.println("Result: " + result);
    }
}

public class CallableWithoutExecutor {
    public static void main(String[] args) {
        MyCallable myCallable = new MyCallable();
        MyThread myThread = new MyThread(myCallable);
        myThread.start();
        }
}
