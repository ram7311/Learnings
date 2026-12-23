package com.practice.interviewquestions.multiple_floors_parkinglot;

public class EntryGate {

    private final ParkingLot parkingLot;
    private static int ticketNumber = 100;

    public EntryGate(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public Ticket parkVehicle(Vehicle vehicle) {

        ParkingSlot slot = parkingLot.parkVehicle(vehicle);
        if (slot == null) {
            System.out.println("Parking is FULL!");
            return null;
        }

        return new Ticket.Builder()
                .setTicketID("T" + ++ticketNumber)
                .setSlotId(slot.getSlotId())
                .setVehicle(vehicle)
                .setEntryTime(System.currentTimeMillis())
                .build();
    }
}