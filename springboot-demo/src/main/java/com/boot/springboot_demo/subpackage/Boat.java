package com.boot.springboot_demo.subpackage;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class Boat {

    @PostConstruct
    public void postBoat(){
        System.out.println(" Boat object created.");
    }

}
