package com.boot.springboot_demo.qualifier;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class TravelService {

    private Vehicle vehicle1;
    private Vehicle vehicle2;

    //@Autowired -- when you have single constructor in your class spring will use it to create object so @Autowired not required, if you have more than one constructor
    //then @Autowired annotation is mandatory
    public TravelService(@Qualifier("verna") Vehicle vehicle1){
        this.vehicle1 = vehicle1;
    }

    @Autowired
    public void setVehicle2(@Qualifier("my-new-verna") Vehicle vehicle2){
        this.vehicle2 = vehicle2;
    }

    @PostConstruct
    public void afterObjectCreation(){
        vehicle1.start();
        vehicle2.start();
    }

}
