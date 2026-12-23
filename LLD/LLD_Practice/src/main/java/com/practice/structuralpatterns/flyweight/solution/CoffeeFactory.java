package com.practice.structuralpatterns.flyweight.solution;

import java.util.HashMap;
import java.util.Map;

public class CoffeeFactory {

    private static final Map<String, Coffee> map = new HashMap<>();

    public static Coffee getCoffee(String type){ //  if there are two values are shared(type,size) then we can pass them here create key like type+"_"+size

        if(!map.containsKey(type)){
            map.put(type, new Coffee(type));
        }
        return map.get(type);
    }
}
