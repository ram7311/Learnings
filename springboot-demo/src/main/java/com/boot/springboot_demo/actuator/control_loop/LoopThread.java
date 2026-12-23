package com.boot.springboot_demo.actuator.control_loop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoopThread implements Runnable{

    Logger log =  LoggerFactory.getLogger(LoopThread.class);
    static volatile boolean running = true;

    public static void stop(){
        running = false;
    }
    public static void start(){
        running = true;
    }


    @Override
    public void run() {

        while(running){
            // System.out.println("Loop is running......");
            log.info("Loop is running......");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
