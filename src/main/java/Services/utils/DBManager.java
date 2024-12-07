package Services.utils;

import Common.Constants;

import java.sql.*;
import java.util.Objects;

public class DBManager {
    private static Connection connection;

    private DBManager(){    };

    public static Connection getConnection() throws SQLException {
        System.out.println("ll");
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection("jdbc:sqlite:src/main/java/Storage/khaata.db", "", "");
            connection = DriverManager.getConnection(Constants.DATABASE_URL, "", "");
        }
        if(connection == null) {
            throw new SQLException("Connection is null");
        }
        System.out.println("L");
        return connection;
    }

    public static PreparedStatement prepareStatement(String query) {
        try {
            System.out.println("Here");
            return Objects.requireNonNull(getConnection()).prepareStatement(query);
        } catch (SQLException e) {
            System.out.println("Error preparing statement: " + e.getMessage());
            return null;
        }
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
}