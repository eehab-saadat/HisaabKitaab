package Services;

import Models.Product;
import Services.utils.DBManager;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CategoryManager {
    public static int getCategoryId(String category_name) {
        String query = "SELECT category_id FROM ProductCategory WHERE name =?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            ps.setString(1, category_name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("category_id");
            } else {
                return -1;
            }
        } catch (SQLException e) {
            System.out.println("Error fetching Category ID for " + category_name + ": " + e.getMessage());
            return -1;
        }
    }

    public static ArrayList<Product> getProducts(String category) {
        if (category.equalsIgnoreCase("all")) {
            return ProductManager.getProducts();
        }

        String query = """
                SELECT
                    p.product_id,
                    p.name AS name,
                    pc.name AS category,
                    m.name AS manufacturer,
                    v.name AS vendor,
                    p.cost_price,
                    p.selling_price
                FROM Product p
                JOIN ProductVendor pv ON pv.product_id = p.product_id
                JOIN Vendor v ON pv.vendor_id = v.vendor_id
                JOIN ProductCategory pc ON p.category_id = pc.category_id
                JOIN Manufacturer m ON p.manufacturer_id = m.manufacturer_id
                WHERE pc.name = ?
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            int categoryId = getCategoryId(category);
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();
            ArrayList<Product> products = new ArrayList<>();
            while (rs.next()) {
                products.add(ProductManager.pack(rs));
            }
            return products;
        } catch (SQLException e) {
            System.out.println("Error fetching products for category " + category + ": " + e.getMessage());
            return null;
        }
    }

    public static ArrayList<String> getAllCategories() {
        String query = "SELECT name FROM ProductCategory WHERE is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            ArrayList<String> categories = new ArrayList<>();
            while (rs.next()) {
                categories.add(rs.getString("name"));
            }
            return categories;
        } catch (SQLException e) {
            System.out.println("Error fetching categories: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        System.out.println(getCategoryId("Mobiles"));
        ArrayList<Product> products = getProducts("all");
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public static ArrayList<String> getCategories() {
        String query = "SELECT name FROM ProductCategory";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            ArrayList<String> categories = new ArrayList<>();
            while (rs.next()) {
                categories.add(rs.getString("name"));
            }
            return categories;
        } catch (SQLException e) {
            System.out.println("Error fetching categories: " + e.getMessage());
            return null;
        }
    }
}
