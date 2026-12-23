package com.practice.interviewquestions.atm.v3;

public class TransactionFactory {

    public static Transaction createWithdrawTransaction(Account account, CashDispenser cashDispenser, int amount){
        return new WithdrawTransaction(account, cashDispenser, amount);
    }

    public static Transaction createBalanceEnquiryTransaction(Account account){
        return new BalanceEnquiryTransaction(account);
    }
}
