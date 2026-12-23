package com.boot.springboot_demo.qualifier;

import org.springframework.stereotype.Component;

@Component("my-new-verna")
public class I20 implements Vehicle{

    public void start(){
        System.out.println("I20 starts with key");
    }
}
