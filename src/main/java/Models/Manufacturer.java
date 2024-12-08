package Models;

import java.io.Serial;
import java.io.Serializable;

public class Manufacturer implements Serializable {
    // Attributes
    private int manufacturerId;
    private String name;
    private String address;
    private String email;

    // Constructor
    public Manufacturer(int manufacturerId, String name, String address, String email) {
        this.manufacturerId = manufacturerId;
        this.setName(name);
        this.setAddress(address);
        this.setEmail(email);
    }

    public Manufacturer(String entry) throws IllegalArgumentException {
        String[] data = entry.split(",");
        this.setManufacturerId(Integer.parseInt(data[0]));
        this.setName(data[1]);
        this.setAddress(data[2]);
        this.setEmail(data[3]);
    }

    // Getters
    public int getManufacturerId() {
        return manufacturerId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setManufacturerId(int manufacturerId) {
        this.manufacturerId = manufacturerId;
    }

    public void setName(String name) {
        if (name == null || name.length() > 15) {
            throw new IllegalArgumentException("Name cannot be null or exceed 15 characters");
        }
        this.name = name;
    }

    public void setAddress(String address) {
        if (address != null && address.length() > 50) {
            throw new IllegalArgumentException("Address cannot exceed 50 characters");
        }
        this.address = address;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches(".+@.+\\..+")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email;
    }

    public String repr() {
        return "Manufacturer{" +
                "manufacturerId=" + manufacturerId +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public String toString() {
        return this.manufacturerId + "," + this.name + "," + this.address + "," + this.email;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Manufacturer)) {
            return false;
        }
        Manufacturer manufacturer = (Manufacturer) obj;
        return manufacturer.manufacturerId == this.manufacturerId && manufacturer.name.equals(this.name) && manufacturer.address.equals(this.address) && manufacturer.email.equals(this.email);
    }
}
