package com.practice.interviewquestions.multiple_floors_parkinglot;

public abstract class Vehicle {

    protected String number;
    protected VehicleType vehicleType;

    public Vehicle(String number, VehicleType vehicleType){
        this.number = number;
        this.vehicleType = vehicleType;
    }

    public String getNumber() {
        return number;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
