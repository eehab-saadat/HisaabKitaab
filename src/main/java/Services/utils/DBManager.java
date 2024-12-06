package Services.utils;

import java.sql.*;
import java.util.ArrayList;

public class DBManager {
    private static Connection connection;

    private DBManager() {};

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection("jdbc:sqlite:C:/Users/eehab/IdeaProjects/SCD/HisaabKitaab/src/main/java/Storage/khaata.db", "", "");
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }

    public static boolean login(String username, String password, char type) {
        String query = "SELECT * FROM Employee WHERE username = ? AND password = ? AND type = ?";
        try (PreparedStatement statement = getConnection().prepareStatement(query);) {
            statement.setString(1, username);
            statement.setString(2, password);
            statement.setString(3, String.valueOf(type));
            ResultSet resultSet = statement.executeQuery();
            System.out.println(resultSet.getString("username"));
            return resultSet.next();
        } catch (SQLException e) {
            System.out.println("Error logging in: " + e.getMessage());
        }
        return false;
    }

    public static ArrayList<String> getEmployees() {
        String query = "SELECT * FROM Employee";
        ArrayList<String> employees = new ArrayList<>();
        try (PreparedStatement statement = getConnection().prepareStatement(query);) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                employees.add(resultSet.getString("username"));
            }
        } catch (SQLException e) {
            System.out.println("Error getting employees: " + e.getMessage());
        }
        return employees;
    }

    public static ArrayList<String> getVendors() {
        String query = "SELECT * FROM Vendor";
        ArrayList<String> vendors = new ArrayList<>();
        try (PreparedStatement statement = getConnection().prepareStatement(query);) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                vendors.add(resultSet.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("Error getting vendors: " + e.getMessage());
        }
        return vendors;
    }

    public static ArrayList<String> getBranches() {
        String query = "SELECT * FROM Branch";
        ArrayList<String> branches = new ArrayList<>();
        try (PreparedStatement statement = getConnection().prepareStatement(query);) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                branches.add(resultSet.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("Error getting branches: " + e.getMessage());
        }
        return branches;
    }



    public static void main(String[] args) {
        System.out.println(login("alicb", "Password_123", 'B'));
    }
}
