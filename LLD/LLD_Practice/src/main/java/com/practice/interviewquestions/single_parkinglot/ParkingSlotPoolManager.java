package com.practice.interviewquestions.single_parkinglot;

import java.util.*;

public class ParkingSlotPoolManager {

    private static ParkingSlotPoolManager poolManager;

    private Map<VehicleType, Queue<ParkingSlot>> availableSlots;
    private Map<VehicleType, Queue<ParkingSlot>> inUseSlots;

    private ParkingSlotPoolManager(){
        initializeParkingSlots();

    }
    public static ParkingSlotPoolManager getPoolManager(){
        if (poolManager == null){
            synchronized (ParkingSlotPoolManager.class){
                if (poolManager == null){
                    poolManager = new ParkingSlotPoolManager();
                }
            }
        }
        return poolManager;
    }

    private void initializeParkingSlots(){
        availableSlots = new HashMap<>();
        inUseSlots = new HashMap<>();

        for (VehicleType type: VehicleType.values()){
            availableSlots.put(type, new LinkedList<>());
            inUseSlots.put(type, new LinkedList<>());
        }

        for (int i = 1; i <= 7; i++) {
            availableSlots.get(VehicleType.CAR).add(new ParkingSlot("C"+i, false, VehicleType.CAR ));
        }

        for (int i = 1; i <= 10; i++) {
            availableSlots.get(VehicleType.BIKE).add(new ParkingSlot("B"+i, false, VehicleType.BIKE ));
        }
        for (int i = 1; i <= 4; i++) {
            availableSlots.get(VehicleType.TRUCK).add(new ParkingSlot("T"+i, false, VehicleType.TRUCK ));
        }
    }

    public ParkingSlot assignAvailableSlot(VehicleType type){
        Queue<ParkingSlot> parkingSlots = availableSlots.get(type);
        if(parkingSlots.isEmpty()){
            return null;
        }
        ParkingSlot slot = parkingSlots.poll();
        slot.setOccupied(true);
        inUseSlots.get(type).add(slot);
        return slot;
    }

    public synchronized boolean releaseSlot(VehicleType type, Ticket ticket){
        ParkingSlot slotToRelease = null;
        Queue<ParkingSlot> parkingSlots = inUseSlots.get(type);
        for (ParkingSlot slot: parkingSlots){
            if(slot.getSlotId().equalsIgnoreCase(ticket.getSlotId())){
                slotToRelease = slot;
                break;
            }
        }
        if(slotToRelease == null){
            throw new IllegalArgumentException("Invalid slot / ticket");
        }

        inUseSlots.get(type).remove(slotToRelease);
        slotToRelease.setOccupied(false);
        availableSlots.get(type).add(slotToRelease);
        return true;
    }
}