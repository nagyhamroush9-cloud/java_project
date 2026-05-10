package com.inventory.dao;

import com.inventory.model.Product;
import com.inventory.data.DataStore;
import java.util.List;
import java.util.ArrayList;

public class ProductDAO {

    public void addProduct(Product product) {
        DataStore.products.add(product);
        System.out.println("Product added successfully: " + product.getName());
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(DataStore.products);
    }

    public Product getProductById(int id) {
        for (Product product : DataStore.products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public boolean updateProduct(int id, String newName, int newQuantity, double newPrice, int newMinStock) {
        Product product = getProductById(id);
        if (product != null) {
            product.setName(newName);
            product.setQuantity(newQuantity);
            product.setPrice(newPrice);
            product.setMinStock(newMinStock);
            System.out.println("Product updated successfully");
            return true;
        }
        System.out.println("Product not found");
        return false;
    }

    public boolean deleteProduct(int id) {
        boolean removed = DataStore.products.removeIf(product -> product.getId() == id);
        if (removed) {
            System.out.println("Product deleted successfully");
        } else {
            System.out.println("Product not found");
        }
        return removed;
    }
}