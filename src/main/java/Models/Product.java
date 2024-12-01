package Models;

public class Product {
    // Attributes
    private int productId;
    private String name;
    private int category;
    private int manufacturer;
    private double costPrice;
    private double sellingPrice;

    // Constructor
    public Product(int productId, String name, int category, int manufacturer, double costPrice, double sellingPrice) {
        this.productId = productId;
        this.setName(name);
        this.setCategory(category);
        this.setManufacturer(manufacturer);
        this.setCostPrice(costPrice);
        this.setSellingPrice(sellingPrice);
    }

    public Product(String entry) throws IllegalArgumentException {
        String[] data = entry.split(",");
        this.setProductId(Integer.parseInt(data[0]));
        this.setName(data[1]);
        this.setCategory(Integer.parseInt(data[2]));
        this.setManufacturer(Integer.parseInt(data[3]));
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

    public int getCategory() {
        return category;
    }

    public int getManufacturer() {
        return manufacturer;
    }

    public double getCostPrice() {
        return costPrice;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    // Setters
    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setName(String name) {
        if (name == null || name.length() > 15) {
            throw new IllegalArgumentException("Name cannot be null or exceed 15 characters");
        }
        this.name = name;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public void setManufacturer(int manufacturer) {
        this.manufacturer = manufacturer;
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
        return this.productId + "," + this.name + "," + this.category + "," + this.manufacturer + "," +
                this.costPrice + "," + this.sellingPrice;
    }
}
