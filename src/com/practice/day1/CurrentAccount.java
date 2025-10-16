package com.practice.day1;

public class CurrentAccount extends Account {
    private double overdraftLimit=1000;


    @Override
    public void displayAccountType() {
        System.out.println("Current Account");
    }
}
