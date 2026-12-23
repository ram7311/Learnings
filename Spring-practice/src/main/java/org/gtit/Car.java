package org.gtit;

public class Car {

    private Tires tiresObj;// dependency

    public Car(Tires tiresObj){
        this.tiresObj = tiresObj;
        this.tiresObj.getCeatTyre();
    }

}
