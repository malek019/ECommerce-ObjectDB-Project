# E-commerce Object-Oriented Database Project

This project implements a complete Object-Oriented Database Management System (OODBMS) for a simple e-commerce application using **Java Persistence API (JPA)** and the **ObjectDB** provider.

It utilizes three core entity types to manage customer data, product inventory, and customer orders, and includes a Graphical User Interface (GUI) for interactive data management.

---

## 🛠️ Project Features and Implementation

This application fully meets the project requirements by implementing the following features:

### 1. Persistent Entities (Object-Relational Mapping)
The database structure is built around three core Java Entity classes:
* `Customer.java` (Manages user accounts and history)
* `Product.java` (Manages inventory items)
* `Order.java` (Manages transaction details and relationships between Customer and Product)

### 2. Core Database Operations (CRUD)
The `DatabaseOperations.java` class provides transactional methods for:
* **C**reate: Persisting new Customer, Product, and Order entities.
* **R**etrieve: Fetching entities by ID and retrieving all entities (using JPQL queries).
* **U**pdate: Modifying existing entities (e.g., updating product stock).
* **D**elete: Removing entities from the database.

### 3. Bonus Objective: Graphical User Interface (GUI)
* The `ECommerceGUI.java` class provides a user-friendly interface built with Java Swing.
* It allows users to interact with the database (CREATE and RETRIEVE operations) without needing to modify the `Main.java` driver.

### 4. Database Access
* The project uses the ObjectDB database file named **`ECommerceDB.odb`**.

---

## 👥 Team Contribution Breakdown

Malek amgad fathy (G2) 
Amr ahmed elsayed tolba (G2)

The following is a list of contributions for this project:

| Team Member | Contribution Area |
| :--- | :--- |
| **[malek amgad fathy]** | **All Code Implementation**, including Entity Classes, CRUD Operations, **Database Setup**, and **GUI Development**. |
| **Amr ahmed elsayed tolba** | **Documentation** (Project Report/Slides) and **UML Class Diagram** generation. |

