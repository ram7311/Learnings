package com.practice.interviewquestions.atm.v3;

public class Main {

    public static void main(String[] args) {

        // 1. Create account
        Account account = new Account(10_000);

        // 2. Create card linked to account
        Card card = new Card("1234-5678", 1234, account);

        // 3. Create ATM
        ATM atm = new ATM();

        // 4. Create Cash Dispenser
        CashDispenser dispenser = new CashDispenser(50_000);

        // 5. Create transaction (Withdraw)
        Transaction withdrawTransaction =
                TransactionFactory.createWithdrawTransaction(account, dispenser, 3000);

        // ---- TEST FLOW ----

        System.out.println("---- Insert Card ----");
        atm.insertCard(card);

        System.out.println("---- Enter PIN ----");
        atm.enterPin(1234);

        System.out.println("---- Select Transaction (Withdraw) ----");
        atm.selectTransaction(withdrawTransaction);

        System.out.println("---- Eject Card ----");
        atm.ejectCard();
    }
}
