package org.example;

import org.example.model.LongestProject;
import org.example.model.MaxProjectCountClient;
import org.example.model.Worker;
import org.example.model.YoungestEldestWorker;

import java.util.List;

public class Main {
    public static void main(String[] args) { //дуже ДУЖЕ довго тупив з Query, бо не здогадався шо він парсить після закриття конекта
        try {
            System.out.println("Initializing database...");
            DatabaseInitService.main(null);

            System.out.println("Populating database...");
            DatabasePopulateService.main(null);

            System.out.println("Running queries...");
            DatabaseQueryService queryService = new DatabaseQueryService();

            System.out.println("Max Projects Client:");
            List<MaxProjectCountClient> clients = queryService.findMaxProjectsClient();
            clients.forEach(System.out::println);

            System.out.println("\nMax Salary Workers:");
            List<Worker> workers = queryService.findMaxSalaryWorker();
            workers.forEach(System.out::println);

            System.out.println("\nLongest Projects:");
            List<LongestProject> projects = queryService.findLongestProject();
            projects.forEach(System.out::println);

            System.out.println("\nYoungest and Eldest Workers:");
            List<YoungestEldestWorker> workerTypes = queryService.findYoungestEldestWorkers();
            workerTypes.forEach(System.out::println);

            System.out.println("All queries executed successfully!");
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}