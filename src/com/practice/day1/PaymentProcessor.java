package com.practice.day1;

public interface PaymentProcessor {
    boolean processPayment(double amount);
    String getPaymentStatus(String transactionId);
}


