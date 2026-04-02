package com.example;

import com.example.dao.ProductDAO;
import com.example.model.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // CREATE
        Product p1 = new Product("Laptop", "Gaming Laptop", 80000, 10);
        dao.save(p1);

        Product p2 = new Product("Phone", "Android Phone", 20000, 5);
        dao.save(p2);

        System.out.println("Products inserted!");

        // READ
        Product fetched = dao.get(1);
        if (fetched != null) {
            System.out.println("Fetched Product: " + fetched.getName());
        }

        // UPDATE
        fetched.setPrice(75000);
        dao.update(fetched);
        System.out.println("Product updated!");

        // DELETE
        dao.delete(2);
        System.out.println("Product deleted!");
    }
}