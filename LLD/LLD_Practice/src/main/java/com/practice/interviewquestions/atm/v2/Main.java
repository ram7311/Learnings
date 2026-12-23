package com.practice.interviewquestions.atm.v2;

public class Main {

    public static void main(String[] args) {

        Account account = new Account(10000);
        Card card = new Card("1234-5678", 1234, account);

        CashDispenser dispenser = new CashDispenser(50000);
        ATM atm = new ATM(dispenser);

        atm.authenticate(card,1234);
        Transaction transaction = TransactionFactory.createWithdrawTransaction(account,dispenser,3000);
        atm.performTransaction(transaction);

    }
}
