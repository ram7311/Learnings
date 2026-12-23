package com.practice.interviewquestions.atm.v1;

public class CashDispenser {

    private int atmCash;

    public CashDispenser(int atmCash) {
        this.atmCash = atmCash;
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
