package Services.utils;

import java.sql.*;
import java.util.Objects;

public class DBManager {
    private static Connection connection;

    private DBManager() {};

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection("jdbc:sqlite:C:/Users/Muhammad.eehab/IdeaProjects/HisaabKitaab/src/main/java/Storage/khaata.db", "", "");
        }
        return connection;
    }

    public static PreparedStatement prepareStatement(String query) {
        try {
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