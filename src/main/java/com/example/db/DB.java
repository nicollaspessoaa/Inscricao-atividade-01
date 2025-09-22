package com.example.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    // Lê primeiro variáveis de ambiente, depois System Properties (-D...), senão usa o default
    private static String cfg(String key, String def) {
        String v = System.getenv(key);
        if (v == null ||  v.isBlank()) v = System.getProperty(key);
        return (v == null ||  v.isBlank()) ? def : v; 
    }

    private static final String URL  = cfg("DB_URL",  "jdbc:postgresql://localhost:5432/appdb");
    private static final String USER = cfg("DB_USER", "postgres");
    private static final String PASS = cfg("DB_PASS", "admin"); // ajuste o default se quiser

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL JDBC driver not found", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
