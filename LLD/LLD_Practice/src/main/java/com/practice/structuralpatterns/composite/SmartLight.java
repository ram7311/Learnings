package com.practice.structuralpatterns.composite;

public class SmartLight implements SmartComponent{

    @Override
    public void turnOn() {
        System.out.println("Smart light ON now");
    }

    @Override
    public void turnOff() {
        System.out.println("Smart light OFF now");
    }
}