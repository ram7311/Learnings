package com.boot.springboot_demo.actuator.control_loop;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.stereotype.Component;

@Component
@Endpoint(id="print")
public class PrintEndpoint {

    @WriteOperation
    public String printSomething(@Selector String input){
        boolean start = Boolean.parseBoolean(input);
        if(start){
            LoopThread loopThread = new LoopThread();
            Thread thread = new Thread(loopThread);
            LoopThread.start();
            thread.start();
        } else{
            LoopThread.stop();
        }

        return start ? "Loop Started" : "Loop Stopped";
    }
}
