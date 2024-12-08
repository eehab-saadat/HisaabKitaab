package Models;


public class Branch {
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

    @Override
    public String toString() {
        return "Branch{" +
                "branchId=" + branchId +
                ", address='" + address + '\'' +
                '}';
    }

    public String toCSV() {
        return this.branchId + "," + this.address;
    }
}
