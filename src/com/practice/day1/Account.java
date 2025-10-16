package com.practice.day1;

public abstract class Account {
    protected String accountNumber;
    protected String customerName;
    protected double balance;

    public abstract void displayAccountType();

    public void displayBalance(){
        System.out.println("Balance: $" + balance);
    }


}
