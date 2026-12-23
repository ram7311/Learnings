package com.practice.interviewquestions.multiple_floors_parkinglot;

public interface ParkingPriceStrategy {

    long calculatePrice(long entryTime, long exitTime);
}
