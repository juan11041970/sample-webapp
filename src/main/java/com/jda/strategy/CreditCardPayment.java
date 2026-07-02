package com.jda.strategy;

public class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    private String name;

    public CreditCardPayment(String cardNumber, String name) {
        this.cardNumber = cardNumber;
        this.name = name;
    }

    @Override
    public String pay(double amount) {
        return "Paid $" + amount + " using Credit Card ending in " + cardNumber.substring(cardNumber.length() - 4);
    }
}
