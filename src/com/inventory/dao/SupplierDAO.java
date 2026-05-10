package com.inventory.dao;

import com.inventory.model.Supplier;
import com.inventory.data.DataStore;
import java.util.List;
import java.util.ArrayList;

public class SupplierDAO {
    public void addSupplier(Supplier supplier) {
        DataStore.suppliers.add(supplier);
        System.out.println("Supplier added successfully");
    }
    
    public List<Supplier> getAllSuppliers() {
        return new ArrayList<>(DataStore.suppliers);
    }
    
    public Supplier getSupplierById(int id) {
        for (Supplier supplier : DataStore.suppliers) {
            if (supplier.getId() == id) {
                return supplier;
            }
        }
        return null;
    }
    
    public boolean updateSupplier(int id, Supplier newData) {
        for (int i = 0; i < DataStore.suppliers.size(); i++) {
            if (DataStore.suppliers.get(i).getId() == id) {
                DataStore.suppliers.set(i, newData);
                System.out.println("Supplier updated successfully");
                return true;
            }
        }
        System.out.println("Supplier not found");
        return false;
    }
    
    public boolean deleteSupplier(int id) {
        boolean removed = DataStore.suppliers.removeIf(s -> s.getId() == id);
        if (removed) {
            System.out.println("Supplier deleted successfully");
        } else {
            System.out.println("Supplier not found");
        }
        return removed;
    }
}