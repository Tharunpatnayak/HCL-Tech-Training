package com.ecommerce.payment;

import com.ecommerce.exception.PaymentFailedException;

public class CreditCard implements Payment {

    @Override
    public boolean pay(double amount)
            throws PaymentFailedException {

        if (amount <= 0) {
            throw new PaymentFailedException(
                    "Invalid credit card payment amount.");
        }

        System.out.println("Processing Credit Card payment...");
        System.out.println("Credit Card payment successful.");

        return true;
    }
}
