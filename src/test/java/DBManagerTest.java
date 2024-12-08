import Services.utils.DBManager;
import org.junit.jupiter.api.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

class DBManagerTest {

    @BeforeEach
    void setUp() throws SQLException {
        DBManager.closeConnection();
    }

    @Test
    void getConnection_shouldReturnValidConnection() throws SQLException {
        Connection connection = DBManager.getConnection();
        assertNotNull(connection);
        assertFalse(connection.isClosed());
    }

    @Test
    void isConnected_shouldReturnTrueWhenConnected() throws SQLException {
        DBManager.getConnection();
        assertTrue(DBManager.isConnected());
    }

    @Test
    void isConnected_shouldReturnFalseWhenNotConnected() throws SQLException {
        DBManager.closeConnection();
        assertFalse(DBManager.isConnected());
    }

    @Test
    void prepareStatement_shouldReturnPreparedStatement() throws SQLException {
        DBManager.getConnection();
        PreparedStatement preparedStatement = DBManager.prepareStatement("SELECT 1");
        assertNotNull(preparedStatement);
    }

    @Test
    void closeConnection_shouldCloseConnection() throws SQLException {
        DBManager.getConnection();
        DBManager.closeConnection();
        assertFalse(DBManager.isConnected());
    }

    @Test
    void closeConnection_shouldHandleSQLException() {
        assertDoesNotThrow(() -> DBManager.closeConnection());
    }
}