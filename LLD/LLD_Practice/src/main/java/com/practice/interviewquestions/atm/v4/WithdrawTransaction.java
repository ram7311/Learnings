package com.practice.interviewquestions.atm.v4;

public class WithdrawTransaction implements Transaction {

    private Account account;
    private CashDispenser cashDispenser;
    private int amount;

    public WithdrawTransaction(Account account, CashDispenser cashDispenser, int amount) {
        this.account = account;
        this.cashDispenser = cashDispenser;
        this.amount = amount;
    }

    @Override
    public void execute() {

        // check balance
/*
        Added this checks in chain or responsibility design pattern

        if(account.getBalance() < amount){
            System.out.println("Insufficient balance.");
            return;
        }

        if(!cashDispenser.isOperational()){
            System.out.println("Cash dispenser is not operational");
            return;
        }
*/

        // dispense cash
        cashDispenser.dispenseCash(amount);
        account.debit(amount);

        System.out.println("Transaction successful. available balance : "+account.getBalance());
    }
}
