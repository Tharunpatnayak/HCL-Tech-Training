package com.ecommerce.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.ecommerce.product.Product;
import com.ecommerce.repository.ProductRepository;

public class ProductService {

    private ProductRepository<Product> repository;

    public ProductService(ProductRepository<Product> repository) {
        this.repository = repository;
    }

    public Product search(String productId) {
        return repository.findProduct(productId);
    }

    public List<Product> search(String name, boolean byName) {
        List<Product> result = new ArrayList<>();

        if (byName) {
            for (Product product : repository.getProducts().values()) {
                if (product.getName().equalsIgnoreCase(name)) {
                    result.add(product);
                }
            }
        }

        return result;
    }

    public List<Product> search(double minPrice, double maxPrice) {
        List<Product> result = new ArrayList<>();

        for (Product product : repository.getProducts().values()) {
            if (product.getPrice() >= minPrice &&
                product.getPrice() <= maxPrice) {
                result.add(product);
            }
        }

        return result;
    }

    public void displayProducts(List<? extends Product> products) {
        for (Product product : products) {
            System.out.println(product);
            System.out.println("----------------------");
        }
    }

    public void sortByPrice(List<Product> products) {
        products.sort(Comparator.comparingDouble(Product::getPrice));
    }
}
