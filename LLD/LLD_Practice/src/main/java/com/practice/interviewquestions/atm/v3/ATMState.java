package com.practice.interviewquestions.atm.v3;

public interface ATMState {

    void insertCard(ATM atm, Card card);

    void enterPin(ATM atm, int pin);

    void selectTransaction(ATM atm, Transaction transaction);

    void ejectCard(ATM atm);
}
