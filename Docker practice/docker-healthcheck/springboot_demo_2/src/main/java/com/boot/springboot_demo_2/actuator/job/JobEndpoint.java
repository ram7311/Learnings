package com.boot.springboot_demo_2.actuator.job;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.stereotype.Component;

@Component
@Endpoint(id = "job")
public class JobEndpoint {

    // POST http://localhost:8080/actuator/job/true --> loop should be started

    // POST http://localhost:8080/actuator/job/false --> loop should be stopped

    @WriteOperation
    public void startOrStopJob(@Selector String input){
        boolean action = Boolean.parseBoolean(input);
        if(action){

            LoopThread loopThread = new LoopThread();
            Thread thread1 = new Thread(loopThread);
            loopThread.start();
            thread1.start();
        } else{
            LoopThread.stop();
        }

    }

}
