package org.example;

import org.example.model.LongestProject;
import org.example.model.MaxProjectCountClient;
import org.example.model.Worker;
import org.example.model.YoungestEldestWorker;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DatabaseQueryService {

    private String readSqlFromFile(String fileName) throws IOException {
        StringBuilder sql = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(
                        getClass().getClassLoader().getResourceAsStream("sql/" + fileName))))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty() && !line.trim().startsWith("--")) {
                    sql.append(line).append(" ");
                }
            }
        }
        if (sql.length() == 0) {
            throw new IOException("SQL file is empty or cannot be read: " + fileName);
        }
        return sql.toString().trim();
    }

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        List<MaxProjectCountClient> results = new ArrayList<>();
        String filePath = "find_max_projects_client.sql";
        try (Connection conn = Database.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {
            String sql = readSqlFromFile(filePath);
            try (ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    String name = rs.getString("NAME");
                    int projectCount = rs.getInt("PROJECT_COUNT");
                    results.add(new MaxProjectCountClient(name, projectCount));
                }
            }
        } catch (SQLException | IOException e) {
            System.err.println("Error executing query from file " + filePath + ": " + e.getMessage());
        }
        return results;
    }

    public List<Worker> findMaxSalaryWorker() {
        List<Worker> results = new ArrayList<>();
        String filePath = "find_max_salary_worker.sql";
        try (Connection conn = Database.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {
            String sql = readSqlFromFile(filePath);
            try (ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    String name = rs.getString("NAME");
                    int salary = rs.getInt("SALARY");
                    results.add(new Worker(name, salary));
                }
            }
        } catch (SQLException | IOException e) {
            System.err.println("Error executing query from file " + filePath + ": " + e.getMessage());
        }
        return results;
    }

    public List<LongestProject> findLongestProject() {
        List<LongestProject> results = new ArrayList<>();
        String filePath = "find_longest_project.sql";
        try (Connection conn = Database.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {
            String sql = readSqlFromFile(filePath);
            try (ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    int id = rs.getInt("ID");
                    int monthCount = rs.getInt("MONTH_COUNT");
                    results.add(new LongestProject(id, monthCount));
                }
            }
        } catch (SQLException | IOException e) {
            System.err.println("Error executing query from file " + filePath + ": " + e.getMessage());
        }
        return results;
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() {
        List<YoungestEldestWorker> results = new ArrayList<>();
        String filePath = "find_youngest_eldest_workers.sql";
        try (Connection conn = Database.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {
            String sql = readSqlFromFile(filePath);
            try (ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    String type = rs.getString("TYPE");
                    String name = rs.getString("NAME");
                    String birthday = rs.getString("BIRTHDAY");
                    results.add(new YoungestEldestWorker(type, name, birthday));
                }
            }
        } catch (SQLException | IOException e) {
            System.err.println("Error executing query from file " + filePath + ": " + e.getMessage());
        }
        return results;
    }
}