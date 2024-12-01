package Services;

import Models.Manufacturer;
import java.sql.*;

public class ManufacturerManager {
    public static Manufacturer pack(ResultSet rs) {
        try {
            return new Manufacturer(
                    rs.getInt("manufacturer_id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("email")
            );
        } catch (SQLException e) {
            return null;
        }
    }
}
