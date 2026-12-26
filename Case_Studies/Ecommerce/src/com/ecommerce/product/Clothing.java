package com.ecommerce.product;

public class Clothing extends Product {

    private String size;

    public Clothing(String name, double price, int stock,
                    String size) {
        super(name, price, stock);
        this.size = size;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 15 / 100;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nCategory: Clothing" +
               "\nSize: " + size;
    }
}
