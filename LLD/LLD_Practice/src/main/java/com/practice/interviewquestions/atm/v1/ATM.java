package com.practice.interviewquestions.atm.v1;

public class ATM {

    private CashDispenser cashDispenser;

    public ATM(CashDispenser cashDispenser) {
        this.cashDispenser = cashDispenser;
    }

    public void withdraw(Card card , int pin,int amount){


        // validate pin
        if(!card.validatePin(pin)){
            System.out.println("Invalid Pin");
            return;
        }
        // check balance

        Account account = card.getAccount();
        if(account.getBalance() < amount){
            System.out.println("Insufficient balance.");
            return;
        }
        // dispense cash

        cashDispenser.dispenseCash(amount);
        account.debit(amount);

        System.out.println("Transaction successful. available balance : "+account.getBalance());

    }
}
