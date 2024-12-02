package Models;

import java.util.ArrayList;

public class Bill {
    // Attributes
    private int billId;
    private int cashierId;
    ArrayList<Product> product_purchased;
    int subtotal;

    // Constructor
    public Bill(int billId, int cashierId) {
        this.billId = billId;
        this.setCashierId(cashierId);
    }

    public Bill(String entry) throws IllegalArgumentException {
        String[] data = entry.split(",");
        this.setBillId(Integer.parseInt(data[0]));
        this.setCashierId(Integer.parseInt(data[1]));
    }

    // Getters
    public int getBillId() {
        return billId;
    }

    public int getCashierId() {
        return cashierId;
    }

    // Setters
    public void setBillId(int billId) {
        this.billId = billId;
    }

    public void setCashierId(int cashierId) {
        this.cashierId = cashierId;
    }

    @Override
    public String toString() {
        return this.billId + "," + this.cashierId;
    }
}
