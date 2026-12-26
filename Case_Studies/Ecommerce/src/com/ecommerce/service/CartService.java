package com.ecommerce.service;

import com.ecommerce.cart.ShoppingCart;
import com.ecommerce.cart.CartItem;
import com.ecommerce.exception.InvalidCouponException;

public class CartService {

    public <T extends CartItem> void addItem(
            ShoppingCart<T> cart, T item) {

        cart.addItem(item);
    }

    public <T extends CartItem> void removeItem(
            ShoppingCart<T> cart, T item) {

        cart.removeItem(item);
    }

    public <T extends CartItem> double calculateTotal(
            ShoppingCart<T> cart) {

        return cart.calculateTotal();
    }

    public double applyCoupon(double total, String couponCode)
            throws InvalidCouponException {

        if (couponCode == null) {
            throw new InvalidCouponException("Invalid coupon code.");
        }

        if (couponCode.equalsIgnoreCase("SAVE10")) {
            return total - (total * 10 / 100);
        }

        throw new InvalidCouponException(
                "Invalid or expired coupon.");
    }
}
