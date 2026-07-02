package com.jda.strategy;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ShoppingCartTest {

    @Test
    public void testCreditCardPaymentStrategy() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(10.50);
        cart.addItem(25.00);

        PaymentStrategy ccPayment = new CreditCardPayment("1234-5678-9012-3456", "John Doe");
        String result = cart.checkout(ccPayment);

        assertEquals("Paid $35.5 using Credit Card ending in 3456", result);
    }

    @Test
    public void testPayPalPaymentStrategy() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(100.00);

        PaymentStrategy paypalPayment = new PayPalPayment("john.doe@example.com");
        String result = cart.checkout(paypalPayment);

        assertEquals("Paid $100.0 using PayPal account: john.doe@example.com", result);
    }
}
