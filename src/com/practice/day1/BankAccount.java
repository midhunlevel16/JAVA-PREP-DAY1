package com.practice.day1;

public class BankAccount {
    private String accountNumber;
    private double balance;

    public void deposit(double amount){
        if (amount>0){
            balance +=amount;
        }
    }

    public boolean withdraw(double amount){
        if (amount>0 && balance>=amount){
            balance -=amount;
            return true;
        }
        return false;
    }

    public double getBalance(){
        return balance;
    }
}
