package Views.components;

import Common.Constants;
import Models.Branch;
import Services.BranchManager;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class ReportsPanel extends JPanel {
    ArrayList<String> intervals;
    RoundedComboBox<String> cb_interval;
    RoundedComboBox<Integer> cb_branch_ids;
    RoundedSpinner spn_start, spn_end;
    RoundedButton btn_generate_report;
    JLabel lbl_interval, lbl_start_date, lbl_end_date, lbl_branch_id;
    Font font = new Font("Arial", Font.BOLD, 20);
    JPanel pnl_top;
    JPanel pnl_bottom;

    JTable tbl_reportsView;
    DefaultTableModel tbl_model;

    ArrayList<Integer> branch_ids;

    // Labels for the data
    JLabel lbl_total_sales_value, lbl_total_costs_value, lbl_total_profit_value;
    JLabel lbl_sold_costs_value, lbl_inventory_costs_value, lbl_salary_costs_value;

    public ReportsPanel() {
        this.setBackground(Constants.backgroundColor);
        this.setLayout(new BorderLayout(30, 10));
        this.setBorder(BorderFactory.createEmptyBorder(0, 20, 40, 20));

        this.intervals = new ArrayList<>();
        intervals.add("Daily");
        intervals.add("Weekly");
        intervals.add("Monthly");
        intervals.add("Yearly");
        intervals.add("Custom");

        branch_ids = new ArrayList<>();
        ArrayList<Branch> allBranches = BranchManager.getBranches();
        for (Branch branch : allBranches) {
            branch_ids.add(branch.getBranchId());
        }

        pnl_top = new JPanel();
        pnl_top.setLayout(new BoxLayout(pnl_top, BoxLayout.X_AXIS));
        pnl_top.setBackground(Constants.backgroundColor);
        pnl_top.setPreferredSize(new Dimension(0, 100)); // Height of 100px for top panel

        pnl_bottom = new JPanel();
        pnl_bottom.setLayout(new BorderLayout(20, 20));
        pnl_bottom.setBackground(Constants.backgroundColor);

        setUpTopPanel();
        setUpBottomPanel();

        // Add the top panel and bottom panel to the main panel
        this.add(pnl_top, BorderLayout.NORTH);
        this.add(pnl_bottom, BorderLayout.CENTER);

        // Initialize the default selection to 'Daily' and update the date pickers
        cb_interval.setSelectedItem("Daily");
        updateDatePickers("Daily");
    }

    private void setUpTopPanel() {
        // Add the components to pnl_top as before
        lbl_interval = new JLabel("Interval: ");
        lbl_interval.setFont(font);
        lbl_interval.setForeground(Constants.textColor);

        cb_interval = new RoundedComboBox<>(intervals.toArray(new String[0]));

        lbl_branch_id = new JLabel("Branch ID: ");
        lbl_branch_id.setFont(font);
        lbl_branch_id.setForeground(Constants.textColor);

        cb_branch_ids = new RoundedComboBox<>(branch_ids.toArray(new Integer[0]));

        lbl_start_date = new JLabel("Start Date: ");
        lbl_start_date.setFont(font);
        lbl_start_date.setForeground(Constants.textColor);

        spn_start = new RoundedSpinner();
        SpinnerDateModel startModel = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);
        spn_start.setModel(startModel);
        spn_start.setEditor(new JSpinner.DateEditor(spn_start, "dd/MM/yyyy"));

        lbl_end_date = new JLabel("End Date: ");
        lbl_end_date.setFont(font);
        lbl_end_date.setForeground(Constants.textColor);

        spn_end = new RoundedSpinner();
        SpinnerDateModel endModel = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);
        spn_end.setModel(endModel);
        spn_end.setEditor(new JSpinner.DateEditor(spn_end, "dd/MM/yyyy"));

        btn_generate_report = new RoundedButton("Generate ...");

        pnl_top.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10)); // Align to the left

        pnl_top.add(lbl_interval);
        pnl_top.add(cb_interval);
        pnl_top.add(Box.createRigidArea(new Dimension(20, 0)));
        pnl_top.add(lbl_branch_id);
        pnl_top.add(cb_branch_ids);
        pnl_top.add(Box.createRigidArea(new Dimension(20, 0)));
        pnl_top.add(lbl_start_date);
        pnl_top.add(spn_start);
        pnl_top.add(Box.createRigidArea(new Dimension(20, 0)));
        pnl_top.add(lbl_end_date);
        pnl_top.add(spn_end);

        // Add a glue component to push the button to the extreme right
        pnl_top.add(Box.createHorizontalGlue()); // This will push the button to the right

        pnl_top.add(btn_generate_report);

        spn_start.setEnabled(false);
        spn_end.setEnabled(false);
        spn_start.setVisible(false);
        spn_end.setVisible(false);
        lbl_start_date.setVisible(false);
        lbl_end_date.setVisible(false);

        // Add a listener for interval change
        cb_interval.addActionListener(e -> {
            String selectedInterval = (String) cb_interval.getSelectedItem();
            if(selectedInterval.equals("Custom")) {
                spn_start.setEnabled(true);
                spn_end.setEnabled(true);
                spn_start.setVisible(true);
                spn_end.setVisible(true);
            } else {
                spn_start.setEnabled(false);
                spn_end.setEnabled(false);
                spn_start.setVisible(false);
                spn_end.setVisible(false);
                lbl_start_date.setVisible(false);
                lbl_end_date.setVisible(false);
            }
            updateDatePickers(selectedInterval);
        });
    }

    private void setUpBottomPanel() {
        pnl_bottom.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Left Panel - Data Display
        JPanel pnl_left = new JPanel();
        pnl_left.setLayout(new GridLayout(6, 1, 10, 10));
        pnl_left.setBackground(Constants.backgroundColor);

        lbl_total_sales_value = new JLabel("Total Sales: $0");
        lbl_total_sales_value.setFont(font);
        lbl_total_sales_value.setForeground(Constants.textColor);

        lbl_total_costs_value = new JLabel("Total Costs: $0");
        lbl_total_costs_value.setFont(font);
        lbl_total_costs_value.setForeground(Constants.textColor);

        lbl_total_profit_value = new JLabel("Total Profit: $0");
        lbl_total_profit_value.setFont(font);
        lbl_total_profit_value.setForeground(Constants.textColor);

        lbl_sold_costs_value = new JLabel("Sold Costs: $0");
        lbl_sold_costs_value.setFont(font);
        lbl_sold_costs_value.setForeground(Constants.textColor);

        lbl_inventory_costs_value = new JLabel("Inventory Costs: $0");
        lbl_inventory_costs_value.setFont(font);
        lbl_inventory_costs_value.setForeground(Constants.textColor);

        lbl_salary_costs_value = new JLabel("Salary Costs: $0");
        lbl_salary_costs_value.setFont(font);
        lbl_salary_costs_value.setForeground(Constants.textColor);

        pnl_left.add(lbl_total_sales_value);
        pnl_left.add(lbl_total_costs_value);
        pnl_left.add(lbl_total_profit_value);
        pnl_left.add(lbl_sold_costs_value);
        pnl_left.add(lbl_inventory_costs_value);
        pnl_left.add(lbl_salary_costs_value);

        // Right Panel - Pie Chart
        JPanel pnl_right = new JPanel();
        pnl_right.setLayout(new BorderLayout());
        pnl_right.setBackground(Constants.backgroundColor);

        // Initially, empty space for the pie chart
        JPanel emptyPanel = new JPanel();
        pnl_right.add(emptyPanel, BorderLayout.CENTER);

        pnl_bottom.add(pnl_left, BorderLayout.WEST);
        pnl_bottom.add(pnl_right, BorderLayout.EAST);

        btn_generate_report.addActionListener(e -> generateReport(pnl_right));
    }

    private void updateDatePickers(String interval) {
        Date currentDate = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(currentDate);

        // Reset the spinner visibility and set dates based on selected interval
        spn_start.setEnabled(true);
        spn_end.setEnabled(true);

        switch (interval) {
            case "Daily":
                spn_start.setValue(currentDate);
                spn_end.setValue(currentDate);
                break;

            case "Weekly":
                cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek()); // Set to first day of the week
                spn_start.setValue(cal.getTime());
                spn_end.setValue(currentDate);
                break;

            case "Yearly":
                cal.set(Calendar.MONTH, Calendar.JANUARY);
                cal.set(Calendar.DAY_OF_MONTH, 1);
                spn_start.setValue(cal.getTime());
                spn_end.setValue(currentDate);
                break;

            case "Custom":
                spn_start.setEnabled(true);
                spn_end.setEnabled(true);
                break;
        }
    }

    private void generateReport(JPanel pnl_right) {
        try {
            String interval = (String) cb_interval.getSelectedItem();
            Integer branchId = (Integer) cb_branch_ids.getSelectedItem();
            Date startDate = (Date) spn_start.getValue();
            Date endDate = (Date) spn_end.getValue();

            // Check if end date is before start date
            if (endDate.before(startDate)) {
                JOptionPane.showMessageDialog(this, "End Date cannot be before Start Date.",
                        "Invalid Date Range", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Sample data
            double totalSales = 800;
            double soldCosts = 250;
            double inventoryCosts = 100;
            double salaryCosts = 50;
            double totalCosts = soldCosts + inventoryCosts + salaryCosts;
            double totalProfit = totalSales - totalCosts;

            // Update text values
            lbl_total_sales_value.setText("Total Sales: $" + totalSales);
            lbl_total_costs_value.setText("Total Costs: $" + totalCosts);
            lbl_total_profit_value.setText("Total Profit: $" + totalProfit);
            lbl_sold_costs_value.setText("Sold Costs: $" + soldCosts);
            lbl_inventory_costs_value.setText("Inventory Costs: $" + inventoryCosts);
            lbl_salary_costs_value.setText("Salary Costs: $" + salaryCosts);

            // Create the pie chart dataset
            DefaultPieDataset dataset = new DefaultPieDataset();
            dataset.setValue("Sold Costs", soldCosts);
            dataset.setValue("Inventory Costs", inventoryCosts);
            dataset.setValue("Salary Costs", salaryCosts);
            dataset.setValue("Total Profit", totalProfit);

            // Create the pie chart
            JFreeChart pieChart = ChartFactory.createPieChart(
                    "Cost and Profit Breakdown", // Title
                    dataset,                     // Dataset
                    true,                         // Legend
                    true,                         // Tooltips
                    false                         // URLs
            );

            // Customize the pie chart
            PiePlot plot = (PiePlot) pieChart.getPlot();

            // Set the slice colors
            plot.setSectionPaint("Sold Costs", new Color(255, 99, 71)); // Tomato Red
            plot.setSectionPaint("Inventory Costs", new Color(255, 69, 0)); // Red-Orange
            plot.setSectionPaint("Salary Costs", new Color(205, 92, 92)); // Indian Red
            plot.setSectionPaint("Total Profit", new Color(34, 139, 34)); // Forest Green

            // Set the background color of the pie chart
            plot.setBackgroundPaint(Constants.backgroundColor); // Light gray background

            plot.setLabelPaint(Constants.backgroundColor);
            plot.setLabelBackgroundPaint(Constants.textColor);
            plot.setLabelLinkPaint(Constants.textColor);

            // Create and display the pie chart panel
            ChartPanel chartPanel = new ChartPanel(pieChart);
            //chartPanel.setPreferredSize(new Dimension(600, 350));
            pnl_right.removeAll(); // Remove any existing components
            pnl_right.add(chartPanel, BorderLayout.CENTER);
            pnl_right.revalidate();
            pnl_right.repaint();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error generating report: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        MainFrame frame = new MainFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1500, 600);
        frame.add(new ReportsPanel());
        frame.setVisible(true);
    }
}
