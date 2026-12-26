package com.cvr.productapp;

import java.sql.*;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/product_db";
        String username = "username";
        String password = "password";
        Product product = new Product(1, "Laptop", 1000.00);

        try (Connection con =getConnection(url, username, password)) {
            save(product, con);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static Connection getConnection(String url, String username, String password) throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
    public static void save(Product product, Connection con) {
        try(Statement st=con.createStatement()) {
            String sql = "INSERT INTO products (pid, pname, pprice) VALUES ("+product.getId()+", '"+product.getName()+"', "+product.getPrice()+")";
            st.executeUpdate(sql);
            System.out.println("Product saved successfully!"+product);

    }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
