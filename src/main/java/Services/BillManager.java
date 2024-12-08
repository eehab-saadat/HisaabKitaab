package Services;

import Models.Bill;
import Models.Product;
import Services.utils.DBManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BillManager {
    // TODO: Throw error in all reading methods
    // TODO: Implement FileManager in all writing methods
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

    public static boolean updateBill(Bill bill) {
        HashMap<Product, Integer> items = bill.getItems();
        String query = "UPDATE Bill SET cashier_id = ? WHERE bill_id = ?";

        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, bill.getCashierId());
            ps.setInt(2, bill.getBillId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating bill: " + e.getMessage());
            return false;
        }

        query = "UPDATE ProductSale SET units_sold = ? WHERE bill_id = ? AND product_id = ?";
        for (Map.Entry<Product, Integer> item: items.entrySet()) {
            try (PreparedStatement ps = DBManager.prepareStatement(query)) {
                assert ps != null;
                ps.setInt(1, item.getValue());
                ps.setInt(2, bill.getBillId());
                ps.setInt(3, item.getKey().getProductId());
                ps.executeUpdate();
            } catch (SQLException e) {
                System.out.println("Error updating product sale: " + e.getMessage());
                return false;
            }
        }

        return true;
    }

    public static boolean updateBills(ArrayList<Bill> bills) {
        for (Bill bill: bills) {
            if (!updateBill(bill)) {
                return false;
            }
        }
        return true;
    }

    public static boolean deleteBill(int bill_id) {
        String query = "UPDATE Bill SET is_deleted = TRUE WHERE bill_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, bill_id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error deleting bill: " + e.getMessage());
            e.printStackTrace();
            return false;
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

    public static boolean addBill(Bill bill) {
        int bill_id = generateBill(bill.getCashierId());
        if (bill_id == -1) {
            return false;
        }

        for (Map.Entry<Product, Integer> item : bill.getItems().entrySet()) {
            if (!addProductSale(bill_id, item.getKey().getProductId(), BranchManager.getBranchIdFromCashier(bill.getCashierId()), item.getValue())) {
                return false;
            }
        }

        return true;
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

    public static HashMap<Product, Integer> getBillItems(int bill_id) {
        String query = """
                SELECT
                        p.product_id,
                        p.name AS name,
                        pc.name AS category,
                        m.name AS manufacturer,
                        v.name AS vendor,
                        p.cost_price,
                        p.selling_price,
                        ps.units_sold AS quantity
                    FROM Product p
                             JOIN ProductSale ps ON ps.product_id = p.product_id
                             JOIN Bill b ON b.bill_id = ps.bill_id
                             JOIN ProductVendor pv ON p.product_id = pv.product_id
                             JOIN Vendor v ON v.vendor_id = pv.vendor_id
                             JOIN ProductCategory pc ON pc.category_id = p.category_id
                             JOIN Manufacturer m ON m.manufacturer_id = p.manufacturer_id
                    WHERE b.bill_id = ?;
            """;

        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, bill_id);
            ResultSet rs = ps.executeQuery();
            HashMap<Product, Integer> items = new HashMap<>();
            while (rs.next()) {
                Product product = ProductManager.pack(rs);
                items.put(product, rs.getInt("quantity"));
            }
            return items;
        } catch (SQLException e) {
            System.out.println("Error fetching bill items: " + e.getMessage());
            return null;
        }
    }

    public static HashMap<Integer, Integer> getBillMetaData() {
        String query = "SELECT bill_id, cashier_id FROM Bill";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            HashMap<Integer, Integer> bills = new HashMap<>();
            while (rs.next()) {
                bills.put(rs.getInt("bill_id"), rs.getInt("cashier_id"));
            }
            return bills;
        } catch (SQLException e) {
            System.out.println("Error fetching bill metadata: " + e.getMessage());
            return null;
        }
    }

    public static HashMap<Integer, Integer> getBillMetaData(int id, String type) {
        String query;
        if (type.equalsIgnoreCase("cashier"))
            query = "SELECT bill_id, cashier_id FROM Bill WHERE cashier_id = ?";
        else if (type.equalsIgnoreCase("branch"))
            query = """
                SELECT bill_id, cashier_id FROM Bill
                JOIN Employee e ON e.employee_id = cashier_id
                WHERE e.branch_id = ?;
                """;
        else {
            throw new IllegalArgumentException("Invalid Type Entered.");
        }

        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            HashMap<Integer, Integer> bills = new HashMap<>();
            while (rs.next()) {
                bills.put(rs.getInt("bill_id"), rs.getInt("cashier_id"));
            }
            return bills;
        } catch (SQLException e) {
            System.out.println("Error fetching bill metadata: " + e.getMessage());
            return null;
        }
    }

    public static ArrayList<Bill> getAllBills() {
        HashMap<Integer, Integer> meta_data = getBillMetaData();
        ArrayList<Bill> bills = new ArrayList<>();
        assert meta_data != null;
        for (Map.Entry<Integer, Integer> entry : meta_data.entrySet()) {
            HashMap<Product, Integer> items = getBillItems(entry.getKey());
            if (items != null) {
                bills.add(new Bill(entry.getKey(), entry.getValue(), items));
            }
        }
        if (bills.isEmpty()) {
            return null;
        }
        return bills;
    }

    public static ArrayList<Bill> getAllBills(int id, String type) {
        HashMap<Integer, Integer> meta_data = getBillMetaData(id, type);
        ArrayList<Bill> bills = new ArrayList<>();
        assert meta_data != null;
        for (Map.Entry<Integer, Integer> entry : meta_data.entrySet()) {
            HashMap<Product, Integer> items = getBillItems(entry.getKey());
            if (items != null) {
                bills.add(new Bill(entry.getKey(), entry.getValue(), items));
            }
        }
        if (bills.isEmpty()) {
            return null;
        }
        return bills;
    }

    public static void main(String[] args) {
//        InventoryManager.addProduct()
//        System.out.println(getBillItems(1));
        ArrayList<Bill> bills = getAllBills();
        System.out.println("Printing Bills");
        for (Bill bill : bills) {
            System.out.println(bill);
        }
//        ArrayList<Product> products = ProductManager.getProducts();
//        HashMap<Product, Integer> cart = new HashMap<>();
//        cart.put(products.get(0), 5);
//        cart.put(products.get(1), 10);
//        if (InventoryManager.isQuantityAvailable(cart, 1)) {
//            System.out.println("Quantity available");
//            System.out.println(checkout(cart, 2, 1));
//            System.out.println("Products checked out.");
//        } else {
//            System.out.println("Quantity not available");
//        }
    }
}
