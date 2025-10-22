package com.jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    private static final String INSERT_SQL = "INSERT INTO employees (name, age, position, salary) VALUES (?, ?, ?, ?)";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM employees WHERE id = ?";
    private static final String SELECT_ALL_SQL = "SELECT * FROM employees";
    private static final String UPDATE_SQL = "UPDATE employees SET position = ?, salary = ? WHERE id = ?";
    private static final String DELETE_SQL = "DELETE FROM employees WHERE id = ?";

    public int addEmployee(Employee employee) throws SQLException {
        int generatedId = -1;

        try (Connection connection = DatabaseConnector.getConnection(); PreparedStatement ps = connection.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, employee.getName());
            ps.setInt(2, employee.getAge());
            ps.setString(3, employee.getPosition());
            ps.setDouble(4, employee.getSalary());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                    employee.setId(generatedId);
                }
            }
        }

        return generatedId;
    }

    public boolean updateEmployee(int id, String newPosition, double newSalary) throws SQLException {
        try (Connection connection = DatabaseConnector.getConnection(); PreparedStatement ps = connection.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, newPosition);
            ps.setDouble(2, newSalary);
            ps.setInt(3, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws SQLException {
        try (Connection connection = DatabaseConnector.getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            // Повертає кількість видалених рядків
            return ps.executeUpdate() > 0;
        }
    }

    public Employee getEmployeeById(int id) throws SQLException {
        try (Connection connection = DatabaseConnector.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("position"),
                            rs.getDouble("salary")
                    );
                }
            }
        }
        return null; // Якщо не знайдено
    }

    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> employees = new ArrayList<>();
        try (Connection connection = DatabaseConnector.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(SELECT_ALL_SQL)) {

            while (rs.next()) {
                employees.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("position"),
                        rs.getDouble("salary")
                ));
            }
        }
        return employees;
    }
}
