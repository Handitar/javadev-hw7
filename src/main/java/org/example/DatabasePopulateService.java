package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;

public class DatabasePopulateService {
    public static void main(String[] args) {
        String populateDbFile = "sql/populate_db.sql";

        try {
            Connection conn = Database.getInstance().getConnection();
            executeSqlFile(conn, populateDbFile);
            System.out.println("Database tables have been successfully populated!");
        } catch (SQLException | IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private static void executeSqlFile(Connection conn, String filePath) throws IOException, SQLException {
        // Завантажуємо файл із resources
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(
                        DatabasePopulateService.class.getClassLoader().getResourceAsStream(filePath)
                )
        ));
             Statement stmt = conn.createStatement()) {

            StringBuilder sqlBuilder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty() || line.trim().startsWith("--")) {
                    continue;
                }

                sqlBuilder.append(line);

                if (line.trim().endsWith(";")) {
                    String sql = sqlBuilder.toString();
                    try {
                        stmt.execute(sql);
                    } catch (SQLException e) {
                        System.err.println("Error executing SQL statement: " + sql);
                        System.err.println("Message: " + e.getMessage());
                    }
                    sqlBuilder.setLength(0);
                }
            }
            System.out.println("SQL script execution completed.");
        } catch (NullPointerException e) {
            throw new IOException("SQL file not found: " + filePath);
        }
    }
}