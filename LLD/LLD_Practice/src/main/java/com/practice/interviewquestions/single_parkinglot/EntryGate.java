package com.practice.interviewquestions.single_parkinglot;

public class EntryGate {

    private ParkingSlotPoolManager parkingSlotPoolManager;

    private static int ticketNumber = 100;

    public EntryGate() {
        parkingSlotPoolManager = ParkingSlotPoolManager.getPoolManager();
    }

    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        ParkingSlot assignedSlot = parkingSlotPoolManager.assignAvailableSlot(vehicle.getVehicleType());
        if (assignedSlot == null) {
            System.out.println("Parking is FULL !");
            return null;
        }
        return new Ticket.Builder().setTicketID("T" + ++ticketNumber)
                .setSlotId(assignedSlot.getSlotId()).setVehicle(vehicle)
                .setEntryTime(System.currentTimeMillis()).build();
    }


}
