package Services;

import java.sql.*;
import java.util.HashMap;

import Models.Product;
import Services.utils.DBManager;

public class InventoryManager {
    public static boolean addProduct(int product_id, int branch_id, int quantity) {
        int stocked_units = getStockedUnits(product_id, branch_id);
        String query = "INSERT INTO ProductInventory (product_id, branch_id, stocked_units) VALUES (?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, product_id);
            ps.setInt(2, branch_id);
            ps.setInt(3, stocked_units + quantity);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public static int getStockedUnits(int product_id) {
        String query = "SELECT SUM(stocked_units) AS total_units FROM ProductInventory WHERE product_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, product_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("total_units") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    public static int getStockedUnits(int product_id, int branch_id) {
        String query = "SELECT stocked_units FROM ProductInventory WHERE product_id = ? AND branch_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, product_id);
            ps.setInt(2, branch_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("stocked_units") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    public static boolean removeProduct(int product_id, int branch_id, int quantity) {
        int stocked_units = getStockedUnits(product_id, branch_id);
        if (stocked_units < quantity) {
            return false;
        }
        String query = "UPDATE ProductInventory SET stocked_units = ? WHERE product_id = ? AND branch_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, stocked_units - quantity);
            ps.setInt(2, product_id);
            ps.setInt(3, branch_id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean isQuantityAvailable(int product_id, int branch_id, int quantity) {
        return getStockedUnits(product_id, branch_id) >= quantity;
    }

    public static boolean isQuantityAvailable(HashMap<Product, Integer> cart, int branch_id) {
        for (Product product : cart.keySet()) {
            if (!isQuantityAvailable(product.getProductId(), branch_id, cart.get(product))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        addProduct(1,1,10);
        addProduct(1, 2, 15);
        addProduct(2, 1, 20);
        System.out.println(getStockedUnits(1));
        System.out.println(getStockedUnits(1, 1));
//        removeProduct(1,2, 5);
        System.out.println(getStockedUnits(1, 2));
    }
}
