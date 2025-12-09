package com.ecommerce.odb;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class ECommerceGUI extends JFrame {

    private JTabbedPane tabbedPane;
    private JPanel customerPanel;
    private JTable customerTable;
    private DefaultTableModel customerTableModel;

    public ECommerceGUI() {
        setTitle("E-commerce OODBMS (ObjectDB/JPA)");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        tabbedPane = new JTabbedPane();
        
        // Add the primary tabs
        customerPanel = createCustomerPanel();
        tabbedPane.addTab("Customer CRUD", customerPanel);
        tabbedPane.addTab("Product CRUD", new JPanel()); // Placeholder
        tabbedPane.addTab("Order Placement", new JPanel()); // Placeholder

        add(tabbedPane);
        setVisible(true);
    }
    
    // --- 2. Customer Panel Implementation ---
    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        
        // --- Input Form (North) ---
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        JTextField txtFirstName = new JTextField();
        JTextField txtLastName = new JTextField();
        JTextField txtEmail = new JTextField();
        JTextField txtAddress = new JTextField();

        inputPanel.add(new JLabel("First Name:"));
        inputPanel.add(txtFirstName);
        inputPanel.add(new JLabel("Last Name:"));
        inputPanel.add(txtLastName);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(txtEmail);
        inputPanel.add(new JLabel("Address:"));
        inputPanel.add(txtAddress);
        
        // --- Buttons (Center/South) ---
        JButton btnAdd = new JButton("Add New Customer (CREATE)");
        JButton btnRefresh = new JButton("Refresh Table (RETRIEVE)");
        
        // Initialize Table
        String[] columns = {"ID", "First Name", "Last Name", "Email", "Address"};
        customerTableModel = new DefaultTableModel(columns, 0);
        customerTable = new JTable(customerTableModel);
        
        // Add Action Listener for CREATE (Add Button)
        btnAdd.addActionListener((ActionEvent e) -> {
            // 1. Create the new Customer entity
            Customer newCustomer = new Customer(
                txtFirstName.getText(),
                txtLastName.getText(),
                txtEmail.getText(),
                txtAddress.getText()
            );
            
            // 2. Call the persistence method
            DatabaseOperations.createEntity(newCustomer);
            
            // 3. Clear fields
            txtFirstName.setText("");
            txtLastName.setText("");
            txtEmail.setText("");
            txtAddress.setText("");
            
            // 4. Refresh the table to see the new customer
            loadCustomerTable();
            JOptionPane.showMessageDialog(this, "Customer added successfully!");
        });
        
        // Add Action Listener for RETRIEVE (Refresh Button)
        btnRefresh.addActionListener((ActionEvent e) -> {
            loadCustomerTable();
        });

        // Layout the components
        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.add(btnAdd);
        controlPanel.add(btnRefresh);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(customerTable), BorderLayout.CENTER);
        panel.add(controlPanel, BorderLayout.SOUTH);
        
        // Initial load of data
        loadCustomerTable(); 
        
        return panel;
    }

    // --- 3. Data Loading Method (Using DatabaseOperations) ---
    private void loadCustomerTable() {
        // Clear old data
        customerTableModel.setRowCount(0); 

        // Retrieve all Customer entities from the DB
        List<Customer> customers = DatabaseOperations.retrieveAll(Customer.class);
        
        // Populate the table model
        for (Customer cust : customers) {
            Object[] row = new Object[]{
                cust.getCustomer_id(),
                cust.getFirst_name(),
                cust.getLast_name(),
                cust.getEmail(),
                cust.getAddress()
            };
            customerTableModel.addRow(row);
        }
    }
    
    // --- 4. Main Method to launch the GUI ---
    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread (standard Swing practice)
        SwingUtilities.invokeLater(() -> new ECommerceGUI());
    }
}