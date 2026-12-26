package com.ecommerce.payment;

import com.ecommerce.exception.PaymentFailedException;

public class UPI implements Payment {

    @Override
    public boolean pay(double amount)
            throws PaymentFailedException {

        if (amount <= 0) {
            throw new PaymentFailedException(
                    "Invalid UPI payment amount.");
        }

        System.out.println("Processing UPI payment...");
        System.out.println("UPI payment successful.");

        return true;
    }
}
