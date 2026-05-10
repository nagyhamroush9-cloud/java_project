package com.inventory.service;

import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;
import java.util.List;
import java.util.ArrayList;
public class AlertService {
     
    private ProductDAO productDAO = new ProductDAO();

    public void checkLowStock() {
        List<Product> allProducts = productDAO.getAllProducts();
        boolean found = false;
        
        System.out.println("\nLow Stock Alerts");
        System.out.println("==================");
        
        for (Product p : allProducts) {
            if (p.getQuantity() <= p.getMinStock()) {
                System.out.println("ALERT: Product '" + p.getName() + "' is low on stock!");
                System.out.println("   Current: " + p.getQuantity() + " | Minimum: " + p.getMinStock());
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("All stock levels are sufficient.");
        }
        System.out.println("==================");
    }
    
    public List<Product> getLowStockProducts() {
        List<Product> allProducts = productDAO.getAllProducts();
        List<Product> lowStockList = new ArrayList<>();
        
        for (Product p : allProducts) {
            if (p.getQuantity() <= p.getMinStock()) {
                lowStockList.add(p);
            }
        }
        return lowStockList;
    }
}

