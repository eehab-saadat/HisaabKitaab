package Services;

<<<<<<< HEAD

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
=======
import Models.Employee;
import Services.utils.DBManager;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeeManager {
    public static Employee pack(ResultSet resultSet) {
        try {
            return new Employee(
                    resultSet.getInt("employee_id"),
                    resultSet.getInt("branch_id"),
                    resultSet.getString("name"),
                    resultSet.getString("address"),
                    resultSet.getString("phone"),
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("email"),
                    resultSet.getInt("salary"),
                    resultSet.getString("type").charAt(0)
            );
        } catch (Exception e) {
            System.out.println("Error packing employee: " + e.getMessage());
        }
        return null;
    }

    public static void addEmployee(int branchId, String name, String address, String phone, String username, String email, int salary, char type) {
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
            System.out.println("Error adding employee: " + e.getMessage());
        }
    }

    public static Employee getEmployee(String username) {
        String query = "SELECT * FROM Employee WHERE username = ?";
        try (PreparedStatement preparedStatement = DBManager.getConnection().prepareStatement(query);) {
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

    public static Employee getEmployee(int employeeId) {
        String query = "SELECT * FROM Employee WHERE employee_id = ?";
        try (PreparedStatement preparedStatement = DBManager.getConnection().prepareStatement(query);) {
            preparedStatement.setInt(1, employeeId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return pack(resultSet);
            }
        } catch (SQLException e) {
            System.out.println("Error getting employee: " + e.getMessage());
        }
        return null;
>>>>>>> be792e2373d4fc62f15e54633d6463c5239022c6
    }

    public static ArrayList<Employee> getEmployees() {
        String query = "SELECT * FROM Employee";
<<<<<<< HEAD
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
=======
        ArrayList<Employee> employees = new ArrayList<>();
        try (PreparedStatement preparedStatement = DBManager.getConnection().prepareStatement(query);) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                employees.add(pack(resultSet));
            }
        } catch (SQLException e) {
            System.out.println("Error getting employees: " + e.getMessage());
        }
        return employees;
    }

    public static void updateEmployees(ArrayList<Employee> employees) {
        String query = "UPDATE Employee SET branch_id = ?, name = ?, address = ?, phone = ?, username = ?, email = ?, salary = ?, type = ? WHERE employee_id = ?";
        try (PreparedStatement preparedStatement = DBManager.getConnection().prepareStatement(query);) {
            for (Employee employee : employees) {
                preparedStatement.setInt(1, employee.getBranchId());
                preparedStatement.setString(2, employee.getName());
                preparedStatement.setString(3, employee.getAddress());
                preparedStatement.setString(4, employee.getPhone());
                preparedStatement.setString(5, employee.getUsername());
                preparedStatement.setString(6, employee.getEmail());
                preparedStatement.setInt(7, employee.getSalary());
                preparedStatement.setString(8, String.valueOf(employee.getType()));
                preparedStatement.setInt(9, employee.getEmployeeId());
                preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error updating employees: " + e.getMessage());
>>>>>>> be792e2373d4fc62f15e54633d6463c5239022c6
        }
    }
}
