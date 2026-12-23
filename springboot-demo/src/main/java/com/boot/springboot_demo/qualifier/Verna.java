package com.boot.springboot_demo.qualifier;

import org.springframework.stereotype.Component;

@Component
public class Verna implements Vehicle{

    public void start(){
        System.out.println("Verna starts with button");
    }
}
