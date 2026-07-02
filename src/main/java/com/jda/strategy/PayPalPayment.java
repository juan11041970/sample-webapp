package com.jda.strategy;

public class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public String pay(double amount) {
        return "Paid $" + amount + " using PayPal account: " + email;
    }
}
