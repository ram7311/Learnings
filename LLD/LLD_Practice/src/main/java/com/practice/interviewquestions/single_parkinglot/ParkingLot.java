package com.practice.interviewquestions.single_parkinglot;

public class ParkingLot {

    private static ParkingLot instance;


    public static ParkingLot getParkingLot(){
        if (instance == null){
            synchronized (ParkingSlotPoolManager.class){
                if (instance == null){
                    instance = new ParkingLot();
                }
            }
        }
        return instance;
    }


}
