package Services;

import Models.Product;
import java.util.ArrayList;

public class ProductManager {
    // for all function related to product management (inventory management)


    //////// REQUIRED IN FRONTEND ////////// // TODO: implement these functions
    public static void addProduct(String nam, String category, String manufacturer, double costPrice, double sellingPrice) {
        // add product to the database
    }
    public static Product getProduct(String name) {
        // get product from the database
        return null;
    }
    public static Product getProduct(int id) {
        // get product from the database
        return null;
    }
    public static ArrayList<Product> getAllProducts() {
        // get all products from the database
        return new ArrayList<>();
    }
    public static ArrayList<Product> getAllProducts(String category) {
        // get all products from the database of the given category
        return new ArrayList<>();
    }
}
