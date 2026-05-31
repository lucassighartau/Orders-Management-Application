package org.example.Presentation;

import org.example.BusinessLogic.ClientBLL;
import org.example.BusinessLogic.OrderBLL;
import org.example.BusinessLogic.ProductBLL;
import org.example.Model.Client;
import org.example.Model.Product;

import java.util.Arrays;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * Controller that connects the UI (View) with the business logic layer.
 * It handles all user actions and updates the interface accordingly.
 */
public class Controller {

    private final View mainView;
    private final ClientBLL cLogic;
    private final ProductBLL pLogic;
    private final OrderBLL oLogic;
    //interfata + logica la clienti produs order si asa
    private Map<Integer, Integer> currentCart = new HashMap<>();
    //pt cosu de cumparaturi ca fiind un map de produse si cantitatea fiecaruia

    /**
     * Initializes the controller, binds UI actions to logic methods,
     * and loads initial data into the interface.
     *
     * @param mainView the main application view
     */
    public Controller(View mainView) {
        this.mainView = mainView;
        this.cLogic = new ClientBLL();
        this.pLogic = new ProductBLL();
        this.oLogic = new OrderBLL();

        //prin expresia lambda cand am action event click se creeaza client
        this.mainView.getBtnAddClient().addActionListener(click -> createNewClient());
        this.mainView.getBtnEditClient().addActionListener(click -> modifyExistingClient());
        this.mainView.getBtnDeleteClient().addActionListener(click -> removeClientRecord());

        this.mainView.getBtnAddProduct().addActionListener(click -> createNewProduct());
        this.mainView.getBtnEditProduct().addActionListener(click -> modifyExistingProduct());
        this.mainView.getBtnDeleteProduct().addActionListener(click -> removeProductRecord());

        this.mainView.getBtnAddToCart().addActionListener(click -> addProductToCart());
        this.mainView.getBtnPlaceOrder().addActionListener(click -> processNewOrder());

        updateInterfaceData();
    }

    /**
     * DTO used for displaying order information in the UI table.
     */
    public static class OrderTableDTO {
        public int orderId;
        public String clientName;
        public String productsAndQty;
        public double totalPrice;

        public OrderTableDTO(int orderId, String clientName, String productsAndQty, double totalPrice) {
            this.orderId = orderId;
            this.clientName = clientName;
            this.productsAndQty = productsAndQty;
            this.totalPrice = totalPrice;
        }
    }

    /**
     * Refreshes all UI data (clients, products, orders, and selection lists).
     */
    private void updateInterfaceData() {
        rebuildClientTable();
        rebuildProductTable();
        rebuildOrderTable();
        reloadSelectionLists();
    }

    /**
     * Rebuilds the client table in the UI.
     */
    private void rebuildClientTable() {
        List<Client> currentClients = cLogic.viewAllClients();
        mainView.setClientTable(TableGenerator.createTable(currentClients));
    }

    /**
     * Rebuilds the product table in the UI.
     */
    private void rebuildProductTable() {
        List<Product> currentProducts = pLogic.viewAllProducts();
        mainView.setProductTable(TableGenerator.createTable(currentProducts));
    }

    /**
     * Rebuilds the order/bill table in the UI.
     */
    private void rebuildOrderTable() {
        mainView.setOrderTable(TableGenerator.createTable(oLogic.viewAllBills()));
    }

    /**
     * Creates a new client based on input fields.
     */
    private void createNewClient() {
        try {
            String name = mainView.getClientName().trim();
            String email = mainView.getClientEmail().trim();
            String address = mainView.getClientAddress().trim();

            if (name.isEmpty() || email.isEmpty() || address.isEmpty()) {
                mainView.showMessage("Eroare: Toate campurile sunt obligatorii.");
                return;
            }

            List<String> litere = Arrays.asList(name.split(""));

            if (!litere.stream().allMatch(l -> Character.isLetter(l.charAt(0)) || l.equals(" "))) {
                mainView.showMessage("Eroare: Numele trebuie sa aiba doar litere si spatii.");
                return;
            }

            Client clientObj = new Client(name, email, address);
            cLogic.insertClient(clientObj);
            mainView.showMessage("Client added!");
            updateInterfaceData();

        } catch (Exception ex) {
            mainView.showMessage("Error: " + ex.getMessage());
        }
    }

    /**
     * Updates an existing client.
     */
    private void modifyExistingClient() {
        try {
            int id = Integer.parseInt(mainView.getClientId());

            Client clientObj = new Client(
                    id,
                    mainView.getClientName(),
                    mainView.getClientEmail(),
                    mainView.getClientAddress()
            );

            cLogic.updateClient(clientObj);
            mainView.showMessage("Client updated!");
            updateInterfaceData();

        } catch (NumberFormatException ex) {
            mainView.showMessage("Valid ID required!");
        }
    }

