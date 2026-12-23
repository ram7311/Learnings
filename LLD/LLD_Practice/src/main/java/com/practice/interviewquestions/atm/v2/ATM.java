package com.practice.interviewquestions.atm.v2;

public class ATM {

    private CashDispenser cashDispenser;
    private boolean authenticated = false;
    private Account account;

    public ATM(CashDispenser cashDispenser) {
        this.cashDispenser = cashDispenser;
    }

    public void authenticate(Card card, int pin) {
        if (card.validatePin(pin)) {
            authenticated = true;
            account = card.getAccount();
            System.out.println("Authentication successful");
        } else {
            System.out.println("Invalid PIN");
        }
    }

    public void performTransaction(Transaction transaction) {
        if (!authenticated) {
            System.out.println("User not authenticated");
            return;
        }
        transaction.execute();
    }
}
