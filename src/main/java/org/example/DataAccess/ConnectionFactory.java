package org.example.DataAccess;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Handles database connections using the Singleton pattern.
 * Provides methods for opening and safely closing database resources.
 */
public class ConnectionFactory {

    private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3307/orders_management";
    private static final String USER = "root";
    private static final String PASS = "";

    private static ConnectionFactory singleInstance = new ConnectionFactory();

    /**
     * Private constructor used to load the MySQL JDBC driver.
     */
    private ConnectionFactory() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Creates a new database connection.
     *
     * @return database connection object
     */
    private Connection createConnection() {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DB_URL, USER, PASS);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE,
                    "An error occurred while trying to connect to the database",
                    e);
        }

        return connection;
    }

    /**
     * Returns an active connection to the database.
     *
     * @return database connection
     */
    public static Connection getConnection() {
        return singleInstance.createConnection();
    }

    /**
     * Closes a database connection safely.
     *
     * @param connection the connection to close
     */
    public static void close(Connection connection) {

        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING,
                        "An error occurred while trying to close the connection",
                        e);
            }
        }
    }

    /**
     * Closes a SQL statement safely.
     *
     * @param statement the statement to close
     */
    public static void close(Statement statement) {

        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING,
                        "An error occurred while trying to close the statement",
                        e);
            }
        }
    }

    /**
     * Closes a ResultSet safely.
     *
     * @param resultSet the result set to close
     */
    public static void close(ResultSet resultSet) {

        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING,
                        "An error occurred while trying to close the result set",
                        e);
            }
        }
    }
}