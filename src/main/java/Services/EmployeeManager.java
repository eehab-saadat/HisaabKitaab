package Services;

import Models.Employee;
import Services.utils.DBManager;

import java.sql.*;
import java.util.ArrayList;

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

    public static Employee login(String username, String password, char type) {
        String query = "SELECT * FROM Employee WHERE username = ? AND password = ? AND type = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, String.valueOf(type));
            ResultSet rs = ps.executeQuery();
            try{
                return pack(rs);
            } catch(Exception e){
                return null;
            }
        } catch (SQLException e) {
            System.out.println("SQL EXception");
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

    public static ArrayList<Employee> getEmployees(char t) {
        String query = "SELECT * FROM Employee";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            ArrayList<Employee> employees = new ArrayList<>();
            Employee emp;
            while (rs.next()) {
                emp = pack(rs);
                if(emp.getType()==t){
                    employees.add(emp);
                }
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
            System.out.println("Error updating employees: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
//        ArrayList<Employee> employees = EmployeeManager.getEmployees();
//        for (Employee employee: employees) {
//            System.out.println(employee.toString());
//        }
        Employee employee = EmployeeManager.login("eehab_saadat", "Password_123", 'B');
        if (employee != null) {
            System.out.printf("Employee %s successfully logged in.\n", employee.getName());
        } else {
            System.out.println("Invalid credentials");
        }
    }
}
