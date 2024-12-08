package Services;

import Models.Product;
import Services.utils.DBManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BillManager {

    // Method to add a bill and update ProductSale table
    public static void addBillAndProductSales(int cashierId, HashMap<Product, Integer> productPurchasedMap) {
        String insertBillQuery = "INSERT INTO Bill (cashier_id) VALUES (?)";
        String insertProductSaleQuery = """
                INSERT INTO ProductSale (done_at, product_id, branch_id, units_sold, bill_id)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBManager.getConnection()) {
            conn.setAutoCommit(false); // Start transaction

            // Step 1: Insert into Bill table
            int billId;
            try (PreparedStatement billStmt = conn.prepareStatement(insertBillQuery, Statement.RETURN_GENERATED_KEYS)) {
                billStmt.setInt(1, cashierId);
                billStmt.executeUpdate();

                // Get the generated bill ID
                try (ResultSet rs = billStmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        billId = rs.getInt(1);
                    } else {
                        throw new SQLException("Failed to retrieve bill ID.");
                    }
                }
            }

            // Step 2: Insert into ProductSale table for each product
            try (PreparedStatement saleStmt = conn.prepareStatement(insertProductSaleQuery)) {
                for (Product product : productPurchasedMap.keySet()) {
                    int unitsSold = productPurchasedMap.get(product);

                    saleStmt.setTimestamp(1, new Timestamp(System.currentTimeMillis())); // done_at
                    saleStmt.setInt(2, product.getProductId()); // product_id
                    saleStmt.setInt(3, CategoryManager.getCategoryId(product.getCategory())); // Assume category represents branch_id
                    saleStmt.setInt(4, unitsSold); // units_sold
                    saleStmt.setInt(5, billId); // bill_id

                    saleStmt.addBatch();
                }
                saleStmt.executeBatch();
            }

            // Commit transaction
            conn.commit();
            System.out.println("Bill and product sales added successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
            try (Connection conn = DBManager.getConnection()) {
                conn.rollback();
                System.out.println("Transaction rolled back due to error.");
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            throw new RuntimeException("Failed to add bill and product sales.");
        }
    }

    public static int generateBill(int cashier_id) {
        String query = "INSERT INTO Bill (cashier_id) VALUES (?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            assert ps != null;
            ps.setInt(1, cashier_id);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            } else {
                return -1;
            }
        } catch (SQLException e) {
            System.out.println("Error generating bill: " + e.getMessage());
            return -1;
        }
    }

    public static boolean addProductSale(int bill_id, int product_id, int branch_id, int quantity) {
        String query = "INSERT INTO ProductSale (bill_id, product_id, branch_id, units_sold) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, bill_id);
            ps.setInt(2, product_id);
            ps.setInt(3, branch_id);
            ps.setInt(4, quantity);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error adding product sale: " + e.getMessage());
            return false;
        }
    }

    public static boolean checkout(HashMap<Product,Integer> product_cart, int cashier_id, int branch_id) {
        if (!InventoryManager.isQuantityAvailable(product_cart, branch_id)) {
            return false;
        }

        int bill_id = generateBill(cashier_id);
        if (bill_id == -1) {
            return false;
        }
        for (Map.Entry<Product, Integer> item : product_cart.entrySet()) {
//            if (!InventoryManager.removeProduct(item.getKey().getProductId(), branch_id, item.getValue())) {
//                return false;
//            }
            if (!addProductSale(bill_id, item.getKey().getProductId(), branch_id, item.getValue())) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
//        InventoryManager.addProduct()
        ArrayList<Product> products = ProductManager.getProducts();
        HashMap<Product, Integer> cart = new HashMap<>();
        cart.put(products.get(0), 5);
        cart.put(products.get(1), 10);
        if (InventoryManager.isQuantityAvailable(cart, 1)) {
            System.out.println("Quantity available");
            System.out.println(checkout(cart, 2, 1));
            System.out.println("Products checked out.");
        } else {
            System.out.println("Quantity not available");
        }
    }
}
