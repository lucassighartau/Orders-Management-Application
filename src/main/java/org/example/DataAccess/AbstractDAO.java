package org.example.DataAccess;

import java.beans.PropertyDescriptor;
import java.lang.reflect.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Generic Data Access Object class that performs CRUD operations using Java Reflection.
 * It maps Java objects to database tables
 *
 * @param <T> The type of the entity this DAO handles.
 */
public class AbstractDAO<T> {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDAO.class.getName());
    private final Class<T> type;

    /**
     * Constructor for AbstractDAO.
     * Determines the specific class type of the generic parameter at runtime.
     */

    //getGenericSuperClass =  returneaza obiect de tip TYPE nu CLASS ca getSuperClass

    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * Determines the database table name based on the entity class name.
     * Maps the "Bill" class specifically to the "log" table.
     *
     * @return The name of the database table as a String.
     */
    private String getTableName() {
        String name = type.getSimpleName().toLowerCase();
        if (name.equals("bill")) {
            return "log";
        }
        if (name.equals("order")) {
            return "`order`";
        }
        return name;
    }

    /**
     * Retrieves all records from the corresponding table.
     *
     * @return A list containing all entities of type T found in the table.
     */
    public List<T> findAll() {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = "SELECT * FROM " + getTableName();

        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            resultSet = statement.executeQuery();
            return createObjects(resultSet);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findAll " + e.getMessage());
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return new ArrayList<>();
    }

    /**
     * Finds a specific entity in the database by its unique identifier.
     *
     * @param id The unique ID of the entity to search for.
     * @return The entity of type T if found, otherwise null.
     */
    public T findById(int id) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = "SELECT * FROM " + getTableName() + " WHERE id = ?";
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            resultSet = statement.executeQuery();
            List<T> resultList = createObjects(resultSet);
            if (!resultList.isEmpty()) {
                return resultList.get(0);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findById " + e.getMessage());
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return null;
    }

    /**
     * Inserts a new entity into the database.
     * Dynamically generates the SQL INSERT query based on the object's fields.
     *
     * @param t The entity to be inserted.
     * @return The inserted entity, updated with its database-generated ID.
     */
    public T insert(T t) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet generatedKeys = null;
        StringBuilder query = new StringBuilder("INSERT INTO ");
        query.append(getTableName()).append(" (");

        Field[] fields = type.getDeclaredFields();
        for (int i = 1; i < fields.length; i++) {
            query.append(fields[i].getName());
            if (i < fields.length - 1) query.append(", ");
        }
        query.append(") VALUES (");
        for (int i = 1; i < fields.length; i++) {
            query.append("?");
            if (i < fields.length - 1) query.append(", ");
        }
        query.append(")");

        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query.toString(), Statement.RETURN_GENERATED_KEYS);
            int paramIndex = 1;
            for (int i = 1; i < fields.length; i++) {
                fields[i].setAccessible(true);
                statement.setObject(paramIndex++, fields[i].get(t));
            }
            statement.executeUpdate();
            generatedKeys = statement.getGeneratedKeys();
            if (generatedKeys.next() && !type.isRecord()) {
                fields[0].setAccessible(true);
                fields[0].set(t, generatedKeys.getInt(1));
            }
            return t;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:insert " + e.getMessage());
        } finally {
            ConnectionFactory.close(generatedKeys);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return null;
    }

    /**
     * Updates an existing entity in the database.
     * Dynamically generates the SQL UPDATE query based on the object's fields.
     *
     * @param t The entity containing the updated information.
     * @return The updated entity.
     */
    public T update(T t) {
        Connection connection = null;
        PreparedStatement statement = null;
        StringBuilder query = new StringBuilder("UPDATE ");
        query.append(getTableName()).append(" SET ");

        Field[] fields = type.getDeclaredFields();
        for (int i = 1; i < fields.length; i++) {
            query.append(fields[i].getName()).append(" = ?");
            if (i < fields.length - 1) query.append(", ");
        }
        query.append(" WHERE ").append(fields[0].getName()).append(" = ?");

        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query.toString());
            int paramIndex = 1;
            for (int i = 1; i < fields.length; i++) {
                fields[i].setAccessible(true);
                statement.setObject(paramIndex++, fields[i].get(t));
            }
            fields[0].setAccessible(true);
            statement.setObject(paramIndex, fields[0].get(t));

            statement.executeUpdate();
            return t;
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:update " + e.getMessage());
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return null;
    }

    /**
     * Deletes an entity from the database based on its unique ID.
     *
     * @param id The unique ID of the entity to be deleted.
     */
    public void delete(int id) {
        Connection connection = null;
        PreparedStatement statement = null;
        String query = "DELETE FROM " + getTableName() + " WHERE id = ?";
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:delete " + e.getMessage());
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }

    /**
     * Converts a database ResultSet into a list of Java objects.
     * Uses reflection to instantiate objects and populate their fields,
     * supporting both standard classes and Java Records.
     *
     * @param resultSet The SQL ResultSet obtained from a database query.
     * @return A list of populated entities of type T.
     */
    private List<T> createObjects(ResultSet resultSet) {
        List<T> list = new ArrayList<>();
        try {
            while (resultSet.next()) {
                if (type.isRecord()) {
                    Class<?>[] paramTypes = new Class<?>[type.getDeclaredFields().length];
                    Object[] initargs = new Object[type.getDeclaredFields().length];
                    Field[] fields = type.getDeclaredFields();
                    for (int i = 0; i < fields.length; i++) {
                        paramTypes[i] = fields[i].getType();
                        initargs[i] = resultSet.getObject(fields[i].getName());
                        if (initargs[i] instanceof Timestamp) {
                            initargs[i] = ((Timestamp) initargs[i]).toLocalDateTime();
                        }
                    }
                    T instance = type.getDeclaredConstructor(paramTypes).newInstance(initargs);
                    list.add(instance);
                } else {
                    T instance = type.getDeclaredConstructor().newInstance();
                    for (Field field : type.getDeclaredFields()) {
                        String fieldName = field.getName();
                        Object value = resultSet.getObject(fieldName);
                        if (value != null) {
                            PropertyDescriptor propertyDescriptor = new PropertyDescriptor(fieldName, type);
                            Method method = propertyDescriptor.getWriteMethod();
                            method.invoke(instance, value);
                        }
                    }
                    list.add(instance);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}