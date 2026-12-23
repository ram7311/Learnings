package com.practice.interviewquestions.atm.v3;

public class AuthenticatedState implements ATMState {

    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("Transaction in progress");
    }

    @Override
    public void enterPin(ATM atm, int pin) {
        System.out.println("Already authenticated");
    }

    @Override
    public void selectTransaction(ATM atm, Transaction transaction) {
        transaction.execute();
        atm.setState(new TransactionCompletedState());
    }

    @Override
    public void ejectCard(ATM atm) {
        atm.setCard(null);
        atm.setState(new IdleState());
        System.out.println("Card ejected");
    }
}
