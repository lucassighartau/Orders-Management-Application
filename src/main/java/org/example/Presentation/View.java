package org.example.Presentation;

import javax.swing.*;
import java.awt.*;

/**
 * Main GUI window of the application.
 * Contains tabs for managing clients, products, and orders.
 */
public class View extends JFrame {

    private JTabbedPane mainTabbedPane;

    private JPanel clientPanel;
    private JTextField clientIdField = new JTextField(5);
    private JTextField clientNameField = new JTextField(15);
    private JTextField clientEmailField = new JTextField(15);
    private JTextField clientAddressField = new JTextField(15);
    private JButton clientInsertBtn = new JButton("Add Client");
    private JButton clientUpdateBtn = new JButton("Edit Client");
    private JButton clientDeleteBtn = new JButton("Delete Client");
    private JTable clientTable = new JTable();
    private JScrollPane clientScrollPane = new JScrollPane(clientTable);

    private JPanel productPanel;
    private JTextField productIdField = new JTextField(5);
    private JTextField productNameField = new JTextField(15);
    private JTextField productPriceField = new JTextField(10);
    private JTextField productStockField = new JTextField(10);
    private JButton productInsertBtn = new JButton("Add Product");
    private JButton productUpdateBtn = new JButton("Edit Product");
    private JButton productDeleteBtn = new JButton("Delete Product");
    private JTable productTable = new JTable();
    private JScrollPane productScrollPane = new JScrollPane(productTable);

    private JPanel orderPanel;
    private JComboBox<String> clientComboBox = new JComboBox<>();
    private JComboBox<String> productComboBox = new JComboBox<>();
    private JTextField orderQtyField = new JTextField(5);
    private JButton orderSubmitBtn = new JButton("Place Order");
    private JTable orderTable = new JTable();
    private JScrollPane orderScrollPane = new JScrollPane(orderTable);

    private JButton addToCartBtn = new JButton("Add to Cart");
    private JTextArea cartArea = new JTextArea(5, 30);

    /**
     * Builds the main window and initializes all UI panels.
     */
    public View() {
        this.setTitle("Warehouse Orders Management");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(950, 600);
        this.setLocationRelativeTo(null);

        mainTabbedPane = new JTabbedPane();

        initClientPanel();
        mainTabbedPane.addTab("Manage Clients", clientPanel);

        initProductPanel();
        mainTabbedPane.addTab("Manage Products", productPanel);

        initOrderPanel();
        mainTabbedPane.addTab("Place Orders", orderPanel);

        this.add(mainTabbedPane);
    }

    /**
     * Initializes the client management panel.
     */
    private void initClientPanel() {
        clientPanel = new JPanel(new BorderLayout());

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("ID:")); inputPanel.add(clientIdField);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(clientNameField);
        inputPanel.add(new JLabel("Email:")); inputPanel.add(clientEmailField);
        inputPanel.add(new JLabel("Address:")); inputPanel.add(clientAddressField);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(clientInsertBtn);
        buttonPanel.add(clientUpdateBtn);
        buttonPanel.add(clientDeleteBtn);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        clientPanel.add(topPanel, BorderLayout.NORTH);
        clientPanel.add(clientScrollPane, BorderLayout.CENTER);
    }

    /**
     * Initializes the product management panel.
     */
    private void initProductPanel() {
        productPanel = new JPanel(new BorderLayout());

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("ID:")); inputPanel.add(productIdField);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(productNameField);
        inputPanel.add(new JLabel("Price:")); inputPanel.add(productPriceField);
        inputPanel.add(new JLabel("Stock:")); inputPanel.add(productStockField);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(productInsertBtn);
        buttonPanel.add(productUpdateBtn);
        buttonPanel.add(productDeleteBtn);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        productPanel.add(topPanel, BorderLayout.NORTH);
        productPanel.add(productScrollPane, BorderLayout.CENTER);
    }

    /**
     * Initializes the order placement panel.
     */
    private void initOrderPanel() {
        orderPanel = new JPanel(new BorderLayout());

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Select Client:")); inputPanel.add(clientComboBox);
        inputPanel.add(new JLabel("Select Product:")); inputPanel.add(productComboBox);
        inputPanel.add(new JLabel("Qty:")); inputPanel.add(orderQtyField);
        inputPanel.add(addToCartBtn);
        inputPanel.add(orderSubmitBtn);

        JPanel cartPanel = new JPanel(new BorderLayout());
        cartArea.setEditable(false);
        cartPanel.add(new JLabel("Cart:"), BorderLayout.NORTH);
        cartPanel.add(new JScrollPane(cartArea), BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.NORTH);
        topPanel.add(cartPanel, BorderLayout.SOUTH);

        orderPanel.add(topPanel, BorderLayout.NORTH);
        orderPanel.add(orderScrollPane, BorderLayout.CENTER);
    }


    public String getClientId() { return clientIdField.getText(); }
    public String getClientName() { return clientNameField.getText(); }
    public String getClientEmail() { return clientEmailField.getText(); }
    public String getClientAddress() { return clientAddressField.getText(); }

    public JButton getBtnAddClient() { return clientInsertBtn; }
    public JButton getBtnEditClient() { return clientUpdateBtn; }
    public JButton getBtnDeleteClient() { return clientDeleteBtn; }

    /**
     * Updates the client table.
     */
    public void setClientTable(JTable newTable) {
        this.clientTable.setModel(newTable.getModel());
    }

    public String getProductId() { return productIdField.getText(); }
    public String getProductName() { return productNameField.getText(); }
    public String getProductPrice() { return productPriceField.getText(); }
    public String getProductStock() { return productStockField.getText(); }

    public JButton getBtnAddProduct() { return productInsertBtn; }
    public JButton getBtnEditProduct() { return productUpdateBtn; }
    public JButton getBtnDeleteProduct() { return productDeleteBtn; }

    /**
     * Updates the product table.
     */
    public void setProductTable(JTable newTable) {
        this.productTable.setModel(newTable.getModel());
    }

    public JComboBox<String> getCbClients() { return clientComboBox; }
    public JComboBox<String> getCbProducts() { return productComboBox; }
    public String getOrderQuantity() { return orderQtyField.getText(); }
    public JButton getBtnPlaceOrder() { return orderSubmitBtn; }

    /**
     * Updates the order table.
     */
    public void setOrderTable(JTable newTable) {
        this.orderTable.setModel(newTable.getModel());
        this.orderScrollPane.revalidate();
        this.orderScrollPane.repaint();
    }

    public JButton getBtnAddToCart() { return addToCartBtn; }
    public JTextArea getCartArea() { return cartArea; }

    /**
     * Displays a message dialog to the user.
     *
     * @param message message to show
     */
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}