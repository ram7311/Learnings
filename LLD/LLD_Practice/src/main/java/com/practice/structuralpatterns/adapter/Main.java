package com.practice.structuralpatterns.adapter;

public class Main {
    public static void main(String[] args) {
        AirConditioner airConditioner = new AirConditioner();
        AirConditionerAdapter airConditionerAdapter = new AirConditionerAdapter(airConditioner);

        SmartLight smartLight = new SmartLight();
        SmartLightAdapter smartLightAdapter = new SmartLightAdapter(smartLight);

        airConditionerAdapter.turnOn();
        smartLightAdapter.turnOn();
        airConditionerAdapter.turnOff();
        smartLightAdapter.turnOff();

    }
}