package com.practice.interviewquestions.atm.v3;

public class ATM {

    private ATMState currentState;
    private Card card;
    private Account authenticatedAccount;

    public ATM() {
        this.currentState = new IdleState();
    }

    public void setState(ATMState state) {
        this.currentState = state;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public Card getCard() {
        return card;
    }

    public void setAuthenticatedAccount(Account account) {
        this.authenticatedAccount = account;
    }

    public Account getAuthenticatedAccount() {
        return authenticatedAccount;
    }

    // Delegation
    public void insertCard(Card card) {
        currentState.insertCard(this, card);
    }

    public void enterPin(int pin) {
        currentState.enterPin(this, pin);
    }

    public void selectTransaction(Transaction transaction) {
        currentState.selectTransaction(this, transaction);
    }

    public void ejectCard() {
        currentState.ejectCard(this);
    }
}