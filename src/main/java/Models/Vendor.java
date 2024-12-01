package Models;

public class Vendor {
    private int vendor_id;
    private String name;
    private String phone_no;

    public Vendor(int vendor_id, String name, String phone_no) {
        this.vendor_id = vendor_id;
        this.name = name;
        this.phone_no = phone_no;
    }
    public Vendor(String entry) {
        String[] data = entry.split(",");
        this.setVendor_id(Integer.parseInt(data[0]));
        this.setName(data[1]);
        this.setPhone_no(data[2]);
    }

    //setters
    public void setVendor_id(int vendor_id) {
        this.vendor_id = vendor_id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPhone_no(String phone_no) {
        this.phone_no = phone_no;
    }

    // getters
    public int getVendor_id() {
        return vendor_id;
    }
    public String getName() {
        return name;
    }
    public String getPhone_no() {
        return phone_no;
    }

    @Override
    public String toString() {
        return this.vendor_id+","+this.name+","+this.phone_no;
    }

}
