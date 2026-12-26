package com.ecommerce.order;

import java.util.LinkedList;
import java.util.Queue;

import com.ecommerce.payment.Payment;
import com.ecommerce.exception.*;
import com.ecommerce.cart.CartItem;
import com.ecommerce.inventory.InventoryService;

public class OrderService {

    private Queue<Order> pendingOrders = new LinkedList<>();

    public void placeOrder(Order order, Payment payment)
            throws PaymentFailedException {

        if (order == null || payment == null ||
            order.getTotalAmount() <= 0) {

            throw new PaymentFailedException(
                    "Invalid order or payment details.");
        }

        if (payment.pay(order.getTotalAmount())) {
            pendingOrders.add(order);
            System.out.println("Order placed successfully.");
        } else {
            throw new PaymentFailedException(
                    "Payment was unsuccessful.");
        }
    }

    public <T extends CartItem> void placeOrder(
            Order order, Payment payment,
            java.util.List<T> items,
            InventoryService inventoryService)
            throws PaymentFailedException, OutOfStockException {

        if (order == null || payment == null ||
            items == null || inventoryService == null ||
            order.getTotalAmount() <= 0) {

            throw new PaymentFailedException("Invalid order details.");
        }

        for (T item : items) {
            if (item.getQuantity() <= 0 ||
                item.getProduct().getStock() < item.getQuantity()) {

                throw new OutOfStockException(
                        "Insufficient stock for " +
                        item.getProduct().getName());
            }
        }

        if (payment.pay(order.getTotalAmount())) {

            for (T item : items) {
                inventoryService.checkAndReduceStock(
                        item.getProduct(), item.getQuantity());
            }

            pendingOrders.add(order);
            System.out.println("Order placed successfully.");

        } else {
            throw new PaymentFailedException(
                    "Payment was unsuccessful.");
        }
    }

    public void processNextOrder() {

        Order order = pendingOrders.poll();

        if (order != null) {
            order.updateStatus("PROCESSED");

            System.out.println("Order processed: " +
                               order.getOrderId());
        } else {
            System.out.println("No pending orders.");
        }
    }
}
