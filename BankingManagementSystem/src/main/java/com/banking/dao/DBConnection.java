package com.banking.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * UTILITY CLASS: DBConnection
 * 
 * CONCEPT: This class is responsible for ONE thing only —
 * creating and returning a connection to the MySQL database.
 * 
 * JDBC works like this:
 *   1. Load the MySQL driver class
 *   2. Provide the URL of the database (where is it?)
 *   3. Provide username and password
 *   4. DriverManager creates a Connection object
 *   5. Use that connection to run SQL queries
 */
public class DBConnection {

    // ─── Database Configuration ───────────────────────────
    // 'localhost' means your own computer
    // '3306' is the default MySQL port
    // 'banking_db' is the database we created in the SQL script
    private static final String URL      = "jdbc:mysql://localhost:3306/banking_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Chin@20092005";

    /**
     * Returns a live connection to the database.
     * 
     * @return Connection object (used by DAOs to run SQL)
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Step 1: Load the MySQL JDBC driver
            // This tells Java: "Hey, I want to talk to MySQL"
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create and return the connection
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);

        } catch (ClassNotFoundException e) {
            // This error means: mysql-connector JAR is not in your /lib folder!
            throw new SQLException("MySQL JDBC Driver not found. " +
                "Add mysql-connector-java.jar to WebContent/WEB-INF/lib/", e);
        }
    }
}
