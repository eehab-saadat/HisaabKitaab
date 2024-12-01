package Services;

import Models.Product;
import Services.utils.DBManager;

import java.sql.*;
import java.util.HashMap;

public class BillManager {

    public static void addBillAndProductSales(int cashierId, HashMap<Product, Integer> productPurchasedMap) {
        String insertBillQuery = "INSERT INTO Bill (cashier_id) VALUES (?)";
        String callProductSaleProcedure = "{CALL AddProductSale(?, ?, ?, ?, ?)}";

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
            try (CallableStatement saleStmt = conn.prepareCall(callProductSaleProcedure)) {
                for (Product product : productPurchasedMap.keySet()) {
                    int unitsSold = productPurchasedMap.get(product);

                    saleStmt.setTimestamp(1, new Timestamp(System.currentTimeMillis())); // done_at
                    saleStmt.setInt(2, product.getProductId()); // product_id
                    saleStmt.setInt(3, product.getCategory()); // Assume branch_id is category here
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
        }
    }
}
