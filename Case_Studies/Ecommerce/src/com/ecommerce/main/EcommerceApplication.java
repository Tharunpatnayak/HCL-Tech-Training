package com.ecommerce.main;

import java.util.List;

import com.ecommerce.customer.Customer;
import com.ecommerce.product.*;
import com.ecommerce.cart.*;
import com.ecommerce.payment.*;
import com.ecommerce.order.*;
import com.ecommerce.service.*;
import com.ecommerce.repository.*;
import com.ecommerce.inventory.*;
import com.ecommerce.exception.*;
import com.ecommerce.util.OrderReport;

public class EcommerceApplication {

    public static void main(String[] args) {

        try {

            Customer customer = new Customer(
                    "c1", "c1@gmail.com");

            System.out.println("CUSTOMER DETAILS");
            System.out.println(customer);

            Electronics laptop = new Electronics(
                    "Laptop", 60000, 10, 24);

            Clothing shirt = new Clothing(
                    "Shirt", 1500, 20, "L");

            Book book = new Book(
                    "Java Programming", 800, 15, "James Gosling");

            ProductRepository<Product> productRepository =
                    new ProductRepository<>();

            productRepository.addProduct(laptop);
            productRepository.addProduct(shirt);
            productRepository.addProduct(book);

            System.out.println("\nAVAILABLE PRODUCTS");
            productRepository.displayProducts();

            ProductService productService =
                    new ProductService(productRepository);

            System.out.println("\nSEARCH PRODUCT BY ID");

            Product searchProduct =
                    productService.search(laptop.getProductId());

            System.out.println(searchProduct);

            System.out.println("\nSEARCH PRODUCT BY NAME");

            List<Product> searchResult =
                    productService.search("Shirt", true);

            productService.displayProducts(searchResult);

            System.out.println("\nSEARCH PRODUCT BY PRICE");

            List<Product> priceResult =
                    productService.search(500, 2000);

            productService.displayProducts(priceResult);

            ShoppingCart<CartItem> cart = new ShoppingCart<>();

            CartItem item1 = new CartItem(laptop, 1);
            CartItem item2 = new CartItem(shirt, 2);
            CartItem item3 = new CartItem(book, 1);

            cart.addItem(item1);
            cart.addItem(item2);
            cart.addItem(item3);

            System.out.println("\nSHOPPING CART");
            cart.displayCart();

            CartService cartService = new CartService();

            double total = cartService.calculateTotal(cart);

            System.out.println("\nCART TOTAL: " + total);

            try {

                double finalAmount =
                        cartService.applyCoupon(total, "SAVE10");

                System.out.println(
                        "Amount after coupon: " + finalAmount);

                Order order = new Order(customer, finalAmount);

                Payment payment = new UPI();

                InventoryService inventoryService =
                        new InventoryService();

                OrderService orderService = new OrderService();

                System.out.println("\nORDER PLACEMENT");

                orderService.placeOrder(
                        order,
                        payment,
                        cart.getItems(),
                        inventoryService);

                OrderRepository<Order> orderRepository =
                        new OrderRepository<>();

                orderRepository.save(order);

                System.out.println("\nPROCESSING ORDER");

                orderService.processNextOrder();

                System.out.println("\nORDER HISTORY");

                for (Order savedOrder : orderRepository.findAll()) {
                    System.out.println(savedOrder);
                }

                OrderReport report = new OrderReport();

                report.generateReport(orderRepository.findAll());

            } catch (InvalidCouponException e) {

                System.out.println(e.getMessage());

            } catch (PaymentFailedException e) {

                System.out.println(e.getMessage());

            } catch (OutOfStockException e) {

                System.out.println(e.getMessage());
            }

            System.out.println("\nINVALID COUPON TEST");

            try {
                cartService.applyCoupon(total, "SAVE50");
            } catch (InvalidCouponException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("\nUPDATED INVENTORY");
            productRepository.displayProducts();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            System.out.println("\nE-Commerce Application Completed.");
        }
    }
}
