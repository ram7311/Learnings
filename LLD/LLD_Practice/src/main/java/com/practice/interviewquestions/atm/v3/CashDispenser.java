package com.practice.interviewquestions.atm.v3;

public class CashDispenser {

    private int atmCash;

    private boolean operational = true;// cash dispenser health check

    public CashDispenser(int atmCash) {
        this.atmCash = atmCash;
    }

    public boolean isOperational(){
        return operational;
    }
    public void dispenseCash(int dispenseAmount){
        if(atmCash >= dispenseAmount){
            atmCash -= dispenseAmount;
            System.out.println("amount dispensed successfully.."+dispenseAmount);
            return;
        }
        System.out.println("Unable to dispense cash "+dispenseAmount);
    }
}
