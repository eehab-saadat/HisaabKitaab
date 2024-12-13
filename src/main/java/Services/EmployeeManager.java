package Services;

import Models.Employee;
import Services.utils.DBManager;
import Services.utils.FileManager;

import java.sql.*;
import java.util.ArrayList;

public class EmployeeManager {
    //
    public static Employee pack(ResultSet rs) {
        try {
            return new Employee(
                rs.getInt("employee_id"),
                rs.getInt("branch_id"),
                rs.getString("name"),
                rs.getString("address"),
                rs.getString("phone"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("email"),
                rs.getInt("salary"),
                rs.getString("type").charAt(0)
            );
        } catch (SQLException e) {
            return null;
        }
    }

    public static Employee login(String username, String password, char type) {
        if (username.equals("admin") && password.equals("admin") && type == 'A') {
            return new Employee(0, 0, "Super Admin", "", "", "admin", "admin", "", 0, 'S');
        }
        String query = "SELECT * FROM Employee WHERE username = ? AND password = ? AND type = ? AND is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, String.valueOf(type));
            ResultSet rs = ps.executeQuery();
            return rs.next() ? pack(rs) : null;
        } catch (SQLException e) {
            System.out.println("Error logging in: " + e.getMessage());
            return null;
        }
    }

    public static Employee getEmployee(int employee_id) {
        String query = "SELECT * FROM Employee WHERE employee_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, employee_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? pack(rs) : null;
        } catch (SQLException e) {
            return null;
        }
    }

    public static void addEmployee(int branchId, String name, String address, String phone, String username, String email, int salary, char type) {
        if (!DBManager.isConnected()) {
            FileManager.saveEmployee(new Employee(0, branchId, name, address, phone, username, "Password_123", email, salary, type));
            return;
        }
        String query = "INSERT INTO Employee (branch_id, name, address, phone, username, email, salary, type) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = DBManager.getConnection().prepareStatement(query);) {
            preparedStatement.setInt(1, branchId);
            preparedStatement.setString(2, name);
            preparedStatement.setString(3, address);
            preparedStatement.setString(4, phone);
            preparedStatement.setString(5, username);
            preparedStatement.setString(6, email);
            preparedStatement.setInt(7, salary);
            preparedStatement.setString(8, String.valueOf(type));
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            // use file manager
            System.out.println("Error adding employee: " + e.getMessage());
        }
    }

    public static Employee getEmployee(String username) {
        String query = "SELECT * FROM Employee WHERE username = ?";
        try (PreparedStatement preparedStatement = DBManager.prepareStatement(query);) {
            assert preparedStatement != null;
            preparedStatement.setString(1, username);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return pack(resultSet);
            }
        } catch (SQLException e) {
            System.out.println("Error getting employee: " + e.getMessage());
        }
        return null;
    }

    public static ArrayList<Employee> getEmployees() {
        String query = "SELECT * FROM Employee WHERE is_deleted = FALSE";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            ArrayList<Employee> employees = new ArrayList<>();
            while (rs.next()) {
                employees.add(pack(rs));
            }
            return employees;
        } catch (SQLException e) {
            return null;
        }
    }

    public static boolean addEmployee(Employee employee) {
        if (!DBManager.isConnected()) {
            FileManager.saveEmployee(employee);
            return true;
        }
        String query = "INSERT INTO Employee (branch_id, name, address, phone, username, password, email, salary, type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, employee.getBranchId());
            ps.setString(2, employee.getName());
            ps.setString(3, employee.getAddress());
            ps.setString(4, employee.getPhone());
            ps.setString(5, employee.getUsername());
            ps.setString(6, employee.getPassword());
            ps.setString(7, employee.getEmail());
            ps.setInt(8, Math.max(employee.getSalary(), 0));
            ps.setString(9, String.valueOf(employee.getType()));
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Employee> getEmployees(char type) {
        String query = "SELECT * FROM Employee WHERE is_deleted = FALSE AND type = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, String.valueOf(type));
            ResultSet rs = ps.executeQuery();
            ArrayList<Employee> employees = new ArrayList<>();
            while (rs.next()) {
                employees.add(pack(rs));
            }
            return employees;
        } catch (SQLException e) {
            return null;
        }
    }

    public static boolean updateEmployee(Employee employee) {
        String query = "UPDATE Employee SET branch_id = ?, name = ?, address = ?, phone = ?, username = ?, password = ?, email = ?, salary = ?, type = ? WHERE employee_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, employee.getBranchId());
            ps.setString(2, employee.getName());
            ps.setString(3, employee.getAddress());
            ps.setString(4, employee.getPhone());
            ps.setString(5, employee.getUsername());
            ps.setString(6, employee.getPassword());
            ps.setString(7, employee.getEmail());
            ps.setInt(8, employee.getSalary());
            ps.setString(9, String.valueOf(employee.getType()));
            ps.setInt(10, employee.getEmployeeId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static void updateEmployees(ArrayList<Employee> employees) {
        for (Employee employee : employees) {
            if (!updateEmployee(employee)) {
                System.out.println("Error updating employee: " + employee.getEmployeeId());
            }
        }
    }

    public static boolean deleteEmployee(int employee_id) {
        String query = "UPDATE Employee SET is_deleted = TRUE WHERE employee_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, employee_id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
            return false;
        }
    }

    public static boolean deleteEmployees(ArrayList<Integer> employeeIds) {
        for (int employeeId : employeeIds) {
            if (!deleteEmployee(employeeId)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
//        ArrayList<Employee> employees = EmployeeManager.getEmployees();
//        for (Employee employee: employees) {
//            System.out.println(employee.toString());
//        }
//        deleteEmployee(1);
        Employee employee = EmployeeManager.login("eehab_saadat", "Password_123", 'B');
        if (employee != null) {
            System.out.printf("Employee %s successfully logged in.\n", employee.getName());
        } else {
            System.out.println("Invalid credentials");
        }

        ArrayList<Employee> employees = getEmployees('B');
        for (Employee emp: employees) {
            System.out.println(emp.toString());
        }

//        addEmployee(1, "Fayyez Farrukh", "Faisal Town, Lahore", "03001234567", "fayyez_farrukh", "fayyez2056@gmail.com", 50000, 'C');
//        addEmployee(1, "Huzyefah", "DHA, Lahore", "03001234567", "huzyefah69","huzyefahplayboi@gmail.com", 50000, 'D');

//        ArrayList<Employee> employees  = getEmployees();
//        for (Employee emp: employees) {
//            if (emp.getUsername().equalsIgnoreCase("eehab_saadat")) {
//                emp.setEmail("eehab.saadat@gmail.com");
//            }
//            System.out.println(emp.toString());
//            emp.setPhone("03011042544");
//        }
//        updateEmployees(employees);
//        System.out.println("After updating");
//        employees = getEmployees();
//        for (Employee emp: employees) {
//            System.out.println(emp.toString());
//        }

    }
}
