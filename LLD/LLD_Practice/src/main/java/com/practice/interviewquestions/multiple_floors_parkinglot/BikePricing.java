package com.practice.interviewquestions.multiple_floors_parkinglot;

public class BikePricing implements ParkingPriceStrategy {

    private static final long bikePricePerHour = 10;
    @Override
    public long calculatePrice(long entryTime, long exitTime) {

        long timeDurationInMillis = exitTime - entryTime;

        long hours = (long) Math.ceil((double)  timeDurationInMillis/(1000 * 60 * 60));

        return hours * bikePricePerHour;
    }
}
