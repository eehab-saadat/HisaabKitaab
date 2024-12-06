package Services.utils;

import java.sql.*;

public class SQLManager implements DataHandler {
    private static final String DB_URL = "jdbc:sqlite:C:/Users/eehab/IdeaProjects/SCD/HisaabKitaab/src/main/java/Storage/khaata.db";
    private static Connection connection = null;

    private SQLManager() {}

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
}