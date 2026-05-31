package org.example.BusinessLogic;

import org.example.DataAccess.BillDAO;
import org.example.DataAccess.OrderDAO;
import org.example.DataAccess.OrderItemDAO;
import org.example.DataAccess.ProductDAO;
import org.example.Model.Bill;
import org.example.Model.Client;
import org.example.Model.Order;
import org.example.Model.OrderItem;
import org.example.Model.Product;

import java.util.List;
import java.util.Map;

/**
 * Handles the business logic related to orders, order items, and bills.
 * Responsible for validating stock, creating orders, and generating bills.
 */
public class OrderBLL {
    private final OrderDAO ordersDAO;
    private final OrderItemDAO orderItemDAO;
    private final ProductDAO productDAO;
    private final BillDAO billDAO;

    /**
     * Creates an OrderBLL object and initializes all required DAO classes.
     */
    public OrderBLL() {
        this.ordersDAO = new OrderDAO();
        this.orderItemDAO = new OrderItemDAO();
        this.productDAO = new ProductDAO();
        this.billDAO = new BillDAO();
    }

    /**
     * Returns all orders from the database.
     *
     * @return list of orders
     */
    public List<Order> viewAllOrders() {
        return ordersDAO.findAll();
    }

    /**
     * Returns all generated bills.
     *
     * @return list of bills
     */
    public List<Bill> viewAllBills() {
        return billDAO.findAll()
                .stream()
                .sorted((b1, b2) -> Integer.compare(b1.id(), b2.id()))
                .toList();
    }

    /**
     * Returns all order items from the database.
     *
     * @return list of order items
     */
    public List<OrderItem> viewAllOrderItems() {
        return orderItemDAO.findAll();
    }

    /**
     * Creates a new order for a client.
     * First checks if enough stock exists for every product,
     * then creates the order, updates stock, and generates a bill.
     *
     * @param client the client placing the order
     * @param cartItems map containing product IDs and quantities
     * @return success or error message depending on the result
     */
    public String createOrder(Client client, Map<Integer, Integer> cartItems) {

        for (Map.Entry<Integer, Integer> entry : cartItems.entrySet()) {
            Product p = productDAO.findById(entry.getKey());

            if (p.getStock() < entry.getValue()) {
                return "Error: Under-stock! Produsul '" + p.getName() + "' nu are stoc suficient.";
            }
        }

        Order newOrder = new Order(client.getId());
        Order insertedOrder = ordersDAO.insert(newOrder);

        double totalAmount = 0;

        StringBuilder billInfo = new StringBuilder(
                "Comanda ID: " + insertedOrder.getId()
                        + " | Client: " + client.getName()
                        + " | Produse: "
        );

        for (Map.Entry<Integer, Integer> entry : cartItems.entrySet()) {

            Product p = productDAO.findById(entry.getKey());
            int qty = entry.getValue();

            p.setStock(p.getStock() - qty);
            productDAO.update(p);

            OrderItem item = new OrderItem(insertedOrder.getId(), p.getId(), qty);
            orderItemDAO.insert(item);

            totalAmount += p.getPrice() * qty;

            billInfo.append(qty)
                    .append("x ")
                    .append(p.getName())
                    .append(", ");
        }

        billInfo.append(" | Total: ")
                .append(totalAmount)
                .append(" RON");

        billDAO.insert(new Bill(billInfo.toString()));

        return "Success: Comanda cu "
                + cartItems.size()
                + " tipuri de produse a fost plasata!";
    }
}