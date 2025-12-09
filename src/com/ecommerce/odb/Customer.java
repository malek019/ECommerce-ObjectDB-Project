package com.ecommerce.odb;

import javax.persistence.*;
import java.util.*;

@Entity
public class Customer {
    
    // Attributes
    @Id 
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long customer_id;
    private String first_name;
    private String last_name;
    private String email;
    private String address;
    
    // Relationship: One Customer can have Many Orders
    // mappedBy specifies the field in the 'Order' class that owns the relationship
    @OneToMany(mappedBy="customer", cascade=CascadeType.ALL, orphanRemoval=true)
    private List<Order> orders = new ArrayList<>(); 

    // Constructors
    public Customer() {
        // Empty constructor required by JPA
    }

    public Customer(String first_name, String last_name, String email, String address) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.address = address;
    }

    // Getters and Setters
    public long getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(long customer_id) {
        this.customer_id = customer_id;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    
    
    @Override
    public String toString() {
        return "Customer [ID: " + customer_id + ", Name: " + first_name + " " + last_name + ", Email: " + email + "]";
    }
}