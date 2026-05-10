package com.inventory.model;

import java.io.Serializable;
public class Product implements Serializable {
    private static int counter = 1;
    private int id;
    private String name;
    private int quantity;
    private double price;
    private int supplierId;
    private int minStock;

    public Product(String name, int quantity, double price, int supplierId, int minStock) {
        this.id = counter++;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.supplierId = supplierId;
        this.minStock = minStock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public int getMinStock() {
        return minStock;
    }

    public void setMinStock(int minStock) {
        this.minStock = minStock;
    }

    @Override
    public String toString() {
        return id + " | " + name + " |Quantity : " + quantity + " | price : " + price + " | minimum stock : " + minStock;
    }
}