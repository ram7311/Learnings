package com.boot.springboot_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class Bike {

    private Tires tiresObj;// dependency

    @Autowired
    public void setTiresObj(Tires tiresObj){
        this.tiresObj = tiresObj;
        this.tiresObj.getCeatTyre();
    }
    public Map<String, String> bikeList(){
       return Map.of("Karizma","2005");
    }
}
