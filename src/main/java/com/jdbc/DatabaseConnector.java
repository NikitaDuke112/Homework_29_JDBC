package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnector {
    private static final String SERVER_NAME = "localhost";
    private static final String SERVER_PORT = "1433";
    private static final String DATABASE_NAME = "company";
    private static final String SERVER_USERNAME = "sa";
    private static final String SERVER_PASSWORD = "123";

    private static final String URL = "jdbc:sqlserver://" + SERVER_NAME + ":" + SERVER_PORT + ";databaseName=" + DATABASE_NAME +
            ";trustServerCertificate=true";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, SERVER_USERNAME, SERVER_PASSWORD);
    }

    public static void createTable()     {
        String createSql =
                "CREATE TABLE employees (" +
                "id INT PRIMARY KEY IDENTITY(1,1)," +
                "first_name NVARCHAR(255) NOT NULL," +
                "last_name NVARCHAR(255) NOT NULL," +
                "position NVARCHAR(100)," +
                "salary DECIMAL(10, 2)" +
                ");";

        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.execute(createSql);
            System.out.println("Employee table has been created");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
