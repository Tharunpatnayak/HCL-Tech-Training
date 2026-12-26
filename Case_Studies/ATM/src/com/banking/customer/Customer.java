
package com.banking.customer;

public class Customer {

    private static int count = 1000;

    private final String customerId;
    private String name;
    private String email;
    private String phone;

    public Customer(String name, String email, String phone) {
        this.customerId = "customer_" + (++count);
        this.name = name;
        this.email = email;
        this.phone = phone;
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

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId +
               "\nName: " + name +
               "\nEmail: " + email +
               "\nPhone: " + phone;
    }
}
