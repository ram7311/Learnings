package com.fresh;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExample {
    public static void main(String[] args) {
        // Create a Callable task
        Callable<Integer> task = () -> {
            System.out.println("Performing a task...");
            Thread.sleep(1000); // Simulate work
            return 42; // Return a result
        };
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            Future<Integer> future = executor.submit(task);
            System.out.println("Result: " + future.get());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }
}
