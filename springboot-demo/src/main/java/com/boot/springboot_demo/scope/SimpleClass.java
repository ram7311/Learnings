package com.boot.springboot_demo.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype") // in spring the default scope is singleton, try to create singleton class using core java
public class SimpleClass {

    public SimpleClass(){
        System.out.println("SimpleClass object created ---> "+this);
    }
}
