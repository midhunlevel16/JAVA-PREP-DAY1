package com.practice.day1;

public class SavingsAccount extends Account {
    private double intrestRate=0.03;

    @Override
    public void displayAccountType() {
        System.out.println("Savings Account");
    }

    public void calculateIntrest(){
        balance +=balance*intrestRate;
    }
}
