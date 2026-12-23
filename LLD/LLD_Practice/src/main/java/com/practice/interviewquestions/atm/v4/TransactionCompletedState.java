package com.practice.interviewquestions.atm.v4;

public class TransactionCompletedState implements ATMState {

    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Session completed. Please wait.");
    }

    @Override
    public void enterPin(ATM atm, int pin) {
        System.out.println("Session completed");
    }

    @Override
    public void selectTransaction(ATM atm, Transaction transaction) {
        System.out.println("Session ended");
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.setCard(null);
        atm.setState(new IdleState());
        System.out.println("Card ejected. Thank you!");
    }
}
