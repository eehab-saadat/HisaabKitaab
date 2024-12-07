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
                    rs.getString("category"),
                    rs.getString("manufacturer"),
                    rs.getString("vendor"),
                    rs.getDouble("cost_price"),
                    rs.getDouble("selling_price")
            );
        } catch (SQLException e) {
            System.out.println("SQLError packing product: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.out.println("Error packing product: " + e.getMessage());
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
    public static void addProduct(String name, int category, int manufacturer, double costPrice, double sellingPrice) {
        String query = "INSERT INTO Product (name, category_id, manufacturer_id, cost_price, selling_price) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = DBManager.prepareStatement(query)) {
            assert preparedStatement != null;
            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, category);
            preparedStatement.setInt(3, manufacturer);
            preparedStatement.setDouble(4, costPrice);
            preparedStatement.setDouble(5, sellingPrice);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }

    public static ArrayList<Product> getProducts() {
        String query = "SELECT * FROM Product";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            ArrayList<Product> products = new ArrayList<>();
            while (rs.next()) {
                products.add(pack(rs));
            }
            return products;
        } catch (SQLException e) {
            return null;
        }
    }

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

    public static void main(String[] args) {
        ArrayList<Product> products = getProducts();
        for (Product product : products) {
            System.out.println(product.getName());
        }
    }

    public static String[] getAllCategories() {
//        String query = "SELECT name FROM ProductCategory";
//        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
//            assert ps != null;
//            ResultSet rs = ps.executeQuery();
//            ArrayList<String> categories = new ArrayList<>();
//            while (rs.next()) {
//                categories.add(rs.getString("name"));
//            }
//            return categories.toArray(new String[0]);
//        } catch (SQLException e) {
//            return null;
//        }

        return new String[]{"Electronics", "Clothing", "Groceries", "Stationery"};
    }
}
