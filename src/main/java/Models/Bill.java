package Models;

import java.io.Serializable;
import java.util.HashMap;

public class Bill implements Serializable {
    // Attributes
    private int billId;
    private int cashierId;
    private HashMap<Product, Integer> items;

    // Constructor
    public Bill(int billId, int cashierId, HashMap<Product, Integer> items) {
        this.billId = billId;
        this.setCashierId(cashierId);
        this.setItems(items);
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

    public HashMap<Product, Integer> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0;
        for (Product product : items.keySet()) {
            total += product.getSellingPrice() * items.get(product);
        }
        return total;
    }

    public double getTax() {
        return getTotal() * 0.13;
    }

    public double getGrandTotal() {
        return getTotal() + getTax();
    }

    // Setters
    public void setBillId(int billId) {
        this.billId = billId;
    }

    public void setCashierId(int cashierId) {
        this.cashierId = cashierId;
    }

    public void setItems(HashMap<Product, Integer> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        //return billId + "," + cashierId + "\n" + items;
        return billId + "," + cashierId + "," + getTotal() + "," + getTax() + "," + getGrandTotal();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Bill)) {
            return false;
        }
        Bill bill = (Bill) obj;
        return bill.billId == this.billId && bill.cashierId == this.cashierId && bill.items.equals(this.items);
    }

    public String repr() {
        return "Bill{" +
                "billId=" + billId +
                ", cashierId=" + cashierId +
                ", items=" + items +
                '}';

        // build string from items
//        StringBuilder sb = new StringBuilder();
//        sb.append(this.billId).append(",").append(this.cashierId).append("\n");
//        for (Product product : items.keySet()) {
//            sb.append(product.toString()).append(" x").append(items.get(product)).append("\n");
//        }
//        sb.append("\n");
//        return sb.toString();
    }
}
