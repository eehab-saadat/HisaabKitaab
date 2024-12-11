package Services;

import Models.Product;
import Models.Vendor;
import Services.utils.DBManager;
import Services.utils.FileManager;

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
            System.out.println("Error creating Vendor object: " + e.getMessage());
            return null;
        }
    }

    public static Vendor getVendor(int vendor_id) {
        String query = "SELECT * FROM Vendor WHERE vendor_id = ? AND is_deleted = FALSE";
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
        String query = "SELECT * FROM Vendor WHERE name = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? pack(rs) : null;
        } catch (SQLException e) {
            return null;
        }
    }

    public static boolean addVendor(String name, String address, String phone) {
        if (!DBManager.isConnected()) {
            FileManager.saveVendor(new Vendor(0, name, address, phone));
            return true;
        }
        String query = "INSERT INTO Vendor (name, address, phone) VALUES (?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, phone);
            ps.executeUpdate();
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error adding Vendor: " + e.getMessage());
            return false;
        }
    }

    public static boolean updateVendor(Vendor vendor) {
        String query = "UPDATE Vendor SET name = ?, address = ?, phone = ? WHERE vendor_id = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, vendor.getName());
            ps.setString(2, vendor.getAddress());
            ps.setString(3, vendor.getPhone());
            ps.setInt(4, vendor.getVendorId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean updateVendors(ArrayList<Vendor> vendors) {
        for (Vendor vendor : vendors) {
            if (!updateVendor(vendor)) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList<Vendor> getVendors() {
        String query = "SELECT * FROM Vendor WHERE is_deleted = FALSE";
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

    public static ArrayList<Product> getVendorProducts(String vendorName) {
        String query = """
                SELECT
                    p.product_id,
                    p.name AS name,
                    pc.name AS category,
                    m.name AS manufacturer,
                    v.name AS vendor,
                    p.cost_price,
                    p.selling_price
                FROM Vendor v
                    JOIN ProductVendor pv ON v.vendor_id = pv.vendor_id
                    JOIN Product p ON pv.product_id = p.product_id
                    JOIN ProductCategory pc ON p.category_id = pc.category_id
                    JOIN Manufacturer m ON m.manufacturer_id = p.manufacturer_id
                WHERE v.name = ? AND p.is_deleted = FALSE;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, vendorName);
            ResultSet rs = ps.executeQuery();
            ArrayList<Product> products = new ArrayList<Product>();
            while (rs.next()) {
                products.add(ProductManager.pack(rs));
            }
            return products;
        } catch (SQLException e) {
            System.out.println("Error fetching Vendor Products of " + vendorName + ": " + e.getMessage());
            return null;
        }
    }

    public static boolean deleteVendor(int vendorId) {
        String query = "UPDATE Vendor SET is_deleted = TRUE WHERE vendor_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, vendorId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static void deleteVendors(ArrayList<Vendor> vendors) {
        for (Vendor vendor : vendors) {
            if (!deleteVendor(vendor.getVendorId())) {
                System.out.println("Error deleting vendor: " + vendor.getVendorId());
            }
        }
    }

    public static boolean addVendor(Vendor vendor) {
        if (!DBManager.isConnected()) {
            FileManager.saveVendor(vendor);
            return true;
        }
        return addVendor(vendor.getName(), vendor.getAddress(), vendor.getPhone());
    }

    public static void main(String[] args) {
        addVendor("Khan Phones", "Pakistan", "1234567890" );
        ArrayList<Vendor> vendors = getVendors();
        if (vendors == null) {
            return;
        }
        for (Vendor vendor : vendors) {
            System.out.println(vendor.getName());
        }
//        addVendor("Samsung", "Korea", "1234567890");
//        addVendor("Apple", "USA", "1234567890");
//        ArrayList<Product> products = getVendorProducts("Samsung");
//        if (products == null) {
//            return;
//        }
//        for (Product product : products) {
//            System.out.println(product.toString());
//        }
    }

    public static int getVendorId(String vendor) {
        String query = "SELECT vendor_id FROM Vendor WHERE name = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            ps.setString(1, vendor);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("vendor_id");
            } else {
                return -1;
            }
        } catch (SQLException e) {
            System.out.println("Error fetching Vendor ID for " + vendor + ": " + e.getMessage());
            return -1;
        }
    }
}
