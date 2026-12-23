package com.practice.interviewquestions.atm.v4;

public class IdleState implements ATMState {

    @Override
    public void insertCard(ATM atm, Card card) {
        atm.setCard(card);
        atm.setState(new CardInsertedState());
        System.out.println("Card inserted");
    }

    @Override
    public void enterPin(ATM atm, int pin) {
        System.out.println("Please insert card first");
    }

    @Override
    public void selectTransaction(ATM atm, Transaction transaction) {
        System.out.println("Insert card and authenticate first");
    }

    @Override
    public void ejectCard(ATM atm) {
        System.out.println("No card to eject");
    }
}
