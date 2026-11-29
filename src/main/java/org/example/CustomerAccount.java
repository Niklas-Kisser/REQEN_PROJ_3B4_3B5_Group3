package org.example;

public class CustomerAccount {

    private final int accountID;
    private double balance;

    public CustomerAccount(int accountID) {
        this.accountID = accountID;
        this.balance = 0.0;
    }

    public int getAccountID() {
        return accountID;
    }

    public double getBalance() {
        return balance;
    }
}