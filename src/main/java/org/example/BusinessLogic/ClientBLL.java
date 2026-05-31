package org.example.BusinessLogic;

import org.example.DataAccess.ClientDAO;
import org.example.Model.Client;
import java.util.List;

/**
 * Handles the business logic for client operations.
 * Works as a connection between the UI and the logic.
 */
public class ClientBLL {
    private final ClientDAO clientDAO;

    /**
     * Creates a ClientBLL object and initializes the client DAO.
     */
    public ClientBLL() {
        this.clientDAO = new ClientDAO();
    }

    /**
     * Returns all clients from the database.
     *
     * @return list of clients
     */
    public List<Client> viewAllClients() {
        return clientDAO.findAll()
                .stream()
                .sorted((c1, c2) -> c1.getName().compareToIgnoreCase(c2.getName()))
                .toList();
    }

    /**
     * Searches for a client using their ID.
     *
     * @param id the ID of the client
     * @return the found client or null if it does not exist
     */
    public Client findClientById(int id) {
        return clientDAO.findById(id);
    }

    /**
     * Adds a new client to the database.
     *
     * @param client the client to be inserted
     */
    public void insertClient(Client client) {
        clientDAO.insert(client);
    }

    /**
     * Updates the information of an existing client.
     *
     * @param client the client containing the updated data
     */
    public void updateClient(Client client) {
        clientDAO.update(client);
    }

    /**
     * Deletes a client from the database using their ID.
     *
     * @param id the ID of the client to delete
     */
    public void deleteClient(int id) {
        clientDAO.delete(id);
    }
}