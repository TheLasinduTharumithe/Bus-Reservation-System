package com.example.busreservationsystem.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * DBConnection is a utility class for managing the database connection.
 * It reads database configuration from the 'application.properties' file
 * and provides a static method to get a connection to the database.
 * This centralizes connection logic, making the application more maintainable.
 */
public final class DBConnection {

    private static final Properties properties = new Properties();

    // Static initializer block to load the database properties once when the class is loaded.
    static {
        try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                // This is a critical error, so we should probably throw an exception.
                System.err.println("Sorry, unable to find application.properties");
            } else {
                // Load the properties file
                properties.load(input);
            }
        } catch (IOException ex) {
            // This is also a critical error.
            ex.printStackTrace();
            throw new RuntimeException("Failed to load database properties.", ex);
        }
    }

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private DBConnection() {
    }

    /**
     * Provides a connection to the database using the loaded properties.
     * All DAO classes will call this method to get a connection.
     *
     * @return A Connection object to the database.
     * @throws SQLException if a database access error occurs.
     */
    public static Connection getConnection() throws SQLException {
        // The MySQL JDBC driver is loaded automatically by DriverManager (since JDBC 4.0).
        // We just need to ensure the driver is on the classpath (added in pom.xml).
        return DriverManager.getConnection(
                properties.getProperty("db.url"),
                properties.getProperty("db.user"),
                properties.getProperty("db.password")
        );
    }
}