package com.ecommerce.repository;

import java.util.HashMap;
import java.util.Map;

import com.ecommerce.product.Product;

public class ProductRepository<T extends Product> {

    private Map<String, T> products = new HashMap<>();

    public void addProduct(T product) {
        products.put(product.getProductId(), product);
        System.out.println("Product added successfully.");
    }

    public T findProduct(String productId) {
        return products.get(productId);
    }

    public void displayProducts() {
        for (T product : products.values()) {
            System.out.println(product);
            System.out.println("----------------------");
        }
    }

    public void deleteProduct(String productId) {
        if (products.remove(productId) != null) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    public Map<String, T> getProducts() {
        return products;
    }
}
