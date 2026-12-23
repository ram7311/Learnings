package com.boot.springboot_demo_2.actuator;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Endpoint(id = "status") // It marks this class as a custom endpoint, it can handle the http request.. http://localhost:8080/actuator/status
public class StatusEndpoint {

    // GET http://localhost:8080/actuator/status
    @ReadOperation // GET call --> Its HTTP method to fetch the data (read the data)
    public String sayHello(){
        return "Hello User I am springboot_demo_2";
    }

    // http://localhost:8080/actuator/status/version
    // http://localhost:8080/actuator/status/oldversion
    @ReadOperation
    public Map<String,String > version(@Selector String input){
        if(input.equalsIgnoreCase("version"))
            return Map.of("version","1.0");
        else if(input.equalsIgnoreCase("nextVersion"))
            return Map.of("next_version","2.0");
        else
            return Map.of("version","Invalid input");

    }

    // http://localhost:8080/actuator/status/jobA/start
    // http://localhost:8080/actuator/status/jobA/stop
    @WriteOperation // POST call --> to write the data or to save the data or to execute specific task/job
    public Map<String,String> job(@Selector String jobName, @Selector String action ){
        if(jobName.equalsIgnoreCase("JobA")){
            if(action.equalsIgnoreCase("start"))
                // it will call the job start method
                return Map.of(jobName,"Started");
            else
                // it will call the job stop method
                return Map.of(jobName,"Stopped");
        }
        // JobB, JobC, JobD .....
        return Map.of("Response","Invalid Job Given");

    }

    // POST http://localhost:8080/actuator/status
    @WriteOperation
    public Map<String,String> writeStatus(){
        return Map.of("DB connection ","OK");
    }

    // http://localhost:8080/actuator/status?task=runfast

    @WriteOperation
    public Map<String ,String> doSomeTask(String task ){
        return Map.of("task --> ",task);
    }

}
