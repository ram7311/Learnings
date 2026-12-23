package com.practice.interviewquestions.atm.v2;

public class BalanceEnquiryTransaction implements Transaction{

    private Account account;

    public BalanceEnquiryTransaction(Account account) {
        this.account = account;
    }

    @Override
    public void execute() {
        System.out.println("Available Balance: "+account.getBalance());
    }
}