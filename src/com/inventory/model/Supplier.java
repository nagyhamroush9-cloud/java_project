package com.inventory.model;

import java.io.Serializable;
public class Supplier implements Serializable {
    private static int counter = 1;
    private int id;
    private String name;
    private String type;
    private String phone;

    public Supplier(String name, String type, String phone) {
        this.id = counter++;
        this.name = name;
        this.type = type;
        this.phone = phone;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + type + " | " + phone;
    }
}