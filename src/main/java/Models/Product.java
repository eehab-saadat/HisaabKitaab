package Models;

import java.io.Serializable;

public class Product implements Serializable {
    // Attributes
    private int productId;
    private String name;
    private String category;
    private String vendor;
    private String manufacturer;
    private double costPrice;
    private double sellingPrice;

    // Constructor
    public Product(int productId, String name, String category, String manufacturer, String vendor, double costPrice, double sellingPrice) {
        this.productId = productId;
        this.setName(name);
        this.setCategory(category);
        this.setManufacturer(manufacturer);
        this.setVendor(vendor);
        this.setCostPrice(costPrice);
        this.setSellingPrice(sellingPrice);
    }

    public Product(String entry) throws IllegalArgumentException {
        String[] data = entry.split(",");
        this.setProductId(Integer.parseInt(data[0]));
        this.setName(data[1]);
        this.setCategory(data[2]);
        this.setManufacturer(data[3]);
        this.setCostPrice(Double.parseDouble(data[4]));
        this.setSellingPrice(Double.parseDouble(data[5]));
    }

    // Getters
    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public double getCostPrice() {
        return costPrice;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public String getVendor() {
        return vendor;
    }

    // Setters
    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setName(String name) {
        if (name == null || name.length() > 50) {
            throw new IllegalArgumentException("Name cannot be null or exceed 50 characters");
        }
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public void setCostPrice(double costPrice) {
        if (costPrice < 0) {
            throw new IllegalArgumentException("Cost price cannot be negative");
        }
        this.costPrice = costPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        if (sellingPrice < 0) {
            throw new IllegalArgumentException("Selling price cannot be negative");
        }
        this.sellingPrice = sellingPrice;
    }

    @Override
    public String toString() {
        return this.productId + "," + this.name + "," + this.category + "," + this.manufacturer + "," + this.vendor + "," + this.costPrice + "," + this.sellingPrice;
    }

    public String repr() {
        return "Product{" +
                "productId=" + productId +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", vendor='" + vendor + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", costPrice=" + costPrice +
                ", sellingPrice=" + sellingPrice +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Product) {
            Product product = (Product) obj;
            return this.productId == product.productId &&
                    this.name.equals(product.name) &&
                    this.category.equals(product.category) &&
                    this.manufacturer.equals(product.manufacturer) &&
                    this.vendor.equals(product.vendor) &&
                    this.costPrice == product.costPrice &&
                    this.sellingPrice == product.sellingPrice;
        }
        return false;
    }

    public String getProductIdStr() {
        return String.valueOf(this.productId);
    }
}
