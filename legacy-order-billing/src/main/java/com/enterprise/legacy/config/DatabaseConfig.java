package com.enterprise.legacy.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DEBT HOTSPOT: Hardcoded fallback credentials and no connection pooling.
 */
public class DatabaseConfig {
    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5432/migration_target";
    private static final String DEFAULT_USER = "devuser";
    private static final String DEFAULT_PASS = "devpassword"; // DEBT: hardcoded fallback password

    public static Connection openConnection() throws SQLException {
        String url = System.getenv().getOrDefault("DB_URL", DEFAULT_URL);
        String user = System.getenv().getOrDefault("DB_USER", DEFAULT_USER);
        String pass = System.getenv().getOrDefault("DB_PASS", DEFAULT_PASS);
        return DriverManager.getConnection(url, user, pass);
    }
}
