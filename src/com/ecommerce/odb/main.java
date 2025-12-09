package com.ecommerce.odb;

import java.util.Date;
import java.util.List;

public class main {
    public static void main(String[] args) {
       
    	
        // 1. Create Product (Transient State)
        Product laptop = new Product("Laptop Pro X", 1500.00, 10);
        Product mouse = new Product("Wireless Mouse", 35.00, 50);
        
        // 2. Create Customer (Transient State)
        Customer alice = new Customer("Alice", "Smith", "alice@corp.net", "10 Elm St");
        
        // --- C: CREATE Operations ---
        
        DatabaseOperations.createEntity(laptop);
        DatabaseOperations.createEntity(mouse);
        DatabaseOperations.createEntity(alice);
        
        // To create the Order, we need the Product IDs after persistence.
        // In a real application, you'd find the IDs, but here we assume the first two products get IDs 1 and 2, and customer ID 1
        long laptopId = 1; 
        long mouseId = 2;
        long aliceId = 1; 
        
        // 3. Create Order
        Order order1 = new Order(new Date(), 1535.00, alice); // Laptop (1500) + Mouse (35)
        order1.addItem(laptopId, 1);
        order1.addItem(mouseId, 1);
        
        DatabaseOperations.createEntity(order1);
        
        // --- R: RETRIEVE Operations ---

        // Retrieve by ID
        Customer retrievedCustomer = DatabaseOperations.retrieveById(Customer.class, aliceId);
        System.out.println("\nRetrieved Customer: " + retrievedCustomer);

        // Retrieve all
        List<Product> allProducts = DatabaseOperations.retrieveAll(Product.class);
        System.out.println("\n--- All Products ---");
        allProducts.forEach(System.out::println);

        // --- U: UPDATE Operations ---
        
        // Update the laptop stock quantity
        DatabaseOperations.updateProductStock(laptopId, 8); // Stock from 10 to 8

        // Verify the update
        Product updatedLaptop = DatabaseOperations.retrieveById(Product.class, laptopId);
        System.out.println("\nStock check after update: " + updatedLaptop);
        
        // --- Q: QUERY Operations ---
        
        System.out.println("\n--- High-Value Customers (Threshold > 1000) ---");
        List<Customer> highValueCustomers = DatabaseOperations.getHighValueCustomers(1000.00);
        highValueCustomers.forEach(System.out::println);
        
        // --- D: DELETE Operations ---
        
        // Delete the mouse product
        DatabaseOperations.deleteEntity(Product.class, mouseId);

        // Verify deletion
        Product deletedProduct = DatabaseOperations.retrieveById(Product.class, mouseId);
        System.out.println("\nVerification after delete (should be null): " + deletedProduct);
    }
}
