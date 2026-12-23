package com.separate;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class Lorry {

    @PostConstruct
    public void postLorry(){
        System.out.println(" Lorry object created.");
    }

}
