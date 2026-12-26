package com.ecommerce.cart;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart<T extends CartItem> {

    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
        System.out.println("Item added to cart.");
    }

    public void removeItem(T item) {
        items.remove(item);
        System.out.println("Item removed from cart.");
    }

    public double calculateTotal() {
        double total = 0;

        for (T item : items) {
            total += item.subtotal();
        }

        return total;
    }

    public void displayCart() {
        for (T item : items) {
            System.out.println(item);
            System.out.println("----------------------");
        }
    }

    public List<T> getItems() {
        return items;
    }
}
