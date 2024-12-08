package Views;

import Common.Constants;
import Models.Employee;
import Models.Product;
import Services.EmployeeManager;
import Services.ProductManager;
import Views.components.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CashierDashboard extends MainFrame {

    public CashierDashboard() {
        MainPanel cash_main_panel = new MainPanel();
        cash_main_panel.addSideMenuOption("HISAAB KITAAB - Dashboard", new CashierDashboardPanel());
        this.setPanel(cash_main_panel);
        cash_main_panel.setFirstPanel();

    }

    public static void main(String[] args) {
        new CashierDashboard();
    }
}

class CashierDashboardPanel extends JPanel {
    // GUI components
    AutoCompleteComboBox<String> cb_search_by_id;
    AutoCompleteComboBox<String> cb_search_by_name;
    RoundedComboBox<String> cb_search_by_category;
    RoundedSpinner spn_quantity;
    RoundedTextField unit_price;
    CustomJTable tbl_items_added;
    RoundedButton btn_add_item, btn_clear_all, btn_checkout;

    // Labels for right
    JLabel lbl_id, lbl_name, lbl_category, lbl_quantity, lbl_unit_price, lbl_items_added, lbl_total_session_sales;
    JLabel lbl_bill_summary_heading, lbl_subtotal_heading, lbl_tax_heading, lbl_total_heading;
    JLabel lbl_subtotal, lbl_tax, lbl_total;

    // Layout elements
    JSplitPane split_pane;
    JPanel pnl_left, pnl_right;
    JPanel pnl_left_top, pnl_left_bottom, pnl_buttons_lower;
    CustomJScrollPane scroll_pane;

    // Other data members
    String[] table_headers = new String[]{"ID", "Name", "Category", "Quantity", "Unit Price", "Total", "Remove"};
    Object[][] table_data = new Object[][]{};
    Font font = new Font("Arial", Font.PLAIN, 18);
    String[] all_categories;
    float total_session_sales;
    ArrayList<Product> allProducts;
    ArrayList<String> product_ids;
    ArrayList<String> product_names;
    Employee current_cashier;

    // Constructor
    public CashierDashboardPanel() {
        // TODO: Make employee a param of the constructor and set it to current_cashier
        current_cashier = EmployeeManager.getEmployee(3);
        if(current_cashier.getType() != 'c' && current_cashier.getType() != 'C'){
            JOptionPane.showMessageDialog(this, "Only cashiers are allowed to access this dashboard");
            System.out.println(current_cashier.getName() + "  " + current_cashier.getType());
            return;
        }
        all_categories = ProductManager.getAllCategories();
        total_session_sales = 0;//should be incremented on every checkout
        allProducts = ProductManager.getProducts();
        product_ids = new ArrayList<>();
        product_names = new ArrayList<>();
        if(allProducts!=null){
            System.out.println("All products: " + allProducts.size());
            int i =0;
            for (Product product : allProducts) {
                if(product!=null) {
                    product_ids.add(product.getProductIdStr());
                    product_names.add(product.getName());
                }
            }
        }
        this.init();
        this.setVisible(true);
    }

    private void init() {
        setLayout(new BorderLayout());
        split_pane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split_pane.setDividerLocation(0.8);
        split_pane.setEnabled(false);

        pnl_left = new JPanel(new BorderLayout());
        pnl_right = new JPanel();

        setupLeftPanel();
        setupRightPanel();

        split_pane.setLeftComponent(pnl_left);
        split_pane.setRightComponent(pnl_right);

        // Reduced the width of the right panel
        //divider location should be screen width minus 200
        int screen_width = Toolkit.getDefaultToolkit().getScreenSize().width;
        split_pane.setDividerLocation(screen_width - 230); // Adjusted to make the right panel narrower
        split_pane.setResizeWeight(0.75);

        add(split_pane, BorderLayout.CENTER);
    }

