package Services.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Objects;

public class DBManager {
    private static final String DB_URL = "jdbc:sqlite:C:/Users/eehab/IdeaProjects/SCD/HisaabKitaab/src/main/java/Storage/khaata.db";
    private static Connection connection = null;

    private DBManager() {}

    public static Connection getConnection() {
        try {
            if (connection == null || !connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL, "", "");
            }
        } catch (SQLException e) {
            return null;
        }
        return connection;
    }

    public static PreparedStatement prepareStatement(String query) {
        try {
            return Objects.requireNonNull(getConnection()).prepareStatement(query);
        } catch (SQLException e) {
            return null;
        }
    }
}