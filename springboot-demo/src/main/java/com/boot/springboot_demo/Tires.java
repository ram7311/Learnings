package com.boot.springboot_demo;

import org.springframework.stereotype.Component;

@Component // means you are marking this class as spring bean
public class Tires {

    public void getCeatTyre(){
        System.out.println("Ceat company tires");
    }
}
