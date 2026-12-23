package com.boot.springboot_demo.actuator;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Endpoint(id = "status")
public class StatusEndpoint {

    @ReadOperation
    public String myStatus(){
        return "Rocky boy Ruthvik";
    }

/*    @ReadOperation
    public String myStatus2(){ // Unable to map duplicate endpoint operations: to statusEndpoint
        return "Rocky boy Gopi";
    }*/

    @ReadOperation
    public Map<String, String> morningOrNight(@Selector String day){
        if(day.equalsIgnoreCase("morning")){
            return Map.of("status","good morning sir");
        } else{
            return Map.of("status","Let's go to pub");
        }
    }

    @WriteOperation
    public Map<String, String> writeGivenMSG(String value){
        return Map.of("message",value);
    }

    @WriteOperation
    public Map<String, String> writeGivenMSG2(@Selector String msg){
        return Map.of("message-2",msg);
    }

}
