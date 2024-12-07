package Services;

import Models.Vendor;
import Services.utils.DBManager;

import java.sql.*;
import java.util.ArrayList;

public class VendorManager {
    public static Vendor pack(ResultSet rs) {
        try {
            return new Vendor(
                    rs.getInt("vendor_id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("phone")
            );
        } catch (Exception e) {
            return null;
        }
    }

    public static Vendor getVendor(int vendor_id) {
        String query = "SELECT * FROM Vendor WHERE vendor_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, vendor_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? pack(rs) : null;
        } catch (SQLException e) {
            return null;
        }
    }

    public static Vendor getVendor(String name) {
        String query = "SELECT * FROM Vendor WHERE name = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? pack(rs) : null;
        } catch (SQLException e) {
            return null;
        }
    }

    public static boolean addVendor(String name, String address, String phone, int product_id) {
        String query = "INSERT INTO Vendor (name, address, phone) VALUES (?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, phone);
            ps.executeUpdate();
            query = "SELECT * FROM Vendor GROUP BY vendor_id DESC LIMIT 1";
            ResultSet rs = ps.executeQuery(query);
            query = "INSERT INTO ProductVendor (product_id, vendor_id) VALUES (?, ?)";
            PreparedStatement ps2 = DBManager.prepareStatement(query);
            assert ps2 != null;
            ps2.setInt(1, product_id);
            ps2.setInt(2, rs.getInt("vendor_id"));
            return ps2.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean updateVendor(int vendor_id, String name, String address, String phone) {
        String query = "UPDATE Vendor SET name = ?, address = ?, phone = ? WHERE vendor_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, phone);
            ps.setInt(4, vendor_id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static ArrayList<Vendor> getVendors() {
        String query = "SELECT * FROM Vendor";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            ArrayList<Vendor> vendors = new ArrayList<>();
            while (rs.next()) {
                vendors.add(pack(rs));
            }
            return vendors;
        } catch (SQLException e) {
            return null;
        }
    }
}
