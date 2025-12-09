package com.ecommerce.odb;

import javax.persistence.*;
import java.util.*;

public class DatabaseOperations {

    private static final String DB_NAME = "ECommerceDB.odb";

    
    
    public static void createEntity(Object entity){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_NAME);
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
            System.out.println("SUCCESS: Created and persisted entity: " + entity.getClass().getSimpleName());
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("ERROR during creation: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }

    // --- 2. RETRIEVE Operations (Find & Queries) ---

    // Retrieve by ID (Find)
    public static <T> T retrieveById(Class<T> entityClass, long id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_NAME);
        EntityManager em = emf.createEntityManager();

        T entity = em.find(entityClass, id);
        
        em.close();
        emf.close();
        return entity;
    }

    // Retrieve all (Simple JPQL Query)
    public static <T> List<T> retrieveAll(Class<T> entityClass) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_NAME);
        EntityManager em = emf.createEntityManager();
        
        // Example: SELECT c FROM Customer c
        String queryStr = "SELECT e FROM " + entityClass.getSimpleName() + " e";

        
        TypedQuery<T> query = em.createQuery(queryStr, entityClass); 
        List<T> results = query.getResultList();

        em.close();
        emf.close();
        return results;
    }

    // --- 3. UPDATE Operations (Managed State) ---
    
    // Update Product Stock
    public static void updateProductStock(long id, int newStock) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_NAME);
        EntityManager em = emf.createEntityManager();
        
        Product product = em.find(Product.class, id);
        
        if (product != null) {
            try {
                em.getTransaction().begin();
                product.setStock_quantity(newStock); 
                em.getTransaction().commit(); // Changes are synchronized with DB
                System.out.println("SUCCESS: Updated Product ID " + id + " stock to " + newStock);
            } catch (Exception e) {
                if (em.getTransaction().isActive()) em.getTransaction().rollback();
                System.err.println("ERROR updating product stock: " + e.getMessage());
            }
        } else {
            System.out.println("FAILURE: Product ID " + id + " not found for update.");
        }
        em.close();
        emf.close();
    }
    
    // --- 4. DELETE Operations (Remove) ---
    
    public static <T> void deleteEntity(Class<T> entityClass, long id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_NAME);
        EntityManager em = emf.createEntityManager();
        
        T entity = em.find(entityClass, id);
        
        if (entity != null) {
            try {
                em.getTransaction().begin();
                em.remove(entity);
                em.getTransaction().commit(); // Deletes it from the database
                System.out.println("SUCCESS: Deleted " + entityClass.getSimpleName() + " with ID " + id);
            } catch (Exception e) {
                if (em.getTransaction().isActive()) em.getTransaction().rollback();
                System.err.println("ERROR deleting entity: " + e.getMessage());
            }
        } else {
            System.out.println("FAILURE: " + entityClass.getSimpleName() + " with ID " + id + " not found.");
        }
        em.close();
        emf.close();
    }
    
    // --- 5. Custom JPQL Query Example ---

    // Find all Customers who placed an Order with total amount greater than a threshold
    public static List<Customer> getHighValueCustomers(double threshold) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_NAME);
        EntityManager em = emf.createEntityManager();
        
        
        TypedQuery<Customer> query = em.createQuery(
            "SELECT DISTINCT c FROM Customer c JOIN c.orders o WHERE o.total_amount > :amount", 
            Customer.class
        );
        
     
        query.setParameter("amount", threshold);

        List<Customer> results = query.getResultList();
        
        em.close();
        emf.close();
        return results;
    }
}