    /**
     * Deletes a client from the system.
     */
    private void removeClientRecord() {
        try {
            cLogic.deleteClient(Integer.parseInt(mainView.getClientId()));
            mainView.showMessage("Client deleted!");
            updateInterfaceData();

        } catch (NumberFormatException ex) {
            mainView.showMessage("Valid ID required!");
        }
    }

    /**
     * Creates a new product based on input fields.
     */

    //validator product
    private void createNewProduct() {
        try {
            String name = mainView.getProductName();
            double price = Double.parseDouble(mainView.getProductPrice());
            int stock = Integer.parseInt(mainView.getProductStock());

            if(name.compareTo("") == 0)
            {
                mainView.showMessage("Eroare: Produsul trebuie sa aiba un nume!");
                return;
            }
            if (price < 0 || stock < 0) {
                mainView.showMessage("Eroare: Prețul și stocul nu pot fi negative!");
                return;
            }

            Product productObj = new Product(name, price, stock);
            pLogic.insertProduct(productObj);
            mainView.showMessage("Product added!");
            updateInterfaceData();

        } catch (Exception ex) {
            mainView.showMessage("Invalid data format!");
        }
    }

    /**
     * Updates an existing product.
     */
    private void modifyExistingProduct() {
        try {
            int id = Integer.parseInt(mainView.getProductId());

            Product productObj = new Product(
                    id,
                    mainView.getProductName(),
                    Double.parseDouble(mainView.getProductPrice()),
                    Integer.parseInt(mainView.getProductStock())
            );

            pLogic.updateProduct(productObj);
            mainView.showMessage("Product updated!");
            updateInterfaceData();

        } catch (Exception ex) {
            mainView.showMessage("Invalid data format!");
        }
    }

    /**
     * Deletes a product from the system.
     */
    private void removeProductRecord() {
        try {
            pLogic.deleteProduct(Integer.parseInt(mainView.getProductId()));
            mainView.showMessage("Product deleted!");
            updateInterfaceData();

        } catch (NumberFormatException ex) {
            mainView.showMessage("Valid ID required!");
        }
    }

    /**
     * Reloads client and product dropdown lists in the UI.
     */
    private void reloadSelectionLists() {
        mainView.getCbClients().removeAllItems();
        mainView.getCbProducts().removeAllItems();

        List<Client> clientList = cLogic.viewAllClients();
        List<Product> productList = pLogic.viewAllProducts();

        clientList.forEach(c ->
                mainView.getCbClients().addItem(c.getId() + " - " + c.getName())
        );

        productList.forEach(p ->
                mainView.getCbProducts().addItem(
                        p.getId() + " - " + p.getName() + " (Stock: " + p.getStock() + ")"
                )
        );
    }

    /**
     * Adds a selected product to the cart.
     */
    private void addProductToCart() {
        try {
            if (mainView.getCbProducts().getSelectedItem() == null) return;

            String productStr = mainView.getCbProducts().getSelectedItem().toString();
            int productId = Integer.parseInt(productStr.split(" - ")[0]);
            int qty = Integer.parseInt(mainView.getOrderQuantity());

            if (qty <= 0) throw new NumberFormatException();

            currentCart.put(productId, currentCart.getOrDefault(productId, 0) + qty);

            String currentText = mainView.getCartArea().getText();
            mainView.getCartArea().setText(
                    currentText + productStr + " | Cantitate: " + qty + "\n"
            );

        } catch (NumberFormatException ex) {
            mainView.showMessage("Cantitatea trebuie sa fie un numar valid (>0)!");
        }
    }

    /**
     * Places a new order using the current cart and selected client.
     */
    private void processNewOrder() {
        if (currentCart.isEmpty()) {
            mainView.showMessage("Cosul este gol! Adauga produse inainte.");
            return;
        }

        if (mainView.getCbClients().getSelectedItem() == null) {
            mainView.showMessage("Selecteaza un client!");
            return;
        }

        try {
            String clientStr = mainView.getCbClients().getSelectedItem().toString();
            int clientId = Integer.parseInt(clientStr.split(" - ")[0]);

            Client targetClient = cLogic.findClientById(clientId);

            String statusMessage = oLogic.createOrder(targetClient, currentCart);
            mainView.showMessage(statusMessage);

            if (statusMessage.startsWith("Success")) {
                currentCart.clear();
                mainView.getCartArea().setText("");
                updateInterfaceData();
            }

        } catch (Exception ex) {
            mainView.showMessage("Eroare la plasarea comenzii: " + ex.getMessage());
        }
    }
}