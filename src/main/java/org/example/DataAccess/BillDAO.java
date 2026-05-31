package org.example.DataAccess;
import org.example.Model.Bill;
/**
 *  Data Access Object for the specific entity. Extends AbstractDAO.
 *  Extends AbstractDAO and provides database operations for bills.
 */
public class BillDAO extends AbstractDAO<Bill> {

    /**
     * Bills cannot be deleted from the database.
     *
     * @param id the ID of the bill
     * @throws IllegalArgumentException always thrown because delete is not allowed
     */
    @Override
    public void delete(int id)
    {
        throw new IllegalArgumentException("Cannot delete Bill.");
    }

    /**
     * Bills cannot be updated because Bill is immutable.
     *
     * @param bill the bill entity
     * @return nothing, because the operation is not supported
     * @throws UnsupportedOperationException always thrown because update is not allowed
     */

    @Override
    public Bill update(Bill bill) {
        throw new UnsupportedOperationException("Cannot update Bill.");
    }
}