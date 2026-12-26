package com.ecommerce.payment;

import com.ecommerce.exception.PaymentFailedException;

public class NetBanking implements Payment {

    @Override
    public boolean pay(double amount)
            throws PaymentFailedException {

        if (amount <= 0) {
            throw new PaymentFailedException(
                    "Invalid net banking payment amount.");
        }

        System.out.println("Processing Net Banking payment...");
        System.out.println("Net Banking payment successful.");

        return true;
    }
}
