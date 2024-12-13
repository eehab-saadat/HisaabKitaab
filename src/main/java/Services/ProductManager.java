package Services;

import Models.Product;
import Services.utils.DBManager;
import Services.utils.FileManager;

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
        String query = "SELECT name FROM ProductCategory WHERE category_id = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, category_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getString("name") : null;
        } catch (SQLException e) {
            return null;
        }
    }
    public static void addProduct(String name, int category, int manufacturer, int vendor_id, double costPrice, double sellingPrice) {
        if (DBManager.isConnected()) {
            FileManager.saveProduct(new Product(0, name, getCategory(category), ManufacturerManager.getManufacturer(manufacturer), VendorManager.getVendor(vendor_id).getName(), costPrice, sellingPrice));
        }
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
                        JOIN ProductVendor pv ON p.product_id = pv.product_id
                        JOIN Vendor v ON v.vendor_id = pv.vendor_id
                        JOIN ProductCategory pc ON pc.category_id = p.category_id
                        JOIN Manufacturer m ON m.manufacturer_id = p.manufacturer_id
                WHERE p.is_deleted = FALSE
            """;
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

    public static boolean addProductVendor(String product, String vendor) {
        int productId = getProductId(product);
        int vendorId = VendorManager.getVendorId(vendor);
        if (productId == -1 || vendorId == -1) {
            return false;
        }
        String query = "INSERT INTO ProductVendor (product_id, vendor_id) VALUES (?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, productId);
            ps.setInt(2, vendorId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error adding product vendor: " + e.getMessage());
            return false;
        }
    }

    private static int getProductId(String product) {
        String query = "SELECT product_id FROM Product WHERE name = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, product);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("product_id") : -1;
        } catch (SQLException e) {
            System.out.println("Error fetching Product ID for " + product + ": " + e.getMessage());
            return -1;
        }
    }

    public static boolean updateProduct(Product product) {
        String query = "UPDATE Product SET name = ?, category_id = ?, manufacturer_id = ?, cost_price = ?, selling_price = ? WHERE product_id = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, product.getName());
            ps.setInt(2, CategoryManager.getCategoryId(product.getCategory()));
            ps.setInt(3, ManufacturerManager.getManufacturerId(product.getManufacturer()));
            ps.setDouble(4, product.getCostPrice());
            ps.setDouble(5, product.getSellingPrice());
            ps.setInt(6, product.getProductId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error updating product: " + e.getMessage());
            return false;
        }
    }

    public static boolean updateProducts(ArrayList<Product> products) {
        for (Product product : products) {
            if (!updateProduct(product)) {
                return false;
            }
        }
        return true;
    }

    public static boolean deleteProduct(int product_id) {
        String query = "UPDATE Product SET is_deleted = TRUE WHERE product_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, product_id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error deleting product: " + e.getMessage());
            return false;
        }
    }

    public static boolean deleteProducts(ArrayList<Integer> products) {
        for (int product_id : products) {
            if (!deleteProduct(product_id)) {
                return false;
            }
        }
        return true;
    }

    public static boolean addProduct(Product product) {
        if (DBManager.isConnected()) {
            FileManager.saveProduct(product);
        }
        String query = "INSERT INTO Product (name, category_id, manufacturer_id, cost_price, selling_price) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, product.getName());
            ps.setInt(2, CategoryManager.getCategoryId(product.getCategory()));
            ps.setInt(3, ManufacturerManager.getManufacturerId(product.getManufacturer()));
            ps.setDouble(4, product.getCostPrice());
            ps.setDouble(5, product.getSellingPrice());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error adding product: " + e.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
//        addProductVendor("Galaxy S21", "Samsung");
//        addProductVendor("iPhone 12", "Apple");


//
        ArrayList<Product> products = getProducts();
        for (Product product : products) {
            System.out.println(product.toString());
            product.setCostPrice(70000);
        }
//        System.out.println("Updating products");
//        updateProducts(products);
//        products = getProducts();
//        for (Product product : products) {
//            System.out.println(product.toString());
//            product.setCostPrice(65000);
//        }
    }
}
