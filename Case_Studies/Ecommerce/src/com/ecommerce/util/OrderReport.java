package com.ecommerce.util;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.ecommerce.order.Order;

public class OrderReport {

    public void generateReport(List<? extends Order> orders) {

        try (FileWriter writer = new FileWriter("orders.txt")) {

            for (Order order : orders) {
                writer.write(order.toString());
                writer.write("\n----------------------\n");
            }

            System.out.println("Order report generated successfully.");

        } catch (IOException e) {
            System.out.println("Error generating report: " +
                               e.getMessage());
        }
    }
}
