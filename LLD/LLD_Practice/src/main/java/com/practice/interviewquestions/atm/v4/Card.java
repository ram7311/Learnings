package com.practice.interviewquestions.atm.v4;


public class Card {
    private String number;
    private int pin;
    private Account account;

    public Card(String number, int pin, Account account) {
        this.number = number;
        this.pin = pin;
        this.account = account;
    }

    public boolean validatePin(int pin){
        return this.pin == pin;
    }

    public Account getAccount(){
        return account;
    }

}
