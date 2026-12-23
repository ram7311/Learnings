package com.boot.springboot_demo_2.actuator.job;

public class LoopThread implements Runnable{

    private static volatile boolean running = false;

    public static void start(){
        running = true;
    }

    public static void stop(){
        running = false;
    }

    @Override
    public void run() {

        while(running){
            System.out.println("Job execution is going on..... ");
        }
    }
}
