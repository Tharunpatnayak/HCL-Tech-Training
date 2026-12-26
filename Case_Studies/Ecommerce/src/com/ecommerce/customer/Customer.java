package com.ecommerce.customer;

public class Customer {

    private static int count = 1000;

    private final String customerId;
    private String name;
    private String email;

    public Customer(String name, String email) {
        this.customerId = "customer_" + (++count);
        this.name = name;
        this.email = email;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId +
               "\nName: " + name +
               "\nEmail: " + email;
    }
}
