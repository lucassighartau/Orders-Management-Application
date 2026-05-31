package org.example.Model;

/**
 * Represents a product entity mapped to the database table.
 */
public class Product {

    private int id;
    private String name;
    private double price;
    private int stock;

    /**
     * Empty constructor used for reflection and object mapping.
     */
    public Product() {
    }

    /**
     * Creates a Product with all fields specified.
     *
     * @param id product ID
     * @param name product name
     * @param price product price
     * @param stock available stock quantity
     */
    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    /**
     * Creates a Product without an ID (used before inserting into database).
     *
     * @param name product name
     * @param price product price
     * @param stock available stock quantity
     */
    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}