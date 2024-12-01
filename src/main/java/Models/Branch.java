package Models;

public class Branch {
    private int branch_id;
    private String address;
    private String employee_count;

    public Branch(int branch_id, String address, String employee_count) {
        this.branch_id = branch_id;
        this.address = address;
        this.employee_count = employee_count;
    }
    public Branch(@org.jetbrains.annotations.NotNull String entry) throws NumberFormatException, IllegalArgumentException {
        String[] data = entry.split(",");
        this.setBranch_id(Integer.parseInt(data[0]));
        this.setAddress(data[1]);
        this.setEmployee_count(data[2]);
    }
    // getters
    public int getBranch_id() {
        return branch_id;
    }
    public String getAddress() {
        return address;
    }
    public String getEmployee_count() {
        return employee_count;
    }

    // setters
    public void setBranch_id(int branch_id) {
        this.branch_id = branch_id;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setEmployee_count(String employee_count) {
        this.employee_count = employee_count;
    }

    @Override
    public String toString() {
        return this.branch_id+","+this.address+","+this.employee_count;
    }
}
