package com.ecommerce.product;

public class Book extends Product {

    private String author;

    public Book(String name, double price, int stock,
                String author) {
        super(name, price, stock);
        this.author = author;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 5 / 100;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nCategory: Book" +
               "\nAuthor: " + author;
    }
}
