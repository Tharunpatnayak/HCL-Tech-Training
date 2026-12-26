package com.ecommerce.inventory;

import com.ecommerce.product.Product;
import com.ecommerce.exception.OutOfStockException;

public class InventoryService {

    public void checkAndReduceStock(Product product, int quantity)
            throws OutOfStockException {

        if (quantity <= 0) {
            throw new OutOfStockException(
                    "Quantity must be greater than zero.");
        }

        if (product.getStock() < quantity) {
            throw new OutOfStockException(
                    "Requested quantity is not available.");
        }

        product.reduceStock(quantity);

        System.out.println("Stock updated successfully.");
    }
}
