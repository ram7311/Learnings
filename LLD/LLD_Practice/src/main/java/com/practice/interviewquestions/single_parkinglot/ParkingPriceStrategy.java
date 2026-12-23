package com.practice.interviewquestions.single_parkinglot;

public interface ParkingPriceStrategy {

    long calculatePrice(long entryTime, long exitTime);
}
