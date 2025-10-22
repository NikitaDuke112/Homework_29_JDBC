package com.jdbc;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        //DatabaseConnector.createTable();

        EmployeeDAO dao = new EmployeeDAO();
        int aliceId = -1;
        int bobId = -1;

        try {
            System.out.println("\n--- 1. Add employee ---");

            // Додавання 1
            Employee alice = new Employee("Alice", 20, "Junior Developer", 50000.00);
            aliceId = dao.addEmployee(alice);
            System.out.println("Add Alice with ID: " + aliceId);

            // Додавання 2
            Employee bob = new Employee("Bob", 30, "Senior Developer", 95000.00);
            bobId = dao.addEmployee(bob);
            System.out.println("Add Bob with ID: " + bobId);


            System.out.println("\n--- 2. Get information (Select) ---");
            Employee retrievedAlice = dao.getEmployeeById(aliceId);
            System.out.println("Get Alice: " + retrievedAlice);


            System.out.println("\n--- 3. Update information ---");
            boolean updated = dao.updateEmployee(bobId, "Lead Developer", 120000.00);
            System.out.println("Update Bob (Status: " + updated + ")");
            Employee retrievedBob = dao.getEmployeeById(bobId);
            System.out.println("Update Bob: " + retrievedBob);


            System.out.println("\n--- 4. Select all employees ---");
            dao.getAllEmployees().forEach(System.out::println);


            System.out.println("\n--- 5. Delete employee ---");
            boolean deleted = dao.deleteEmployee(aliceId);
            System.out.println("Delete Alice (Status: " + deleted + ")");

            System.out.println("\n--- 6. Final select ---");
            dao.getAllEmployees().forEach(System.out::println);

        } catch (SQLException e) {
            System.err.println("Error database:");
            e.printStackTrace();
        }
    }
}
