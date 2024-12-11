package Services.utils;

import java.sql.*;

public class StatsManager {
    public static double calculateTotalSales() {
        String query = """
                SELECT SUM(ps.units_sold * p.selling_price) AS total_sales
                FROM ProductSale ps
                JOIN Product p ON ps.product_id = p.product_id;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_sales") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    public static double calculateTotalSales(Date start, Date end) {
        String query = """
                SELECT SUM(ps.units_sold * p.selling_price) AS total_sales
                FROM ProductSale ps
                JOIN Product p ON ps.product_id = p.product_id
                WHERE ps.done_at BETWEEN ? AND ?;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setDate(1, start);
            ps.setDate(2, end);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_sales") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    public static double calculateTotalSales(int branch_id) {
        String query = """
                SELECT SUM(ps.units_sold * p.selling_price) AS total_sales
                FROM ProductSale ps
                JOIN Product p ON ps.product_id = p.product_id
                WHERE ps.branch_id = ?;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branch_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_sales") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    public static double calculateTotalSales(int branch_id, Date start, Date end) {
        String query = """
                SELECT SUM(ps.units_sold * p.selling_price) AS total_sales
                FROM ProductSale ps
                JOIN Product p ON ps.product_id = p.product_id
                WHERE ps.branch_id = ? AND ps.done_at BETWEEN ? AND ?;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branch_id);
            ps.setDate(2, start);
            ps.setDate(3, end);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_sales") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    private static double calculateSoldCosts() {
        String query = """
                SELECT SUM(ps.units_sold * p.cost_price) AS total_costs
                FROM ProductSale ps
                JOIN Product p ON ps.product_id = p.product_id;
                """;

        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_costs") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    private static double calculateSoldCosts(Date start, Date end) {
        String query = """
                SELECT SUM(ps.units_sold * p.cost_price) AS total_costs
                FROM ProductSale ps
                JOIN Product p ON ps.product_id = p.product_id
                WHERE ps.done_at BETWEEN ? AND ?;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setDate(1, start);
            ps.setDate(2, end);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_costs") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    private static double calculateSoldCosts(int branch_id) {
        String query = """
                SELECT SUM(ps.units_sold * p.cost_price) AS total_costs
                FROM ProductSale ps
                JOIN Product p ON ps.product_id = p.product_id
                WHERE ps.branch_id = ?;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branch_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_costs") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    private static double calculateSoldCosts(int branch_id, Date start, Date end) {
        String query = """
                SELECT SUM(ps.units_sold * p.cost_price) AS total_costs
                FROM ProductSale ps
                JOIN Product p ON ps.product_id = p.product_id
                WHERE ps.branch_id = ? AND ps.done_at BETWEEN ? AND ?;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branch_id);
            ps.setDate(2, start);
            ps.setDate(3, end);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_costs") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    private static double calculateInventoryCosts() {
        String query = """
                SELECT SUM(pi.stocked_units * p.cost_price) AS total_costs
                FROM ProductInventory pi
                JOIN Product p ON p.product_id = pi.product_id;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_costs") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    private static double calculateInventoryCosts(int branch_id) {
        String query = """
                SELECT SUM(pi.stocked_units * p.cost_price) AS total_costs
                FROM ProductInventory pi
                JOIN Product p ON p.product_id = pi.product_id
                WHERE pi.branch_id = ?;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branch_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getDouble("total_costs") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    public static int calculateSalaries() {
        String query = """
                SELECT SUM(salary) AS total_salaries
                FROM Employee;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("total_salaries") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    public static int calculateSalaries(int branch_id) {
        String query = """
                SELECT SUM(salary) AS total_salaries
                FROM Employee
                WHERE branch_id = ?;
                """;
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branch_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("total_salaries") : 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    public static double calculateTotalCosts() {
        return calculateSoldCosts() + calculateInventoryCosts() + calculateSalaries();
    }

    public static double calculateTotalCosts(int branch_id) {
        return calculateSoldCosts(branch_id) + calculateInventoryCosts(branch_id) + calculateSalaries();
    }

    public static double calculateTotalCosts(int branch_id, Date start, Date end) {
        return calculateSoldCosts(branch_id, start, end) + calculateInventoryCosts(branch_id) + calculateSalaries(branch_id);
    }

    public static double calculateTotalCosts(Date start, Date end) {
        return calculateSoldCosts(start, end) + calculateInventoryCosts() + calculateSalaries();
    }

    public static double calculateTotalProfit() {
        return calculateTotalSales() - calculateTotalCosts();
    }

    public static double calculateTotalProfit(Date start, Date end) {
        return calculateTotalSales(start, end) - calculateTotalCosts(start, end);
    }

    public static double calculateTotalProfit(int branch_id) {
        return calculateTotalSales(branch_id) - calculateTotalCosts(branch_id);
    }

    public static double calculateTotalProfit(int branch_id, Date start, Date end) {
        return calculateTotalSales(branch_id, start, end) - calculateTotalCosts(branch_id, start, end);
    }

    public static void main(String[] args) {
        System.out.println(calculateSoldCosts());
        System.out.println(calculateTotalCosts());
        System.out.println(calculateSalaries());
        System.out.println(calculateTotalSales());
        System.out.println(calculateTotalProfit());
        System.out.println(calculateTotalProfit(DateTimeManager.getDateFromString("2021-01-01"), DateTimeManager.getCurrentDate()));
    }
}
