package com.practice.interviewquestions.multiple_floors_parkinglot;

public class PricingStrategyFactory {

    public static ParkingPriceStrategy getStrategy(VehicleType vehicleType) {

        return switch (vehicleType) {
            case BIKE -> new BikePricing();
            case CAR -> new CarPricing();
            case TRUCK -> new TruckPricing();
            default -> throw new IllegalArgumentException("Invalid vehicle type");
        };
    }
}
