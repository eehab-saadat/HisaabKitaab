package Services;

import Models.Product;
import Services.utils.DBManager;

import java.sql.*;
import java.util.HashMap;

public class BillManager {

    // Method to add a bill and update ProductSale table
    public void addBillAndProductSales(int cashierId, HashMap<Product, Integer> productPurchasedMap) {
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
}
