package Models;

import java.io.Serializable;

public class Employee implements Serializable {
    // Attributes
    private int employeeId;
    private int branchId;
    private String name;
    private String address;
    private String phone;
    private String username;
    private String password;
    private String email;
    private int salary;
    private char type;

    // Constructor
    public Employee(int employeeId, int branchId, String name, String address, String phone, String username,
                    String password, String email, int salary, char type) {
        this.employeeId = employeeId;
        this.branchId = branchId;
        this.setName(name);
        this.setAddress(address);
        this.setPhone(phone);
        this.setUsername(username);
        this.setPassword(password);
        this.setEmail(email);
        this.setSalary(salary);
        this.setType(type);
    }

    public Employee(String entry) throws IllegalArgumentException, NumberFormatException {
        String[] data = entry.split(",");
        this.setEmployeeId(Integer.parseInt(data[0]));
        this.setBranchId(Integer.parseInt(data[1]));
        this.setName(data[2]);
        this.setAddress(data[3]);
        this.setPhone(data[4]);
        this.setUsername(data[5]);
        this.setPassword(data[6]);
        this.setEmail(data[7]);
        this.setSalary(Integer.parseInt(data[8]));
        this.setType(data[9].charAt(0));
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public int getBranchId() {
        return branchId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public int getSalary() {
        return salary;
    }

    public char getType() {
        return type;
    }

    public boolean isFirstTime() {
        return this.password.equals("Password_123");
    }

    // Setters
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    public void setName(String name) {
        if (name == null || name.length() > 15) {
            throw new IllegalArgumentException("Name cannot be null or exceed 15 characters");
        }
        this.name = name;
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

    public void setUsername(String username) {
        if (username == null || username.contains(" ")) {
            throw new IllegalArgumentException("Username cannot be null or contain spaces");
        }
        this.username = username;
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }
        this.password = password;
    }

    public void setEmail(String email) {
        if (!email.matches(".+@.+\\..+")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email;
    }

    public void setSalary(int salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salary = salary;
    }

    public void setType(char type) {
        if ("SBCD".indexOf(type) == -1) {
            throw new IllegalArgumentException("Type must be 'S', 'B', 'C', or 'D'");
        }
        this.type = type;
    }

    public String repr() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", branchId=" + branchId +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                ", salary=" + salary +
                ", type=" + type +
                '}';
    }

    @Override
    public String toString() {
        return this.employeeId + "," + this.branchId + "," + this.name + "," + this.address + "," + this.phone + "," + this.username + "," + this.password + "," + this.email + "," + this.salary + "," + this.type;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Employee)) {
            return false;
        }
        Employee employee = (Employee) obj;
        return employee.employeeId == this.employeeId && employee.branchId == this.branchId && employee.name.equals(this.name) && employee.address.equals(this.address) && employee.phone.equals(this.phone) && employee.username.equals(this.username) && employee.password.equals(this.password) && employee.email.equals(this.email) && employee.salary == this.salary && employee.type == this.type;
    }
}
