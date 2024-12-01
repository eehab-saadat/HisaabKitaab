package Services;


import Models.Employee;
import Services.utils.DBManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.Objects;

public class EmployeeManager {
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

    public static boolean login(String username, String password, char type) {
        String query = "SELECT * FROM Employee WHERE username = ? AND password = ? AND type = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, String.valueOf(type));
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            return false;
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

    public static ArrayList<Employee> getEmployees() {
        String query = "SELECT * FROM Employee";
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

    public static void updateEmployees(ArrayList<Employee> employees) {
        String query = "UPDATE Employee SET branch_id = ?, name = ?, address = ?, phone = ?, username = ?, password = ?, email = ?, salary = ?, type = ? WHERE employee_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            for (Employee employee : employees) {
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
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void addEmployee(int branch_id, String name, String address, String phone, String username, String password, String email, int salary, char type) {
        String query = "INSERT INTO Employee (branch_id, name, address, phone, username, password, email, salary, type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branch_id);
            ps.setString(2, name);
            ps.setString(3, address);
            ps.setString(4, phone);
            ps.setString(5, username);
            ps.setString(6, password);
            ps.setString(7, email);
            ps.setInt(8, salary);
            ps.setString(9, String.valueOf(type));
            ps.executeUpdate();
        } catch (SQLException e) {
            return;
        }
    }
}
