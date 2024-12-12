package Models;

import java.io.Serializable;

public class Vendor implements Serializable {
    // Attributes
    private int vendorId;
    private String address;
    private String phone;
    private String name;

    // Constructor
    public Vendor(int vendorId, String name, String address, String phone) {
        this.vendorId = vendorId;
        this.setAddress(address);
        this.setPhone(phone);
        this.setName(name);
    }

    private void setName(String name) {
        if (name == null || name.length() > 50) {
            throw new IllegalArgumentException("Name cannot be null or exceed 50 characters");
        }
        this.name = name;
    }

    public Vendor(String entry) throws IllegalArgumentException, NumberFormatException {
        String[] data = entry.split(",");
        this.setName(data[0]);
        this.setVendorId(Integer.parseInt(data[1]));
        this.setAddress(data[2]);
        this.setPhone(data[3]);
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

    public String getName() {
        return name;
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
//        try {
//            Integer.parseInt(phone);
//        } catch (NumberFormatException e) {
//            throw new IllegalArgumentException("Phone must contain only numeric characters");
//        }
//        if (!phone.matches("\\d+")) {
//            throw new IllegalArgumentException("Phone must contain only numeric characters");
//        }
        this.phone = phone;
    }

    public String repr() {
        return "Vendor{" +
                "vendorId=" + vendorId +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public String toString() {
        return this.name + "," + this.vendorId + "," + this.address + "," + this.phone;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Vendor)) {
            return false;
        }
        Vendor vendor = (Vendor) obj;
        return vendor.vendorId == this.vendorId && vendor.address.equals(this.address) && vendor.phone.equals(this.phone) && vendor.name.equals(this.name);
    }
}
