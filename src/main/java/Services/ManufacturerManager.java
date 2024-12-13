package Services;

import Models.Manufacturer;
import Models.Product;
import Services.utils.DBManager;

import java.sql.*;
import java.util.ArrayList;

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

    public static int getManufacturerId(String manufacturer) {
        String query = "SELECT manufacturer_id FROM Manufacturer WHERE name = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            ps.setString(1, manufacturer);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("manufacturer_id");
            } else {
                return -1;
            }
        } catch (SQLException e) {
            System.out.println("Error fetching Manufacturer ID for " + manufacturer + ": " + e.getMessage());
            return -1;
        }
    }

    public static boolean addManufacturer(String name, String address, String email) {
        String query = "INSERT INTO Manufacturer (name, address, email) VALUES (?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, email);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean updateManufacturer(Manufacturer manufacturer) {
        String query = "UPDATE Manufacturer SET name = ?, address = ?, email = ? WHERE manufacturer_id = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, manufacturer.getName());
            ps.setString(2, manufacturer.getAddress());
            ps.setString(3, manufacturer.getEmail());
            ps.setInt(4, manufacturer.getManufacturerId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static ArrayList<Manufacturer> getManufacturers() {
        String query = "SELECT * FROM Manufacturer WHERE is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            ArrayList<Manufacturer> manufacturers = new ArrayList<>();
            while (rs.next()) {
                manufacturers.add(pack(rs));
            }
            return manufacturers;
        } catch (SQLException e) {
            return null;
        }
    }

    public static boolean deleteManufacturer(int manufacturerId) {
        String query = "UPDATE Manufacturer SET is_deleted = TRUE WHERE manufacturer_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, manufacturerId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean deleteManufacturers(ArrayList<Integer> manufacturerIds) {
        for (int manufacturerId : manufacturerIds) {
            if (!deleteManufacturer(manufacturerId)) {
                return false;
            }
        }
        return true;
    }

    public static String getManufacturer(int manufacturer_id) {
        String query = "SELECT name FROM Manufacturer WHERE manufacturer_id = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, manufacturer_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getString("name") : null;
        } catch (SQLException e) {
            return null;
        }
    }
}
