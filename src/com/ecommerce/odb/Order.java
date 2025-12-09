package com.ecommerce.odb;

import javax.persistence.*;
import java.util.*;

@Entity
public class Order {
    
    // Attributes
    @Id 
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long Order_id;
    private Date Order_date;
    private double total_amount;
    
    // Relationship: Many Orders belong to One Customer
    @ManyToOne 
    @JoinColumn(name = "customer_fk") // Foreign key column in the Order table
    private Customer customer;
    
    // Stores the ordered items and quantities. 
    // Key: Product ID (Long), Value: Quantity (Integer)
    private Map<Long, Integer> items = new HashMap<>(); 

    // Constructors
    public Order() {
        // Empty constructor required by JPA
    }

    public Order(Date order_date, double total_amount, Customer customer) {
        this.Order_date = order_date;
        this.total_amount = total_amount;
        this.customer = customer;
        
    }
    
   
    public long getOrder_id() {
        return Order_id;
    }

    public void setOrder_id(long order_id) {
        this.Order_id = order_id;
    }

    public Date getOrder_date() {
        return Order_date;
    }

    public void setOrder_date(Date order_date) {
        this.Order_date = order_date;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Map<Long, Integer> getItems() {
        return items;
    }

    public void setItems(Map<Long, Integer> items) {
        this.items = items;
    }
    
    public void addItem(long product_id, int quantity) {
        this.items.put(product_id, quantity);
    }
    
    @Override
    public String toString() {
        return "Order [ID: " + Order_id + ", Date: " + Order_date + ", Total: " + total_amount + ", Customer ID: " + (customer != null ? customer.getCustomer_id() : "N/A") + "]";
    }
}