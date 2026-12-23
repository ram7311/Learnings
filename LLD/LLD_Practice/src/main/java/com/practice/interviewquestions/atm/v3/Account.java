package com.practice.interviewquestions.atm.v3;

public class Account {

    private int balance;

    public Account(int balance) {
        this.balance = balance;
    }

    public void debit(int amount){
        if(amount <= balance){
            balance -= amount;
        }
    }

    public int getBalance(){
        return balance;
    }
}
