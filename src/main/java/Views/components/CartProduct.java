package Views.components;

public class CartProduct {
    //String[] table_headers = new String[]{"ID", "Name", "Category", "Quantity", "Unit Price", "Total"};
    private int id;
    private String name;
    private String category;
    private int quantity;
    double unitPrice;
    double total;

    // setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    // getters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotal() {
        return total;
    }

    public CartProduct(int id, String name, String category, int quantity, double unitPrice, double total) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.total = total;
    }

    @Override
    public String toString() {
        return String.valueOf(id) + "," + name + "," + category + "," + String.valueOf(quantity) + "," + String.valueOf(unitPrice) + "," + String.valueOf(total);
    }
}
