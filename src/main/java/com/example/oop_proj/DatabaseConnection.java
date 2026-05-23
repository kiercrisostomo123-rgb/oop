package com.example.oop_proj;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Paste your formatted connection string here
    private static final String URL = "jdbc:postgresql://aws-1-ap-southeast-1.pooler.supabase.com:6543/postgres?user=postgres.kzgzrktxtyjgnoeamiil&password=#batanginaako&sslmode=require";

    public static Connection getConnection() throws SQLException {
        try {
            // Explicitly load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found. Add it to your pom.xml/dependencies!");
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL);
    }
}