package com.inventory.service;

import com.inventory.dao.ProductDAO;
import com.inventory.dao.TransactionDAO;
import com.inventory.model.Product;
import com.inventory.model.Transaction;
import java.util.List;

public class StockService {

    private ProductDAO productDAO = new ProductDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public boolean addStock(int productId, int quantity, String reason) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return false;
        }

        Product product = productDAO.getProductById(productId);
        if (product == null) {
            System.out.println("Product not found.");
            return false;
        }

        product.setQuantity(product.getQuantity() + quantity);
        Transaction transaction = new Transaction(productId, quantity, reason);
        transactionDAO.addTransaction(transaction);

        System.out.println("Added " + quantity + " units to product: " + product.getName());
        System.out.println("New quantity: " + product.getQuantity());
        return true;
    }

    public boolean removeStock(int productId, int quantity, String reason) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return false;
        }

        Product product = productDAO.getProductById(productId);
        if (product == null) {
            System.out.println("Product not found.");
            return false;
        }

        if (product.getQuantity() < quantity) {
            System.out.println("Insufficient stock. Available: " + product.getQuantity());
            return false;
        }

        product.setQuantity(product.getQuantity() - quantity);
        Transaction transaction = new Transaction(productId, -quantity, reason);
        transactionDAO.addTransaction(transaction);

        System.out.println("Removed " + quantity + " units from product: " + product.getName());
        System.out.println("Remaining quantity: " + product.getQuantity());
        return true;
    }

    public void displayProductTransactions(int productId) {
        Product product = productDAO.getProductById(productId);
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        List<Transaction> transactions = transactionDAO.getTransactionsByProduct(productId);
        System.out.println("\n--- Transaction log for product: " + product.getName() + " ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found for this product.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
    }
}