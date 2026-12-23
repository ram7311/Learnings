package com.practice.interviewquestions.atm.v3;

public class CardInsertedState implements ATMState {

    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Card already inserted");
    }

    @Override
    public void enterPin(ATM atm, int pin) {
        if (atm.getCard().validatePin(pin)) {
            atm.setAuthenticatedAccount(atm.getCard().getAccount());
            atm.setState(new AuthenticatedState());
            System.out.println("PIN validated");
        } else {
            System.out.println("Invalid PIN");
        }
    }

    @Override
    public void selectTransaction(ATM atm, Transaction transaction) {
        System.out.println("Please enter PIN first");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.setCard(null);
        atm.setState(new IdleState());
        System.out.println("Card ejected");
    }
}
