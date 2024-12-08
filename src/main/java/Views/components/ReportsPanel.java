//package Views.components;
//
//import Common.Constants;
//import Models.Branch;
//import Services.BillManager;
//import Services.BranchManager;
//import Services.utils.StatsManager;
//
//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.Date;
//
//public class ReportsPanel extends JPanel {
//    ArrayList<String> intervals;
//    RoundedComboBox<String> cb_interval;
//    RoundedComboBox<Integer> cb_branch_ids;
//    RoundedSpinner spn_start, spn_end;
//    RoundedButton btn_generate_report;
//    JLabel lbl_interval, lbl_start_date, lbl_end_date, lbl_branch_id;
//    Font font = new Font("Arial", Font.BOLD, 20);
//    JPanel pnl_top;
//    JPanel pnl_bottom;
//
//    JTable tbl_reportsView;
//    DefaultTableModel tbl_model;
//
//    ArrayList<Integer> branch_ids;
//
//    public ReportsPanel() {
//        this.setBackground(Constants.backgroundColor);
//        this.setLayout(new BorderLayout(30, 10));
//
//        this.intervals = new ArrayList<>();
//        intervals.add("Daily");
//        intervals.add("Weekly");
//        intervals.add("Monthly");
//        intervals.add("Yearly");
//
//        branch_ids = new ArrayList<>();
//        ArrayList<Branch> allBranches = BranchManager.getBranches();
//        for (Branch branch : allBranches) {
//            branch_ids.add(branch.getBranchId());
//        }
//
//        pnl_top = new JPanel();
//        pnl_top.setLayout(new BoxLayout(pnl_top, BoxLayout.X_AXIS));
//        pnl_top.setBackground(Constants.backgroundColor);
//
//        pnl_bottom = new JPanel();
//        pnl_bottom.setLayout(new BorderLayout());
//        pnl_bottom.setBackground(Constants.backgroundColor);
//
//        setUpTopPanel();
//        setUpBottomPanel();
//
//        this.add(pnl_top, BorderLayout.NORTH);
//        this.add(pnl_bottom, BorderLayout.CENTER);
//    }
//
//    private void setUpTopPanel() {
//        lbl_interval = new JLabel("Interval: ");
//        lbl_interval.setFont(font);
//        lbl_interval.setForeground(Constants.textColor);
//
//        cb_interval = new RoundedComboBox<>(intervals.toArray(new String[0]));
//
//        lbl_branch_id = new JLabel("Branch ID: ");
//        lbl_branch_id.setFont(font);
//        lbl_branch_id.setForeground(Constants.textColor);
//
//        cb_branch_ids = new RoundedComboBox<>(branch_ids.toArray(new Integer[0]));
//
//        lbl_start_date = new JLabel("Start Date: ");
//        lbl_start_date.setFont(font);
//        lbl_start_date.setForeground(Constants.textColor);
//
//        spn_start = new RoundedSpinner();
//        spn_start.setModel(new SpinnerDateModel());
//        spn_start.setEditor(new JSpinner.DateEditor(spn_start, "dd/MM/yyyy"));
//
//        lbl_end_date = new JLabel("End Date: ");
//        lbl_end_date.setFont(font);
//        lbl_end_date.setForeground(Constants.textColor);
//
//        spn_end = new RoundedSpinner();
//        spn_end.setModel(new SpinnerDateModel());
//        spn_end.setEditor(new JSpinner.DateEditor(spn_end, "dd/MM/yyyy"));
//
//        btn_generate_report = new RoundedButton("Generate Report");
//
//        pnl_top.add(lbl_interval);
//        pnl_top.add(cb_interval);
//        pnl_top.add(Box.createRigidArea(new Dimension(20, 0)));
//        pnl_top.add(lbl_branch_id);
//        pnl_top.add(cb_branch_ids);
//        pnl_top.add(Box.createRigidArea(new Dimension(20, 0)));
//        pnl_top.add(lbl_start_date);
//        pnl_top.add(spn_start);
//        pnl_top.add(Box.createRigidArea(new Dimension(20, 0)));
//        pnl_top.add(lbl_end_date);
//        pnl_top.add(spn_end);
//        pnl_top.add(Box.createRigidArea(new Dimension(20, 0)));
//        pnl_top.add(btn_generate_report);
//    }
//
//    private void setUpBottomPanel() {
//        pnl_bottom.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
//
//        String[] columns = {"Serial Number", "Total Cost", "Total Sales", "Total Profit"};
//        tbl_model = new DefaultTableModel(columns, 0);
//        tbl_reportsView = new JTable(tbl_model);
//        tbl_reportsView.setFillsViewportHeight(true);
//        tbl_reportsView.setRowHeight(25);
//
//        JScrollPane scrollPane = new JScrollPane(tbl_reportsView);
//        pnl_bottom.add(scrollPane, BorderLayout.CENTER);
//
//        btn_generate_report.addActionListener(e -> generateReport());
//    }
//
//    private void generateReport() {
//        try {
//            String interval = (String) cb_interval.getSelectedItem();
//            Integer branchId = (Integer) cb_branch_ids.getSelectedItem();
//            Date startDate = (Date) spn_start.getValue();
//            Date endDate = (Date) spn_end.getValue();
//
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//            String start = sdf.format(startDate);
//            String end = sdf.format(endDate);
//            // divide the start date and end date into intervals of (interval) and get reports StatsManager.calculateTotalProfit(branchId, start, end);
////            StatsManager.
//
////            ArrayList<Object[]> reportData = StatsManager.getReportData(interval, branchId, start, end);
////            tbl_model.setRowCount(0); // Clear existing data
////            int serialNumber = 1;
////
////            for (Object[] row : reportData) {
////                tbl_model.addRow(new Object[]{serialNumber++, row[0], row[1], row[2]});
////            }
//        } catch (Exception ex) {
//            JOptionPane.showMessageDialog(this, "Error generating report: " + ex.getMessage(),
//                    "Error", JOptionPane.ERROR_MESSAGE);
//        }
//    }
//
//    public static void main(String[] args) {
//        JFrame frame = new JFrame("Reports Panel");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setSize(1200, 600);
//        frame.add(new ReportsPanel());
//        frame.setVisible(true);
//    }
//}
