package com.metro.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:oracle:thin:@localhost:1521/FREE";

    private static final String USERNAME = "ANIL";

    // Enter your Oracle database password here
    private static final String PASSWORD = "Anil";

    public static Connection getConnection() {

        Connection connection = null;

        try {
            Class.forName("oracle.jdbc.OracleDriver");

            connection = DriverManager.getConnection(
                    URL, USERNAME, PASSWORD);

            System.out.println("Database connected successfully!");

        } catch (ClassNotFoundException e) {

            System.out.println("Oracle JDBC Driver not found!");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }

        return connection;
    }

    public static void main(String[] args) {

        Connection connection = getConnection();

        if (connection != null) {
            try {
                connection.close();
                System.out.println("Connection closed successfully!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
