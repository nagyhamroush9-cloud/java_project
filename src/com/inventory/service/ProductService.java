package com.inventory.service;

import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;
import java.util.List;

public class ProductService {

    private ProductDAO productDAO = new ProductDAO();

    public boolean addProduct(String name, int quantity, double price, int supplierId, int minStock) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Validation Error: Product name cannot be empty");
            return false;
        }
        if (quantity < 0) {
            System.out.println("Validation Error: Quantity cannot be negative");
            return false;
        }
        if (price <= 0) {
            System.out.println("Validation Error: Price must be greater than zero");
            return false;
        }
        if (minStock < 0) {
            System.out.println("Validation Error: Minimum stock cannot be negative");
            return false;
        }

        Product newProduct = new Product(name, quantity, price, supplierId, minStock);
        productDAO.addProduct(newProduct);
        System.out.println("Product added successfully");
        return true;
    }

    public void displayAllProducts() {
        List<Product> products = productDAO.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No products available to display.");
            return;
        }

        System.out.println("\nAll Products\n");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public Product getProductById(int id) {
        return productDAO.getProductById(id);
    }

    public boolean updateProduct(int id, String name, int quantity, double price, int minStock) {
        return productDAO.updateProduct(id, name, quantity, price, minStock);
    }

    public boolean deleteProduct(int id) {
        return productDAO.deleteProduct(id);
    }
}