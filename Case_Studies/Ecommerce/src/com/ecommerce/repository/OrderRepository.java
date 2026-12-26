package com.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.order.Order;

public class OrderRepository<T extends Order> {

    private List<T> orders = new ArrayList<>();

    public void save(T order) {
        orders.add(order);
        System.out.println("Order saved successfully.");
    }

    public List<T> findAll() {
        return orders;
    }
}
