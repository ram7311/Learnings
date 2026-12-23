package org.gtit;

import java.util.Map;

public class Bike {

    private Tires tiresObj;// dependency

    public void setTiresObj(Tires tiresObj){
        this.tiresObj = tiresObj;
        this.tiresObj.getCeatTyre();
    }
    public Map<String, String> bikeList(){
       return Map.of("Karishma","2005");
    }
}
