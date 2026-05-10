package com.inventory.service;

import com.inventory.dao.SupplierDAO;
import com.inventory.model.Supplier;
import java.util.List;

public class SupplierService {
    private final SupplierDAO supplierDAO = new SupplierDAO();

    public boolean addSupplier(String name, String type, String phone) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Validation Error: Supplier name cannot be empty!");
            return false;
        }
        if (type == null || (!type.equalsIgnoreCase("local") && !type.equalsIgnoreCase("international"))) {
            System.out.println("Validation Error: Type must be either 'local' or 'international'!");
            return false;
        }

        Supplier newSupplier = new Supplier(name, type, phone);
        supplierDAO.addSupplier(newSupplier);
        System.out.println("Supplier added successfully!");
        return true;
    }

    public void displayAllSuppliers() {
        List<Supplier> suppliers = supplierDAO.getAllSuppliers();

        if (suppliers.isEmpty()) {
            System.out.println("No suppliers available to display.");
            return;
        }
        

        System.out.println("\n Suppliers : \n");
        for (Supplier s : suppliers) {
            System.out.println("ID: " + s.getId() + " Name: " + s.getName() + " Type: " + s.getType() + " Phone: " + s.getPhone());
        }
    }

public Supplier getSupplierById(int id) {
    return supplierDAO.getSupplierById(id);
}
}