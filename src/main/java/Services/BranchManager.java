package Services;

import Models.Branch;

import java.sql.*;
import java.util.ArrayList;
import java.util.Objects;
import Services.utils.DBManager;
import Services.utils.FileManager;

public class BranchManager {
    public static Branch pack(ResultSet rs) {
        try {
            return new Branch(
                    rs.getInt("branch_id"),
                    rs.getString("address")
            );
        } catch (SQLException e) {
            return null;
        }
    }

    public static Branch getBranch(int branch_id) {
        String query = "SELECT * FROM Branch WHERE branch_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branch_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? pack(rs) : null;
        } catch (SQLException e) {
            return null;
        }
    }

    public static ArrayList<Branch> getBranches() {
        String query = "SELECT * FROM Branch";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ResultSet rs = ps.executeQuery();
            ArrayList<Branch> branches = new ArrayList<>();
            while (rs.next()) {
                branches.add(pack(rs));
            }
            return branches;
        } catch (SQLException e) {
            return null;
        }
    }

    public static boolean addBranch(String address) {
        if (!DBManager.isConnected()) {
            FileManager.saveBranch(new Branch(0, address));
            return true;
        }
        String query = "INSERT INTO Branch (address) VALUES (?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, address);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean updateBranch(Branch branch) {
        String query = "UPDATE Branch SET address = ? WHERE branch_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, branch.getAddress());
            ps.setInt(2, branch.getBranchId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean updateBranches(ArrayList<Branch> branches) {
        for (Branch branch : branches) {
            if (!updateBranch(branch)) {
                return false;
            }
        }
        return true;
    }

    public static boolean deleteBranch(int branchId) {
        String query = "UPDATE Branch SET is_deleted = TRUE WHERE branch_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, branchId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean deleteBranches(ArrayList<Integer> branchIds) {
        for (Integer branchId : branchIds) {
            if (!deleteBranch(branchId)) {
                return false;
            }
        }
        return true;
    }

    public static boolean addBranch(Branch branch) {
        if (!DBManager.isConnected()) {
            FileManager.saveBranch(branch);
            return true;
        }
        String query = "INSERT INTO Branch (address) VALUES (?)";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setString(1, branch.getAddress());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static int getBranchIdFromCashier(int cashier_id) {
        String query = "SELECT branch_id FROM Employee WHERE employee_id = ?";
        try (PreparedStatement ps = DBManager.prepareStatement(query)) {
            assert ps != null;
            ps.setInt(1, cashier_id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("branch_id") : -1;
        } catch (SQLException e) {
            return -1;
        }
    }
}
