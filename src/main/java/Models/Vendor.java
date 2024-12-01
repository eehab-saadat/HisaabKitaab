package Models;

public class Vendor {
    // Attributes
    private int vendorId;
    private String address;
    private String phone;

    // Constructor
    public Vendor(int vendorId, String address, String phone) {
        this.vendorId = vendorId;
        this.setAddress(address);
        this.setPhone(phone);
    }

    public Vendor(String entry) throws IllegalArgumentException, NumberFormatException {
        String[] data = entry.split(",");
        this.setVendorId(Integer.parseInt(data[0]));
        this.setAddress(data[1]);
        this.setPhone(data[2]);
    }

    // Getters
    public int getVendorId() {
        return vendorId;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    // Setters
    public void setVendorId(int vendorId) {
        this.vendorId = vendorId;
    }

    public void setAddress(String address) {
        if (address == null || address.length() > 50) {
            throw new IllegalArgumentException("Address cannot be null or exceed 50 characters");
        }
        this.address = address;
    }

    public void setPhone(String phone) {
        if (!phone.matches("[0-9]*")) {
            throw new IllegalArgumentException("Phone must contain only numeric characters");
        }
        this.phone = phone;
    }

    @Override
    public String toString() {
        return this.vendorId + "," + this.address + "," + this.phone;
    }
}
