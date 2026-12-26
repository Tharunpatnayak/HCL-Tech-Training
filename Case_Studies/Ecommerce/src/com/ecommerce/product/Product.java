package com.ecommerce.product;

public abstract class Product implements Comparable<Product> {

    private static int count = 1000;

    private final String productId;
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock) {
        this.productId = "PRODUCT_" + (++count);
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public abstract double calculateDiscount();

    public void reduceStock(int quantity) {
        if (quantity <= 0 || quantity > stock) {
            System.out.println("Invalid stock quantity.");
            return;
        }

        stock -= quantity;
    }

    @Override
    public int compareTo(Product product) {
        return this.productId.compareTo(product.productId);
    }

    @Override
    public String toString() {
        return "\nProduct ID: " + productId +
               "\nName: " + name +
               "\nPrice: " + price +
               "\nStock: " + stock +
               "\nDiscount: " + calculateDiscount();
    }
}
