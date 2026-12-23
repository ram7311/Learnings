package com.practice.structuralpatterns.composite;

public class AirConditioner implements SmartComponent{

    @Override
    public void turnOn() {
        System.out.println("AC is ON now");
    }

    @Override
    public void turnOff() {
        System.out.println("AC is OFF now");
    }
}