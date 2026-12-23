package com.practice.interviewquestions.multiple_floors_parkinglot;
public class ExitGate {

    private final ParkingLot parkingLot;

    public ExitGate(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public boolean unParkVehicle(Vehicle vehicle, Ticket ticket) {

        ParkingPriceStrategy strategy =
                PricingStrategyFactory.getStrategy(vehicle.getVehicleType());

        long exitTime = System.currentTimeMillis();
        long price = strategy.calculatePrice(ticket.getEntryTime(), exitTime);

        boolean unParked = parkingLot.unParkVehicle(vehicle, ticket);
        if (unParked) {
            ticket.closeTicket(exitTime, price);
            System.out.println("Unparked "+ticket);
        }
        return unParked;
    }
}
