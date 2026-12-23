package com.boot.springboot_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    private Tires tiresObj;// dependency

    @Autowired
    public Car(Tires tiresObj){
        this.tiresObj = tiresObj;
        this.tiresObj.getCeatTyre();
    }
}
