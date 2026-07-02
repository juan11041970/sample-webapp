package com.jda.strategy;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Double> items = new ArrayList<>();

    public void addItem(double price) {
        items.add(price);
    }

    public double calculateTotal() {
        double sum = 0;
        for (double price : items) {
            sum += price;
        }
        return sum;
    }

    public String checkout(PaymentStrategy paymentMethod) {
        double amount = calculateTotal();
        return paymentMethod.pay(amount);
    }
}
