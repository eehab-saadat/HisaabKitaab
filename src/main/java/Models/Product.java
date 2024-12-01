package Models;

public class Product {
    private String name;
    private String category;
    private double price_original;
    private double price_sales;
    private int units_per_carton;
    private int available_units;
    private int vendor_id;
    private int product_id;

    public Product(String name, String category, double price_original, double price_sales, int units_per_carton, int available_units, int vendor_id, int product_id) {
        this.name = name;
        this.category = category;
        this.price_original = price_original;
        this.price_sales = price_sales;
        this.units_per_carton = units_per_carton;
        this.available_units = available_units;
        this.vendor_id = vendor_id;
        this.product_id = product_id;
    }
    public Product(String entry) throws  NumberFormatException, IllegalArgumentException {
        String[] data = entry.split(",");
        this.setName(data[0]);
        this.setCategory(data[1]);
        this.setPrice_original(Double.parseDouble(data[2]));
        this.setPrice_sales(Double.parseDouble(data[3]));
        this.setUnits_per_carton(Integer.parseInt(data[4]));
        this.setAvailable_units(Integer.parseInt(data[5]));
        this.setVendor_id(Integer.parseInt(data[6]));
        this.setProduct_id(Integer.parseInt(data[7]));
    }
    // getters
    public String getName() {
        return name;
    }
    public String getCategory() {
        return category;
    }
    public double getPrice_original() {
        return price_original;
    }
    public double getPrice_sales() {
        return price_sales;
    }
    public int getUnits_per_carton() {
        return units_per_carton;
    }
    public int getAvailable_units() {
        return available_units;
    }
    public int getVendor_id() {
        return vendor_id;
    }
    public int getProduct_id() {
        return product_id;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setPrice_original(double price_original) {
        this.price_original = price_original;
    }
    public void setPrice_sales(double price_sales) {
        this.price_sales = price_sales;
    }
    public void setUnits_per_carton(int units_per_carton) {
        this.units_per_carton = units_per_carton;
    }
    public void setAvailable_units(int available_units) {
        this.available_units = available_units;
    }
    public void setVendor_id(int vendor_id) {
        this.vendor_id = vendor_id;
    }
    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public void updateProduct(String name, String category, double price_original, double price_sales, int units_per_carton, int available_units, int vendor_id, int product_id) {
        this.name = name;
        this.category = category;
        this.price_original = price_original;
        this.price_sales = price_sales;
        this.units_per_carton = units_per_carton;
        this.available_units = available_units;
        this.vendor_id = vendor_id;
        this.product_id = product_id;
    }

    // to
    @Override
    public String toString() {
        return this.name+","+this.category+","+this.price_original+","+this.price_sales+
                ","+this.units_per_carton+","+this.available_units+","+this.vendor_id+","+
                this.product_id;
    }
}
