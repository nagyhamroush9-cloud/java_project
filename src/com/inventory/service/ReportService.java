package com.inventory.service;

import com.inventory.dao.ProductDAO;
import com.inventory.dao.TransactionDAO;
import com.inventory.model.Product;
import com.inventory.model.Transaction;
import com.inventory.model.Supplier;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class ReportService {

    private ProductDAO productDAO = new ProductDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public List<Product> searchProductByName(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            System.out.println("Please enter a product name to search.");
            return new ArrayList<>();
        }

        List<Product> results = productDAO.getAllProducts().stream()
                .filter(p -> p.getName().toLowerCase().contains(searchTerm.toLowerCase()))
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("No products found with this name.");
        }
        return results;
    }

    public double getTotalInventoryValue() {
        double total = 0;
        for (Product p : productDAO.getAllProducts()) {
            total = total + (p.getQuantity() * p.getPrice());
        }
        return total;
    }

    public void displayTotalInventoryValue() {
        System.out.println("\n=========================================");
        System.out.println("Total Inventory Value: " + getTotalInventoryValue() + " EGP");
        System.out.println("=========================================");
    }

    public void displayMostMovingProducts() {
        List<Transaction> transactions = transactionDAO.getAllTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded yet.");
            return;
        }

        Map<Integer, Integer> productMovement = new HashMap<>();

        for (Transaction t : transactions) {
            int productId = t.getProductId();
            int movement = Math.abs(t.getQuantityChange());
            productMovement.put(productId, productMovement.getOrDefault(productId, 0) + movement);
        }

        System.out.println("\nMost Moving Products");
        System.out.println("=========================================");

        productMovement.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(5)
                .forEach(entry -> {
                    Product p = productDAO.getProductById(entry.getKey());
                    if (p != null) {
                        System.out.println(
                                "Product: " + p.getName() + " | Total Movement: " + entry.getValue() + " units");
                    }
                });
        System.out.println("=========================================");
    }

    public void displayFullReport() {
        System.out.println("\n=========================================");
        System.out.println("COMPLETE INVENTORY REPORT");
        System.out.println("=========================================");

        displayTotalInventoryValue();

        System.out.println("\nAll Products:");
        System.out.println("-----------------------------------------");
        List<Product> products = productDAO.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("No products available.");
        } else {
            for (Product p : products) {
                System.out.println(p);
            }
        }

        System.out.println("\nLow Stock Alerts:");
        System.out.println("-----------------------------------------");
        AlertService alertService = new AlertService();
        alertService.checkLowStock();

        displayMostMovingProducts();
    }

    public void displaySupplierReport() {
        SupplierService supplierService = new SupplierService();
        supplierService.displayAllSuppliers();

        System.out.println("\nProducts by Supplier:");
        System.out.println("-----------------------------------------");
        for (Product p : productDAO.getAllProducts()) {
            if (p.getSupplierId() != 0) {
                SupplierService ss = new SupplierService();
                Supplier supplier = ss.getSupplierById(p.getSupplierId());
                String supplierName = (supplier != null) ? supplier.getName() : "Unknown";
                System.out.println(p.getName() + " -> " + supplierName);
            }
        }
    }
}