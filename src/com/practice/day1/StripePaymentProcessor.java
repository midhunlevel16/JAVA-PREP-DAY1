package com.practice.day1;

public class StripePaymentProcessor implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        return true;
    }

    @Override
    public String getPaymentStatus(String transactionId) {
        return "COMPLETED";
    }
}
