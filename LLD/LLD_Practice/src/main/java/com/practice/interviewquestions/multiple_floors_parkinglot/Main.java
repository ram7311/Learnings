package com.practice.interviewquestions.multiple_floors_parkinglot;

public class Main {

    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot();

        EntryGate entryGate = new EntryGate(parkingLot);
        ExitGate exitGate = new ExitGate(parkingLot);

        Vehicle vehicle =
                VehicleFactory.createVehicle(VehicleType.TRUCK, "AP09RT8899");

        Ticket ticket = entryGate.parkVehicle(vehicle);

        if (ticket != null) {
            System.out.println(ticket);
            exitGate.unParkVehicle(vehicle, ticket);
        }
    }
}