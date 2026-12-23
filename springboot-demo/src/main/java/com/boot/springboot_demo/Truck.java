package com.boot.springboot_demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Truck {

    @Value("${app.name}")
    private String funnyName;

    @Autowired
    private Tires tiresObj;// dependency

    @PostConstruct
    public void iWillExecuteAfterObjectCreation(){
        System.out.println(" I am executing after object creation");
        System.out.println("funnyName :"+funnyName);
        tiresObj.getCeatTyre();
    }

    @PreDestroy
    public void iWillExecutebeforeObjectDestruction(){
        System.out.println(" I am executing before object destruction");
    }


}
