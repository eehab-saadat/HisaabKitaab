package Views.components;

import Common.Constants;
import Models.Branch;
import Services.BranchManager;
import Services.utils.StatsManager;
import com.toedter.calendar.JDateChooser;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class ReportsPanel extends JPanel {
    ArrayList<String> intervals;
    RoundedComboBox<String> cb_interval;
    RoundedComboBox<Integer> cb_branch_ids;
    CustomJDateChooser dc_start, dc_end;
    RoundedButton btn_generate_report, btn_download_report;
    JLabel lbl_interval, lbl_start_date, lbl_end_date, lbl_branch_id;
    Font font = new Font("Arial", Font.BOLD, 20);
    JPanel pnl_top;
    JPanel pnl_bottom;

    JLabel lbl_total_sales_value, lbl_total_costs_value, lbl_total_profit_value;
    JLabel lbl_sold_costs_value, lbl_inventory_costs_value, lbl_salary_costs_value;

    ArrayList<Integer> branch_ids;

    double totalSales, totalCosts, totalProfit, soldCosts, inventoryCosts, salaryCosts;

    JFreeChart pieChart;

    boolean isGenerated;

    public ReportsPanel(Frame owner) {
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
        pnl_top.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        pnl_top.setBackground(Constants.backgroundColor);

        pnl_bottom = new JPanel();
        pnl_bottom.setLayout(new BorderLayout(20, 20));
        pnl_bottom.setBackground(Constants.backgroundColor);

        setUpTopPanel();
        setUpBottomPanel(owner);

        this.add(pnl_top, BorderLayout.NORTH);
        this.add(pnl_bottom, BorderLayout.CENTER);

        cb_interval.setSelectedItem("Daily");
        updateDatePickers("Daily");
    }

    private void setUpTopPanel() {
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

        dc_start = new CustomJDateChooser();
        dc_start.setDateFormatString("dd/MM/yyyy");

        lbl_end_date = new JLabel("End Date: ");
        lbl_end_date.setForeground(Constants.textColor);

        dc_end = new CustomJDateChooser();
        dc_end.setDateFormatString("dd/MM/yyyy");

        pnl_top.add(lbl_interval);
        pnl_top.add(cb_interval);
        pnl_top.add(lbl_branch_id);
        pnl_top.add(cb_branch_ids);
        pnl_top.add(lbl_start_date);
        pnl_top.add(dc_start);
        pnl_top.add(lbl_end_date);
        pnl_top.add(dc_end);

        cb_interval.addActionListener(e -> {
            String selectedInterval = (String) cb_interval.getSelectedItem();
            boolean isCustom = selectedInterval.equals("Custom");
            dc_start.setVisible(isCustom);
            dc_end.setVisible(isCustom);
            lbl_start_date.setVisible(isCustom);
            lbl_end_date.setVisible(isCustom);
            updateDatePickers(selectedInterval);
        });

        dc_start.setVisible(false);
        dc_end.setVisible(false);
        lbl_start_date.setVisible(false);
        lbl_end_date.setVisible(false);
    }

    private void setUpBottomPanel(Frame owner) {
        pnl_bottom.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JPanel pnl_left = new JPanel();
        pnl_left.setLayout(new GridLayout(6, 1, 10, 10));
        pnl_left.setBackground(Constants.backgroundColor);

        lbl_total_sales_value = new JLabel("Total Sales: $0");
        lbl_total_costs_value = new JLabel("Total Costs: $0");
        lbl_total_profit_value = new JLabel("Total Profit: $0");
        lbl_sold_costs_value = new JLabel("Sold Costs: $0");
        lbl_inventory_costs_value = new JLabel("Inventory Costs: $0");
        lbl_salary_costs_value = new JLabel("Salary Costs: $0");

        for (JLabel label : new JLabel[]{lbl_total_sales_value, lbl_total_costs_value, lbl_total_profit_value, lbl_sold_costs_value, lbl_inventory_costs_value, lbl_salary_costs_value}) {
            label.setFont(font);
            label.setForeground(Constants.textColor);
            pnl_left.add(label);
        }

        JPanel pnl_right = new JPanel(new BorderLayout());
        pnl_right.setBackground(Constants.backgroundColor);
        pnl_right.add(new JPanel(), BorderLayout.CENTER);

        pnl_bottom.add(pnl_left, BorderLayout.WEST);
        pnl_bottom.add(pnl_right, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setBackground(Constants.backgroundColor);

        btn_generate_report = new RoundedButton("Generate");
        btn_generate_report.addActionListener(e -> generateReport(owner, pnl_right));

        btn_download_report = new RoundedButton("Download");
        btn_download_report.addActionListener(e->downloadReport());

        buttonPanel.add(btn_download_report);
        buttonPanel.add(btn_generate_report);

        this.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void updateDatePickers(String interval) {
        Calendar cal = Calendar.getInstance();
        Date currentDate = new Date();
        cal.setTime(currentDate);

        switch (interval) {
            case "Daily":
                dc_start.setDate(currentDate);
                dc_end.setDate(currentDate);
                break;
            case "Weekly":
                cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
                dc_start.setDate(cal.getTime());
                dc_end.setDate(currentDate);
                break;
            case "Yearly":
                cal.set(Calendar.MONTH, Calendar.JANUARY);
                cal.set(Calendar.DAY_OF_MONTH, 1);
                dc_start.setDate(cal.getTime());
                dc_end.setDate(currentDate);
                break;
        }
    }

    private void downloadReport(){

        if(!isGenerated){
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this)  , "Please generate the report first.", "OK", true);
            return;
        }

        try {
            // File paths
            String chartPath = "pie_chart.png";
            String reportPath = "report.pdf";

            ChartUtils.saveChartAsPNG(new File(chartPath), pieChart, 800, 600);

            // Create a new PDF document
            PDDocument document = new PDDocument();
            PDPage page = new PDPage();
            document.addPage(page);

            // Start writing content to the PDF
            PDPageContentStream contentStream = new PDPageContentStream(document, page, AppendMode.APPEND, true, true);

            // Add centered heading
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 24);
            contentStream.newLineAtOffset(250, 750); // Centered at 250
            contentStream.showText("Sales Report");
            contentStream.endText();

            // Add total summary
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA, 12);
            contentStream.newLineAtOffset(50, 720);
            contentStream.showText("Total Sales: $" + totalSales);
            contentStream.newLineAtOffset(0, -15);
            contentStream.showText("Total Profit: $" + totalProfit);
            contentStream.newLineAtOffset(0, -15);
            contentStream.showText("Total Costs: $" + totalCosts);
            contentStream.newLineAtOffset(0, -15);
            contentStream.showText("Breakdown:");
            contentStream.newLineAtOffset(15, -15); // Indent for bullets
            contentStream.showText("• Sold Costs: $" + soldCosts);
            contentStream.newLineAtOffset(0, -15);
            contentStream.showText("• Inventory Costs: $" + inventoryCosts);
            contentStream.newLineAtOffset(0, -15);
            contentStream.showText("• Salary Costs: $" + salaryCosts);
            contentStream.endText();

            // Add the chart image to the PDF
            BufferedImage chartImage = ImageIO.read(new File(chartPath));
            PDImageXObject pdImage = PDImageXObject.createFromFile(chartPath, document);

            // Get page dimensions
            float pageWidth = page.getMediaBox().getWidth();
            float pageHeight = page.getMediaBox().getHeight();

// Get scaled image dimensions
            int imageWidth = chartImage.getWidth();
            int imageHeight = chartImage.getHeight();
            float scaleFactor = 0.5f; // Adjust to scale the image if needed
            float scaledWidth = imageWidth * scaleFactor;
            float scaledHeight = imageHeight * scaleFactor;

// Calculate centered position
            float xPosition = (pageWidth - scaledWidth) / 2;
            float yPosition = (pageHeight - scaledHeight) / 2;

// Draw the image at the centered position
            contentStream.drawImage(pdImage, xPosition, yPosition, scaledWidth, scaledHeight);

            contentStream.close();

            // Save and close the PDF
            document.save(reportPath);
            document.close();

            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Report downloaded successfully.", "OK", false);
        } catch (Exception e) {
            e.printStackTrace();
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Error downloading report.", "OK", true);
        }
    }

    private void generateReport(Frame owner, JPanel pnl_right) {

        Date startDate = dc_start.getDate();
        Date endDate = dc_end.getDate();

        if (startDate == null || endDate == null || endDate.before(startDate)) {
            CustomPopup.showPopup(owner, "Invalid date selection!", "OK", true);
            return;
        }

        int branch_id = (int) cb_branch_ids.getSelectedItem();

        // Convert data from util to sql Date

        totalSales = StatsManager.calculateTotalSales(branch_id, new java.sql.Date(startDate.getTime()), new java.sql.Date(endDate.getTime()));
        soldCosts = StatsManager.calculateSoldCosts(branch_id, new java.sql.Date(startDate.getTime()), new java.sql.Date(endDate.getTime()));
        inventoryCosts = StatsManager.calculateInventoryCosts(branch_id);
        //inventoryCosts = 0;
        salaryCosts = StatsManager.calculateSalaries(branch_id);
        //salaryCosts = 0;
        totalCosts = StatsManager.calculateTotalCosts(branch_id, new java.sql.Date(startDate.getTime()), new java.sql.Date(endDate.getTime()));
        totalProfit = StatsManager.calculateTotalProfit(branch_id, new java.sql.Date(startDate.getTime()), new java.sql.Date(endDate.getTime()));

        lbl_total_sales_value.setText("Total Sales: $" + totalSales);
        lbl_total_costs_value.setText("Total Costs: $" + totalCosts);
        lbl_total_profit_value.setText("Total Profit: $" + totalProfit);
        lbl_sold_costs_value.setText("Sold Costs: $" + soldCosts);
        lbl_inventory_costs_value.setText("Inventory Costs: $" + inventoryCosts);
        lbl_salary_costs_value.setText("Salary Costs: $" + salaryCosts);

        DefaultPieDataset dataset = new DefaultPieDataset();
        dataset.setValue("Sold Costs", soldCosts);
        dataset.setValue("Inventory Costs", inventoryCosts);
        dataset.setValue("Salary Costs", salaryCosts);
        dataset.setValue("Total Profit", totalProfit);

        pieChart = ChartFactory.createPieChart(
                "Cost and Profit Breakdown", dataset, true, true, false);
        PiePlot plot = (PiePlot) pieChart.getPlot();

        plot.setSectionPaint("Sold Costs", new Color(255, 99, 71)); // Tomato Red
        plot.setSectionPaint("Inventory Costs", new Color(255, 69, 0)); // Red-Orange
        plot.setSectionPaint("Salary Costs", new Color(205, 92, 92)); // Indian Red
        plot.setSectionPaint("Total Profit", new Color(34, 139, 34)); // Forest Green
        plot.setBackgroundPaint(Constants.backgroundColor); // Light gray background
        plot.setLabelLinkPaint(Constants.textColor);

        isGenerated = true;

        pnl_right.removeAll();
        pnl_right.add(new ChartPanel(pieChart), BorderLayout.CENTER);
        pnl_right.revalidate();
        pnl_right.repaint();
    }
}
