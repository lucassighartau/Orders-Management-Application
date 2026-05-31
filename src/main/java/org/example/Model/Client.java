package org.example.Model;

/**
 * Represents a client entity mapped to the database table.
 */
public class Client {

    private int id;
    private String name;
    private String email;
    private String address;

    /**
     * Empty constructor used for object creation and reflection-based mapping.
     */
    public Client() {
    }

    /**
     * Creates a Client with all fields specified.
     *
     * @param id client ID
     * @param name client name
     * @param email client email
     * @param address client address
     */
    public Client(int id, String name, String email, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
    }

    /**
     * Creates a Client without an ID (used before inserting into database).
     *
     * @param name client name
     * @param email client email
     * @param address client address
     */
    public Client(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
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
}