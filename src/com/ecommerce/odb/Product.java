package com.ecommerce.odb;

import javax.persistence.*;

@Entity
public class Product {
    
    // Attributes
    @Id 
    @GeneratedValue(strategy = GenerationType.AUTO) // Auto-generated Primary Key
    private long product_id;
    private String name;
    private double price;
    private int stock_quantity;

    // Constructors
    public Product() {
        // Empty constructor required by JPA
    }

    public Product(String name, double price, int stock_quantity) {
        this.name = name;
        this.price = price;
        this.stock_quantity = stock_quantity;
    }

    // Getters and Setters
    public long getProduct_id() {
        return product_id;
    }

    public void setProduct_id(long product_id) {
        this.product_id = product_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock_quantity() {
        return stock_quantity;
    }

    public void setStock_quantity(int stock_quantity) {
        this.stock_quantity = stock_quantity;
    }
    
    @Override
    public String toString() {
        return "Product [ID: " + product_id + ", Name: " + name + ", Price: " + price + ", Stock: " + stock_quantity + "]";
    }
}
