package com.practice.interviewquestions.multiple_floors_parkinglot;

public class VehicleFactory {

    public static Vehicle createVehicle(VehicleType type, String number) {

        return switch (type) {
            case BIKE -> new Bike(number, type);
            case CAR -> new Car(number, type);
            case TRUCK -> new Truck(number, type);
            default -> throw new IllegalArgumentException("Unsupported vehicle type");
        };
    }
}