    private void setupLeftPanel() {
        pnl_left_top = new JPanel(new GridLayout(2, 6, 10, 15));
        pnl_left_bottom = new JPanel(new BorderLayout(0,10));
        pnl_buttons_lower = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        // Initialize search fields and labels in top left panel
        lbl_id = new JLabel("Add By Product ID:", JLabel.TRAILING);
        lbl_name = new JLabel("Add By Product Name:", JLabel.TRAILING);
        lbl_category = new JLabel("Filter By Category:", JLabel.TRAILING);
        lbl_quantity = new JLabel("Set Quantity:", JLabel.TRAILING);
        lbl_unit_price = new JLabel("Current Unit Price:", JLabel.TRAILING);
        // setting fonts of labels
        lbl_name.setFont(font);
        lbl_category.setFont(font);
        lbl_id.setFont(font);
        lbl_quantity.setFont(font);
        lbl_unit_price.setFont(font);
        // convert product ids array list to string[]
        cb_search_by_id = new AutoCompleteComboBox<>(product_ids.toArray(new String[0]));
        cb_search_by_id.setPreferredSize(new Dimension(300, 40));
        cb_search_by_name = new AutoCompleteComboBox<>(product_names.toArray(new String[0]));
        cb_search_by_category = new RoundedComboBox<>(all_categories);
        spn_quantity = new RoundedSpinner();
        spn_quantity.setModel(new SpinnerNumberModel(1,1,null,1));
        unit_price = new RoundedTextField(200, 20);
        unit_price.setBackground(Constants.backgroundColor);
        unit_price.setEnabled(false);

        btn_add_item = new RoundedButton("Add Item");
        btn_add_item.setBackground(Constants.textColor);
        btn_add_item.setVisible(true);

        pnl_left_top.add(lbl_id);
        pnl_left_top.add(cb_search_by_id);
        pnl_left_top.add(lbl_name);
        pnl_left_top.add(cb_search_by_name);
        pnl_left_top.add(lbl_category);
        pnl_left_top.add(cb_search_by_category);
        pnl_left_top.add(lbl_quantity);
        pnl_left_top.add(spn_quantity);
        pnl_left_top.add(lbl_unit_price);
        pnl_left_top.add(unit_price);
        pnl_left_top.add(new JLabel()); // Placeholder
        pnl_left_top.add(btn_add_item);

        pnl_left_top.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 40));

        // Initialize table
        tbl_items_added = new CustomJTable(table_data, table_headers);
        scroll_pane = new CustomJScrollPane(tbl_items_added);
        lbl_items_added = new JLabel("Items Added:");
        lbl_items_added.setFont(new Font("Arial", Font.BOLD, 22));
        pnl_left_bottom.add(lbl_items_added, BorderLayout.NORTH);
        pnl_left_bottom.add(scroll_pane, BorderLayout.CENTER);
        pnl_left_bottom.setBorder(BorderFactory.createEmptyBorder(30, 40, 0, 40));

        pnl_left.add(pnl_left_top, BorderLayout.NORTH);
        pnl_left.add(pnl_left_bottom, BorderLayout.CENTER);

        setUpSearchListeners();
    }

    public void setUpSearchListeners() {
        // on clicking or selecting any item in the cb_id, cb_name or cb_category, the other two should be updated
        // one id or name should give only one product and fixed category and price
        // one category should give all products in that category and fixed price would not be affected

        cb_search_by_id.addActionListener(e -> {// searching by ID listener
            String id = (String) cb_search_by_id.getSelectedItem();
            Product product = allProducts.stream().filter(p -> p.getProductIdStr().equals(id)).findFirst().orElse(null);
            if (product != null) {
                cb_search_by_name.setSelectedItem(product.getName());
                cb_search_by_category.setSelectedItem(product.getCategory());
                unit_price.setText(String.valueOf(product.getSellingPrice()));
                //int product_quantity = product.getQuantity();
                int product_quantity = 100;
                spn_quantity.setModel(new SpinnerNumberModel(1, 1, product_quantity, 1));
            }
        });

        cb_search_by_name.addActionListener(e -> {
            String name = (String) cb_search_by_name.getSelectedItem();
            Product product = allProducts.stream().filter(p -> p.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
            if (product != null) {
                cb_search_by_id.setSelectedItem(product.getProductIdStr());
                cb_search_by_category.setSelectedItem(product.getCategory());
                unit_price.setText(String.valueOf(product.getSellingPrice()));
            }
        });

        cb_search_by_category.addActionListener(e -> {
            String category = (String) cb_search_by_category.getSelectedItem();
            //ArrayList<Product> products = ProductManager.getProductsByCategory(category);
            ArrayList<Product> products = allProducts;
            if (products != null) {
                product_ids.clear();
                product_names.clear();
                for (Product product : products) {
                    product_ids.add(product.getProductIdStr());
                    product_names.add(product.getName());
                }
                cb_search_by_id.setItems(product_ids);
                cb_search_by_name.setItems(product_names);
            }
        });
    }

    private void setupRightPanel() {

        pnl_right.setLayout(new FlowLayout(FlowLayout.LEFT,0,10));
        pnl_right.setBorder(BorderFactory.createEmptyBorder(0,10,10, 10));
        pnl_right.setBackground(Constants.backgroundColor);

        lbl_bill_summary_heading = new JLabel("Bill Summary:", JLabel.LEFT);
        lbl_bill_summary_heading.setFont(new Font("Arial", Font.BOLD, 22));
        lbl_bill_summary_heading.setForeground(Constants.textColor);
        lbl_bill_summary_heading.setHorizontalTextPosition(JLabel.LEFT);

        lbl_subtotal_heading = new JLabel("Subtotal:");
        lbl_tax_heading = new JLabel("Tax:");
        lbl_total_heading = new JLabel("Total:");
        lbl_subtotal_heading.setFont(font);
        lbl_tax_heading.setFont(font);
        lbl_total_heading.setFont(font);
        lbl_subtotal_heading.setForeground(Constants.textColor);
        lbl_tax_heading.setForeground(Constants.textColor);
        lbl_total_heading.setForeground(Constants.textColor);

        lbl_subtotal = new JLabel(" 0.00/-");
        lbl_tax = new JLabel("+0.00/-");
        lbl_total = new JLabel(" 0.00/-");
        lbl_subtotal.setFont(font);
        lbl_tax.setFont(font);
        lbl_total.setFont(font);
        lbl_subtotal.setForeground(Constants.textColor);
        lbl_tax.setForeground(Color.red);
        lbl_total.setForeground(Constants.textColor);

        JPanel pnl_right_bill_info = new JPanel(new GridLayout(3, 2, 25, 5));
        pnl_right_bill_info.setBackground(Constants.backgroundColor);
        pnl_right_bill_info.add(lbl_subtotal_heading);
        pnl_right_bill_info.add(lbl_subtotal);
        pnl_right_bill_info.add(lbl_tax_heading);
        pnl_right_bill_info.add(lbl_tax);
        pnl_right_bill_info.add(lbl_total_heading);
        pnl_right_bill_info.add(lbl_total);


        pnl_right.add(lbl_bill_summary_heading);
        pnl_right.add(Box.createRigidArea(new Dimension(0, 60)));
        pnl_right.add(pnl_right_bill_info);

        // initializing all buttons
        btn_checkout = new RoundedButton("Checkout");
        btn_checkout.setBackground(Color.green);
        btn_checkout.setPreferredSize(new Dimension(200, 45));
        btn_clear_all = new RoundedButton("Clear All");
        btn_clear_all.setBackground(Constants.textColor);
        btn_clear_all.setPreferredSize(new Dimension(200, 30));

        lbl_total_session_sales = new JLabel("", JLabel.LEFT);
        lbl_total_session_sales.setFont(font);
        lbl_total_session_sales.setForeground(Constants.textColor);
        setCurrentCashInCounterLabel();

        // adding buttons to the right panel
        //addDummyLabels(pnl_right, 1);
        pnl_right.add(Box.createRigidArea(new Dimension(0, 60)));
        pnl_right.add(lbl_total_session_sales);
        addDummyLabels(pnl_right, 9);
        //pnl_right.add(Box.createRigidArea(new Dimension(0, 220)));

        pnl_right.add(btn_checkout);
        pnl_right.add(btn_clear_all);

        // TODO: Add listeners on buttons
        btn_add_item.addActionListener(this::onAddItem);
        btn_clear_all.addActionListener(e -> clearTable());
        btn_checkout.addActionListener(this::onCheckout);


    }

    private void addDummyLabels(JPanel pnlRight, int i) {
        for (int j = 0; j < i; j++) {
            JLabel new_lbl = new JLabel("uuufefeeeu nion");
            new_lbl.setFont(font);
            new_lbl.setForeground(Constants.backgroundColor);
            //new_lbl.setVisible(false);
            pnlRight.add(new_lbl);
        }
    }

    private void setCurrentCashInCounterLabel() {
        lbl_total_session_sales.setText("In Counter: Rs.%.2f".formatted(total_session_sales));
    }

    private void onAddItem(ActionEvent e) {

        String id = (String) cb_search_by_id.getSelectedItem();
        Product new_product = null;

        if(new_product == null){
            JOptionPane.showMessageDialog(this, "Invalid product ID entered");
            return;
        }
        String name = new_product.getName();
        String category = new_product.getCategory();
        double price = new_product.getSellingPrice();
        int quantity = (int) spn_quantity.getValue();

        // validate if input is correct
        // TODO: put price upper cap to avaiable product stock
        if(quantity<=0){// wrong quantity entered
            JOptionPane.showMessageDialog(this, "Invalid quantity requested");
            return;
        }

        double total = quantity * price;

        // Add to table
        DefaultTableModel model = (DefaultTableModel) tbl_items_added.getModel();
        model.addRow(new Object[]{id, name, category, quantity, price, total, "Remove"});

        // Update totals
        updateBillSummary();
    }

    private void clearTable() {
        DefaultTableModel model = (DefaultTableModel) tbl_items_added.getModel();
        model.setRowCount(0);
        updateBillSummary();
    }

    private void onCheckout(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Checkout complete!");
    }

    private void updateBillSummary() {
        double subtotal = 0;
        for (int i = 0; i < tbl_items_added.getRowCount(); i++) {
            subtotal += (double) tbl_items_added.getValueAt(i, 5);
        }

        double tax = subtotal * Constants.tax_rate; // Example tax rate of 10%
        double total = subtotal + tax;

        lbl_subtotal.setText(String.format(" %.2f/-", subtotal));
        lbl_tax.setText(String.format("+%.2f/-", tax));
        lbl_total.setText(String.format(" %.2f/-", total));
    }

    public void setIdsCB(ArrayList<String> ids) {
        cb_search_by_id.setItems(ids);
    }

    public void setNamesCB(ArrayList<String> names) {
        cb_search_by_name.setItems(names);
    }
}
