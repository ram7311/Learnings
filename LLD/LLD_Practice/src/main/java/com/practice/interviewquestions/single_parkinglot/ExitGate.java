package com.practice.interviewquestions.single_parkinglot;

public class ExitGate {
    private ParkingSlotPoolManager parkingSlotPoolManager;
    private ParkingPriceStrategy parkingPriceStrategy;
    public ExitGate(){
        parkingSlotPoolManager = ParkingSlotPoolManager.getPoolManager();
    }

    public boolean unParkVehicle(Vehicle vehicle, Ticket ticket){
        parkingPriceStrategy  = PricingStrategyFactory.getStrategy(vehicle.getVehicleType());

        long exitTime = System.currentTimeMillis();
        long price = parkingPriceStrategy.calculatePrice(ticket.getEntryTime(),exitTime);
        System.out.println("This is your Parking fee "+price+" \n Your payment successful Thank you");

        boolean isUnParked = parkingSlotPoolManager.releaseSlot(vehicle.getVehicleType(),ticket);
        if(isUnParked){
            ticket.closeTicket(exitTime, price);
            System.out.println("Thank you so much visit again ! ");
        }
        return isUnParked;
    }
}
