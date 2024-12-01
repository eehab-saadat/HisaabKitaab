package Models;

import Common.Constants;

public class Employee {
    // attributes
    private String name;
    private int employee_id;
    private String email;
    private String password;
    private int branch_code;
    private double phone_no;
    private double salary;
    private String title;// title can only be cashier, manager, datalogger, superadmin

    // constructor
    public Employee(String name, int employee_id, String email, String password, int branch_code, double phone_no, double salary, String title) {
        this.name = name;
        this.employee_id = employee_id;
        this.email = email;
        this.password = password;
        this.branch_code = branch_code;
        this.phone_no = phone_no;
        this.setSalary(salary);
        this.setTitle(title);
    }
    public Employee(String entry) throws NumberFormatException, IllegalArgumentException {
        String[] data = entry.split(",");
        this.setName(data[0]);
        this.setEmployee_id(Integer.parseInt(data[1]));
        this.setEmail(data[2]);
        this.setPassword(data[3]);
        this.setBranch_code(Integer.parseInt(data[4]));
        this.setPhone_no(Double.parseDouble(data[5]));
        this.setSalary(Double.parseDouble(data[6]));
        this.setTitle(data[7]);
    }
    //getters
    public String getName() {
        return name;
    }
    public int getEmployee_id() {
        return employee_id;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
    public int getBranch_code() {
        return branch_code;
    }
    public double getPhone_no() {
        return phone_no;
    }
    public double getSalary() {
        return salary;
    }
    public String getTitle() {
        return title;
    }

    // seeters
    public void setName(String name) {
        this.name = name;
    }
    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setBranch_code(int branch_code) {
        this.branch_code = branch_code;
    }
    public void setPhone_no(double phone_no) {
        this.phone_no = phone_no;
    }
    public void setSalary(double salary) {
        if(salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        } else {
            this.salary = salary;
        }
    }
    public void setTitle(String title) {
        // check if title is valid
        if(Constants.EMPLOYEE_TYPES.contains(title)) {
            this.title = title;
        } else {
            throw new IllegalArgumentException("Invalid employee title");
        }
    }

    @Override
    public String toString() {
        return this.name+","+this.employee_id+","+this.email+","+this.password+","+
                this.branch_code+","+this.phone_no+","+this.salary+","+this.title;
    }
}
