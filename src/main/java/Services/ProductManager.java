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
    public static void addProduct(String name, String category, String vendor, double costPrice, double sellingPrice) {

    }
}
