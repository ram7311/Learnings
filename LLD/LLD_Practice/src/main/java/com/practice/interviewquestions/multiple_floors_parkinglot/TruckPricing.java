package com.practice.interviewquestions.multiple_floors_parkinglot;

public class TruckPricing implements ParkingPriceStrategy {

    private static final long truckPricePerHour = 50;
    @Override
    public long calculatePrice(long entryTime, long exitTime) {

        long timeDurationInMillis = exitTime - entryTime;

        long hours = (long) Math.ceil((double)  timeDurationInMillis/(1000 * 60 * 60));

        return hours * truckPricePerHour;
    }
}
