package com.practice.interviewquestions.multiple_floors_parkinglot;

public class Ticket {

    private final String ticketID;
    private final String slotId;
    private final Vehicle vehicle;
    private final long entryTime;

    private TicketStatus ticketStatus;
    private long exitTime;
    private long parkingFee;

    public Ticket(Builder builder){
        this.ticketID = builder.ticketID;
        this.slotId = builder.slotId;
        this.vehicle = builder.vehicle;
        this.entryTime = builder.entryTime;
        this.ticketStatus = TicketStatus.ACTIVE;
    }

    public void closeTicket(long exitTime, long parkingFee){
        this.exitTime = exitTime;
        this.parkingFee = parkingFee;
        this.ticketStatus = TicketStatus.CLOSED;
    }

    public String getTicketID() {
        return ticketID;
    }

    public String getSlotId() {
        return slotId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public long getExitTime() {
        return exitTime;
    }

    public long getParkingFee() {
        return parkingFee;
    }

    static class Builder{

        private String ticketID;
        private String slotId;
        private Vehicle vehicle;
        private long entryTime;

        public Builder setTicketID(String ticketID) {
            this.ticketID = ticketID;
            return this;
        }

        public Builder setSlotId(String slotId) {
            this.slotId = slotId;
            return this;
        }

        public Builder setVehicle(Vehicle vehicle) {
            this.vehicle = vehicle;
            return this;
        }

        public Builder setEntryTime(long entryTime) {
            this.entryTime = entryTime;
            return this;
        }

        public Ticket build(){
           return new Ticket(this);
        }
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketID='" + ticketID + '\'' +
                ", slotId='" + slotId + '\'' +
                ", vehicle=" + vehicle +
                ", entryTime=" + entryTime +
                ", ticketStatus=" + ticketStatus +
                ", exitTime=" + exitTime +
                ", parkingFee=" + parkingFee +
                '}';
    }
}
