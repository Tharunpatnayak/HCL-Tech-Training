package com.ecommerce.product;

public class Electronics extends Product {

    private int warrantyMonths;

    public Electronics(String name, double price, int stock,
                       int warrantyMonths) {
        super(name, price, stock);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 10 / 100;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nCategory: Electronics" +
               "\nWarranty: " + warrantyMonths + " months";
    }
}
