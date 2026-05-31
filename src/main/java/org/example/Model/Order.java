package org.example.Model;

/**
 * Represents an order placed by a client.
 * Maps to the corresponding database table.
 */
public class Order {

    private int id;
    private int client_id;

    /**
     * Empty constructor used for reflection and mapping.
     */
    public Order() {}

    /**
     * Creates an Order with all fields specified.
     *
     * @param id order ID
     * @param client_id ID of the client who placed the order
     */
    public Order(int id, int client_id) {
        this.id = id;
        this.client_id = client_id;
    }

    /**
     * Creates an Order without an ID (used before inserting into database).
     *
     * @param client_id ID of the client who placed the order
     */
    public Order(int client_id) {
        this.client_id = client_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClientId() {
        return client_id;
    }

    public void setClientId(int client_id) {
        this.client_id = client_id;
    }
}