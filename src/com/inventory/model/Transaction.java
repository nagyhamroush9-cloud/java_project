package com.inventory.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {
    private static int counter = 1;
    private int id;
    private int productId;
    private int quantityChange;
    private LocalDateTime date;
    private String reason;

    public Transaction(int productId, int quantityChange, String reason) {
        this.id = counter++;
        this.productId = productId;
        this.quantityChange = quantityChange;
        this.date = LocalDateTime.now();
        this.reason = reason;
    }

    public int getId() {
        return id;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantityChange() {
        return quantityChange;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getReason() {
        return reason;
    }

    @Override
    public String toString() {
        String type = (quantityChange > 0) ? "entrance" : "exit";
        return id + " | productId : " + productId + " | " + type + " | quantity : " + Math.abs(quantityChange) + " | reason : "
                + reason;
    }
}