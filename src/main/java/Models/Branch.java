package Models;


import java.io.Serializable;

public class Branch implements Serializable {
    // Attributes
    private int branchId;
    private String address;

    // Constructor
    public Branch(int branchId, String address) {
        this.branchId = branchId;
        this.address = address;
    }

    public Branch(String entry) throws IllegalArgumentException {
        String[] data = entry.split(",");
        this.setBranchId(Integer.parseInt(data[0]));
        this.setAddress(data[1]);
    }

    // Getters
    public int getBranchId() {
        return branchId;
    }

    public String getAddress() {
        return address;
    }

    // Setters
    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    public void setAddress(String address) {
        if (address == null || address.isEmpty()) {
            throw new IllegalArgumentException("Address cannot be null or empty");
        }
        this.address = address;
    }

    public String repr() {
        return "Branch{" +
                "branchId=" + branchId +
                ", address='" + address + '\'' +
                '}';
    }

    @Override
    public String toString() {
        return this.branchId + "," + this.address;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Branch)) {
            return false;
        }
        Branch branch = (Branch) obj;
        return branch.branchId == this.branchId && branch.address.equals(this.address);
    }
}
