package com.practice.interviewquestions.multiple_floors_parkinglot;

public class ParkingSlot {

    private final String slotId;
    private boolean isOccupied;
    private final VehicleType vehicleType;

    public ParkingSlot(String slotId, boolean isOccupied, VehicleType vehicleType) {
        this.slotId = slotId;
        this.isOccupied = isOccupied;
        this.vehicleType = vehicleType;
    }

    public String getSlotId() {
        return slotId;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

}
