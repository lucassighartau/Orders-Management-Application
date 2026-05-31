package org.example.BusinessLogic;

import org.example.DataAccess.ProductDAO;
import org.example.Model.Product;
import java.util.List;

/**
 * Handles the business logic for product operations.
 * Connects the presentation layer with the database layer.
 */
public class ProductBLL {
    private final ProductDAO productDAO;

    /**
     * Creates a ProductBLL object and initializes the product DAO.
     */
    public ProductBLL() {
        this.productDAO = new ProductDAO();
    }

    /**
     * Returns all products from the database.
     *
     * @return list of products
     */
    public List<Product> viewAllProducts() {
        return productDAO.findAll()
                .stream()
                .filter(p -> p.getStock() > 0)
                .toList();
    }

    /**
     * Searches for a product using its ID.
     *
     * @param id the ID of the product
     * @return the found product or null if it does not exist
     */
    public Product findProductById(int id) {
        return productDAO.findById(id);
    }

    /**
     * Adds a new product to the database.
     *
     * @param product the product to be inserted
     */
    public void insertProduct(Product product) {
        productDAO.insert(product);
    }

    /**
     * Updates the information of an existing product.
     *
     * @param product the product containing the updated data
     */
    public void updateProduct(Product product) {
        productDAO.update(product);
    }

    /**
     * Deletes a product from the database using its ID.
     *
     * @param id the ID of the product to delete
     */
    public void deleteProduct(int id) {
        productDAO.delete(id);
    }
}