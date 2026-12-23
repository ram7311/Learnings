package com.practice.interviewquestions.multiple_floors_parkinglot;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class ParkingSlotPoolManager {

    private final int floorNumber;

    private Map<VehicleType, Queue<ParkingSlot>> availableSlots;
    private Map<VehicleType, Queue<ParkingSlot>> inUseSlots;

    public ParkingSlotPoolManager(int floorNumber,
                                  Map<VehicleType, Integer> slotConfig) {
        this.floorNumber = floorNumber;
        initializeParkingSlots(slotConfig);
    }

    private void initializeParkingSlots(Map<VehicleType, Integer> slotConfig) {

        availableSlots = new HashMap<>();
        inUseSlots = new HashMap<>();

        for (VehicleType type : VehicleType.values()) {
            availableSlots.put(type, new LinkedList<>());
            inUseSlots.put(type, new LinkedList<>());

            int count = slotConfig.getOrDefault(type, 0);
            for (int i = 1; i <= count; i++) {
                availableSlots.get(type).add(
                        new ParkingSlot(
                                "F" + floorNumber + "-" + type.name().charAt(0) + i,
                                false,
                                type
                        )
                );
            }
        }
    }

    public synchronized ParkingSlot assignAvailableSlot(VehicleType type) {
        Queue<ParkingSlot> parkingSlots = availableSlots.get(type);
        if (parkingSlots.isEmpty()) {
            return null;
        }
        ParkingSlot slot = parkingSlots.poll();
        slot.setOccupied(true);
        inUseSlots.get(type).add(slot);
        return slot;
    }

    public synchronized boolean releaseSlot(VehicleType type, Ticket ticket) {

        ParkingSlot slotToRelease = null;
        Queue<ParkingSlot> parkingSlots = inUseSlots.get(type);

        for (ParkingSlot slot : parkingSlots) {
            if (slot.getSlotId().equalsIgnoreCase(ticket.getSlotId())) {
                slotToRelease = slot;
                break;
            }
        }

        if (slotToRelease == null) {
            throw new IllegalArgumentException("Invalid slot / ticket");
        }

        inUseSlots.get(type).remove(slotToRelease);
        slotToRelease.setOccupied(false);
        availableSlots.get(type).add(slotToRelease);
        return true;
    }
}
