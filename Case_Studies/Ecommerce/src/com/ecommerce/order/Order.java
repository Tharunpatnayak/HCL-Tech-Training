package com.ecommerce.order;

import java.time.LocalDateTime;
import com.ecommerce.customer.Customer;

public class Order {

    private static int count = 2999;

    private final String orderId;
    private Customer customer;
    private double totalAmount;
    private String status;
    private LocalDateTime orderDate;

    public Order(Customer customer, double totalAmount) {
        this.orderId = "ORDER_" + (++count);
        this.customer = customer;
        this.totalAmount = totalAmount;
        this.status = "PLACED";
        this.orderDate = LocalDateTime.now();
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "\nOrder ID: " + orderId +
               "\nCustomer: " + customer.getName() +
               "\nTotal Amount: " + totalAmount +
               "\nStatus: " + status +
               "\nOrder Date: " + orderDate;
    }
}
