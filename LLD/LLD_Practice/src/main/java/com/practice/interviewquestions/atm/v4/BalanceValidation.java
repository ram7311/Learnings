package com.practice.interviewquestions.atm.v4;

public class BalanceValidation implements ValidationHandler{

    private ValidationHandler next;
    private Account account;
    private int amount;

    public BalanceValidation(Account account, int amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void setNext(ValidationHandler next) {
        this.next = next;
    }

    @Override
    public boolean validate() {

        if(account.getBalance() < amount){
            System.out.println("Insufficient balance");
            return false;
        }
        return next == null || next.validate();
    }
}