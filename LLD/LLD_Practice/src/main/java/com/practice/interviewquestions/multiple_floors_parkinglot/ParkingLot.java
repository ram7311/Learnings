package com.practice.interviewquestions.multiple_floors_parkinglot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ParkingLot {

    private final List<ParkingSlotPoolManager> floors = new ArrayList<>();

    public ParkingLot() {

        // Floor 1 configuration
        Map<VehicleType, Integer> floor1 = Map.of(
                VehicleType.CAR, 7,
                VehicleType.BIKE, 10,
                VehicleType.TRUCK, 2
        );

        // Floor 2 configuration
        Map<VehicleType, Integer> floor2 = Map.of(
                VehicleType.CAR, 10,
                VehicleType.BIKE, 5
        );

        // Floor 3 configuration
        Map<VehicleType, Integer> floor3 = Map.of(
                VehicleType.TRUCK, 6,
                VehicleType.CAR, 4
        );

        floors.add(new ParkingSlotPoolManager(1, floor1));
        floors.add(new ParkingSlotPoolManager(2, floor2));
        floors.add(new ParkingSlotPoolManager(3, floor3));
    }

    public ParkingSlot parkVehicle(Vehicle vehicle) {
        for (ParkingSlotPoolManager floor : floors) {
            ParkingSlot slot =
                    floor.assignAvailableSlot(vehicle.getVehicleType());
            if (slot != null) {
                return slot;
            }
        }
        return null;
    }

    public boolean unParkVehicle(Vehicle vehicle, Ticket ticket) {
        for (ParkingSlotPoolManager floor : floors) {
            try {
                return floor.releaseSlot(vehicle.getVehicleType(), ticket);
            } catch (Exception ignored) {}
        }
        throw new IllegalArgumentException("Invalid ticket");
    }
}