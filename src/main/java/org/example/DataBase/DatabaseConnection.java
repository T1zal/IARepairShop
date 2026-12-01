package org.example.DataBase;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    private static final String DB_URL;
    private static final String DB_NAME;
    private static final String DB_USER;
    private static final String DB_PASSWORD;
    static {
        Properties env = loadEnvFile();
        DB_URL = env.getProperty("DB_URL","jdbc:mysql://localhost:3306/");
        DB_NAME = env.getProperty("DB_NAME","");
        DB_USER = env.getProperty("DB_USER","");
        DB_PASSWORD = env.getProperty("DB_PASSWORD","");
    }
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            String url = DB_URL + DB_NAME + "?useSSL=false&serverTimezone=UTC";
            connection = DriverManager.getConnection(url, DB_USER, DB_PASSWORD);
            System.out.println("Connected to database: " + DB_NAME);
        }
        return connection;
    }
    private static Properties loadEnvFile() {
        Properties props = new Properties();
        File envFile = new File(".env");

        if (!envFile.exists()) {
            System.err.println("WARNING: .env file not found in " + envFile.getAbsolutePath());
            System.err.println("  → Copy .env.example to .env and fill in your credentials.");
            return props;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(envFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue; // skip comments

                int eq = line.indexOf('=');
                if (eq > 0) {
                    String key   = line.substring(0, eq).trim();
                    String value = line.substring(eq + 1).trim();
                    props.setProperty(key, value);
                }
            }
            System.out.println("Loaded database settings from .env");
        } catch (IOException e) {
            System.err.println("Error reading .env file: " + e.getMessage());
        }

        return props;
    }

}
