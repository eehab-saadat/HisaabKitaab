package Services;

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
    }

    public static ArrayList<Employee> getEmployees() {
        String query = "SELECT * FROM Employee";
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
        }
    }
}
