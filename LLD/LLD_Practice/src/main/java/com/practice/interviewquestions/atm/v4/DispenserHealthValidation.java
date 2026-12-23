package com.practice.interviewquestions.atm.v4;

public class DispenserHealthValidation implements ValidationHandler{

    private ValidationHandler next;
    private CashDispenser cashDispenser;

    public DispenserHealthValidation(CashDispenser cashDispenser) {
        this.cashDispenser = cashDispenser;
    }

    @Override
    public void setNext(ValidationHandler next) {
        this.next  = next;
    }

    @Override
    public boolean validate() {
        if(!cashDispenser.isOperational()){
            System.out.println("Cash dispenser is not operational");
            return false;
        }
        return next==null || next.validate();
    }
}
