package Services;

import Models.Product;
import Services.utils.DBManager;

import java.util.ArrayList;
import java.sql.*;

public class ProductManager {
    public static Product pack(ResultSet rs) {
        try {
            return new Product(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getInt("category_id"),
                    rs.getInt("manufacturer_id"),
                    rs.getDouble("cost_price"),
                    rs.getDouble("selling_price")
            );
        } catch (SQLException e) {
            return null;
        }
    }
    public static String getCategory(int category_id) {
        String query = "SELECT name FROM ProductCategory WHERE category_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, category_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getString("name") : null;
        } catch (SQLException e) {
            return null;
        }
    }

    public static int getCategoryId(String name) {
        String query = "SELECT category_id FROM ProductCategory WHERE name = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("category_id") : -1;
        } catch (SQLException e) {
            return -1;
        }
    }

    public static String getVendor(int vendor_id) {
        String query = "SELECT name FROM Vendor WHERE vendor_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, vendor_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getString("name") : null;
        } catch (SQLException e) {
            return null;
        }
    }

    public static int getVendorId(String name) {
        String query = "SELECT vendor_id FROM Vendor WHERE name = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("manufacturer_id") : -1;
        } catch (SQLException e) {
            return -1;
        }
    }

    public static void addProduct(String name, String category, String vendor, double costPrice, double sellingPrice) {
        String query = "INSERT INTO Product (name, category_id, manufacturer_id, cost_price, selling_price) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ps.setInt(2, getCategoryId(category));
            ps.setInt(3, getVendorId(vendor));
            ps.setDouble(4, costPrice);
            ps.setDouble(5, sellingPrice);
            ps.executeUpdate();
        } catch (SQLException e) {
            return;
        }
    }
}
