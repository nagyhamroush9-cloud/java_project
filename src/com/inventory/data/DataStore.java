package com.inventory.data;

import com.inventory.model.*;
import java.util.*;
import java.io.*;

public class DataStore {
    public static List<Product> products = new ArrayList<>();
    public static List<Supplier> suppliers = new ArrayList<>();
    public static List<Transaction> transactions = new ArrayList<>();
    public static List<User> users = new ArrayList<>();

    private static final String FILE_NAME = "inventory_data.ser";

    public static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(products);
            oos.writeObject(suppliers);
            oos.writeObject(transactions);
            oos.writeObject(users);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No saved data found. Starting with empty data.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            products = (List<Product>) ois.readObject();
            suppliers = (List<Supplier>) ois.readObject();
            transactions = (List<Transaction>) ois.readObject();
            users = (List<User>) ois.readObject();
            System.out.println("Data loaded successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}