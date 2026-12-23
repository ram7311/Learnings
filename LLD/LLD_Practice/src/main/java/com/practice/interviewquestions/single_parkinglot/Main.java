package com.practice.interviewquestions.single_parkinglot;

public class Main {

    public static void main(String[] args) {
         Vehicle vehicle1 = VehicleFactory.createVehicle(VehicleType.BIKE, "AP081122");
         Vehicle vehicle2 = VehicleFactory.createVehicle(VehicleType.CAR, "AP085643");
         Vehicle vehicle3 = VehicleFactory.createVehicle(VehicleType.TRUCK, "AP09RT8899");



        EntryGate entryGate = new EntryGate();
        Ticket ticket = entryGate.parkVehicle(vehicle3);

        if(ticket != null) {
            System.out.println(ticket);
            ExitGate exitGate = new ExitGate();
            exitGate.unParkVehicle(vehicle3, ticket);
        }
    }
}
