package org.example.Model;

/**
 * Represents an item inside an order.
 * Maps to the database table that stores ordered products and quantities.
 */
public class OrderItem {

    private int id;
    private int orderId;
    private int productId;
    private int quantity;

    /**
     * Empty constructor used for reflection-based mapping.
     */
    public OrderItem() {}

    /**
     * Creates an OrderItem without an ID (used before DB insertion).
     *
     * @param orderId the order this item belongs to
     * @param productId the product included in the order
     * @param quantity the quantity of the product ordered
     */
    public OrderItem(int orderId, int productId, int quantity) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}