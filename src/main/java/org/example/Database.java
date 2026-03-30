package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static Database instance;
    private Connection connection;

    private Database() throws SQLException {
        String url = "jdbc:h2:./testdb";
        String user = "sa";
        String password = "";

        this.connection = DriverManager.getConnection(url, user, password);
    }

    public static synchronized Database getInstance() throws SQLException {
        if (instance == null || instance.connection == null || instance.connection.isClosed()) {
            instance = new Database();
            System.out.println("Connection to the database has been successfully established!");
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}