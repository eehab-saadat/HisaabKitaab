package Views;

import Common.Constants;
import Models.Bill;
import Models.Employee;
import Models.Product;
import Services.*;
import Views.components.*;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.*;
import java.util.List;

public class CashierDashboard extends MainFrame {
    public CashierDashboard(Employee emp) {
        MainPanel cash_main_panel = new MainPanel(this, emp);
        cash_main_panel.addSideMenuOption("HISAAB KITAAB - Dashboard", new CashierDashboardPanel(emp));
        ArrayList<String> billColumns = new ArrayList<>(Arrays.asList("Bill ID", "Cashier ID", "Total", "Tax", "Grand Total", "Preview"));
        ModelsView billsView = new ModelsView("Bills History", BillManager.getAllBills(emp.getEmployeeId(), "cashier"), billColumns, true, false, emp);
        cash_main_panel.addSideMenuOption("Bills History", billsView, billsView::refreshTable);
        this.setPanel(cash_main_panel);
        cash_main_panel.setFirstPanel();
    }
  
    public static void main(String[] args) {
        new CashierDashboard(EmployeeManager.getEmployee(1));
    }
}

class CashierDashboardPanel extends JPanel {
    // GUI components
    RoundedTextField txt_product_id;
    AutoCompleteComboBox<String> cb_search_by_name;
    RoundedComboBox<String> cb_search_by_category;
    RoundedSpinner spn_quantity;
    RoundedTextField unit_price;
    TableView tbl_items_added;
    RoundedButton btn_add_item, btn_clear_all, btn_checkout, btn_barcode;

    // Labels for right
    JLabel lbl_id, lbl_name, lbl_category, lbl_quantity, lbl_unit_price, lbl_items_added, lbl_total_session_sales;
    JLabel lbl_bill_summary_heading, lbl_subtotal_heading, lbl_tax_heading, lbl_total_heading;
    JLabel lbl_subtotal, lbl_tax, lbl_total;

    // Layout elements
    JSplitPane split_pane;
    JPanel pnl_left, pnl_right;
    JPanel pnl_left_top, pnl_left_bottom, pnl_buttons_lower;
    CustomJScrollPane scroll_pane;

    JTextField barcodeField;

    // Other data members
    ArrayList<String> table_headers = new ArrayList<String>(List.of(new String[]{"ID", "Name", "Category", "Quantity", "Unit Price", "Total", ""}));
    Object[][] table_data = new Object[][]{};
    Font font = new Font("Arial", Font.PLAIN, 18);
    String[] all_categories;
    float total_session_sales;
    ArrayList<Product> allProducts;
    ArrayList<String> product_names;
    Employee current_cashier;
    HashMap<Product, Integer> cart;
    ArrayList<CartProduct> cartProducts;

    // Constructor
    public CashierDashboardPanel(Employee emp) {
        current_cashier = emp;
        if(current_cashier == null || current_cashier.getType() != 'c' && current_cashier.getType() != 'C'){
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Only cashiers are allowed to access this dashboard", "Ok", true);
            System.out.println(current_cashier.getName() + "  " + current_cashier.getType());
            return;
        }
        ArrayList<String> all_categories_array = CategoryManager.getCategories();
        all_categories_array.add(0, "All");
        all_categories = all_categories_array.toArray(new String[0]);
        total_session_sales = 0;// should be incremented on every checkout
        allProducts = ProductManager.getProducts();
        product_names = new ArrayList<>();
        cart = new HashMap<>();
        if(allProducts!=null){
            System.out.println("All products: " + allProducts.size());
            int i =0;
            for (Product product : allProducts) {
                if(product!=null) {
                    product_names.add(product.getName());
                }
            }
        }
        cartProducts = new ArrayList<>();
        this.init();
        this.setVisible(true);
    }

    private void init() {
        setLayout(new BorderLayout());
        this.setBackground(Constants.backgroundColor);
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

        // setting bkg color of the panels on left
        pnl_left_top.setBackground(Constants.backgroundColor);
        pnl_left_bottom.setBackground(Constants.backgroundColor);
        pnl_buttons_lower.setBackground(Constants.backgroundColor);

        // Initialize search fields and labels in top left panel
        lbl_id = new JLabel("Product ID:", JLabel.TRAILING);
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

        // setting foreground color of the labels
        lbl_name.setForeground(Constants.textColor);
        lbl_category.setForeground(Constants.textColor);
        lbl_id.setForeground(Constants.textColor);
        lbl_quantity.setForeground(Constants.textColor);
        lbl_unit_price.setForeground(Constants.textColor);
        // convert product ids array list to string[]
        txt_product_id = new RoundedTextField(200, 20);
        txt_product_id.setForeground(Constants.textColor);
        txt_product_id.setFont(font);
        txt_product_id.setEnabled(false);
        cb_search_by_name = new AutoCompleteComboBox<>(product_names.toArray(new String[0]));
        cb_search_by_category = new RoundedComboBox<>(all_categories);
        cb_search_by_category.setBackground(Constants.backgroundColor);
        spn_quantity = new RoundedSpinner();
        int max_product_quantity = InventoryManager.getStockedUnits(allProducts.getFirst().getProductId(), current_cashier.getBranchId());
        spn_quantity.setModel(new SpinnerNumberModel(0,0,max_product_quantity,1));
        unit_price = new RoundedTextField(200, 20);
        unit_price.setEnabled(false);

        if (!allProducts.isEmpty()) {
            txt_product_id.setText(allProducts.getFirst().getProductIdStr());
            unit_price.setText(String.valueOf(allProducts.getFirst().getSellingPrice()));
        } else {
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "No products found in the inventory", "OK", true);
        }

        btn_add_item = new RoundedButton("Add Item");
        btn_add_item.setVisible(true);

        btn_barcode = new RoundedButton("|/|/|/|/|/");
        btn_barcode.setVisible(true);

        JPanel btn_panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        btn_panel.setBackground(Constants.backgroundColor);
        btn_panel.add(Box.createRigidArea(new Dimension(50, 0)));
        btn_panel.add(btn_barcode);
        // add all components to the left top panel
        pnl_left_top.add(lbl_id);
        pnl_left_top.add(txt_product_id);
        pnl_left_top.add(lbl_name);
        pnl_left_top.add(cb_search_by_name);
        pnl_left_top.add(lbl_category);
        pnl_left_top.add(cb_search_by_category);
        pnl_left_top.add(lbl_quantity);
        pnl_left_top.add(spn_quantity);
        pnl_left_top.add(lbl_unit_price);
        pnl_left_top.add(unit_price);
        pnl_left_top.add(btn_panel); // Placeholder
        pnl_left_top.add(btn_add_item);

        pnl_left_top.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 40));

        // Initialize table
        tbl_items_added = new TableView(cartProducts, table_headers, false, false);
        tbl_items_added.setDeleteButtonCallback(this::onDeleteItem);
        scroll_pane = new CustomJScrollPane(tbl_items_added);
        lbl_items_added = new JLabel("Items Added:");
        lbl_items_added.setFont(new Font("Arial", Font.BOLD, 22));
        lbl_items_added.setForeground(Constants.textColor);
        pnl_left_bottom.add(lbl_items_added, BorderLayout.NORTH);
        pnl_left_bottom.add(scroll_pane, BorderLayout.CENTER);
        pnl_left_bottom.setBorder(BorderFactory.createEmptyBorder(30, 40, 0, 40));

        pnl_left.add(pnl_left_top, BorderLayout.NORTH);
        pnl_left.add(pnl_left_bottom, BorderLayout.CENTER);

        setUpSearchListeners();
    }

    private void onDeleteItem(int index) {
        if(index >= 0 && index < cartProducts.size()) {
            Product product_to_remove = allProducts.stream().filter(p -> p.getProductId() == cartProducts.get(index).getId()).findFirst().orElse(null);
            if(product_to_remove != null) {
                cart.remove(product_to_remove);
                updateCartProductsArray();
                updateBillSummary();
            }
        }
    }

    public void setUpSearchListeners() {
        cb_search_by_name.addActionListener(e -> {
            System.out.println("> cb name field fired");
            String name = (String) cb_search_by_name.getSelectedItem();
            Product product = allProducts.stream().filter(p -> p.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
            if (product != null) {
                txt_product_id.setText(product.getProductIdStr());
                unit_price.setText(String.valueOf(product.getSellingPrice()));
                int product_quantity = InventoryManager.getStockedUnits(product.getProductId(), current_cashier.getBranchId());
                spn_quantity.setModel(new SpinnerNumberModel(0, 0, product_quantity, 1));
            }
        });

        cb_search_by_category.addActionListener(e -> {
            System.out.println("> cb category field fired");
            String category = (String) cb_search_by_category.getSelectedItem();
            ArrayList<Product> products = null;
            if(category.equalsIgnoreCase("All")) {
                products = allProducts;
            }
            products = CategoryManager.getProducts(category);
            if (products != null) {
                product_names.clear();
                for (Product product : products) {
                    product_names.add(product.getName());
                }
                cb_search_by_name.setItems(product_names);
                txt_product_id.setText(products.getFirst().getProductIdStr());
                spn_quantity.setModel(new SpinnerNumberModel(0, 0, InventoryManager.getStockedUnits(products.getFirst().getProductId(), current_cashier.getBranchId()), 1));
                System.out.println("spinner quantity updated");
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
        lbl_total_session_sales.setHorizontalTextPosition(JLabel.CENTER);
        lbl_total_session_sales.setForeground(Color.green);
        setCurrentCashInCounterLabel();

        // adding buttons to the right panel
        //addDummyLabels(pnl_right, 1);
        addDummyLabels(pnl_right, 1);
        pnl_right.add(btn_checkout);
        pnl_right.add(btn_clear_all);
        addDummyLabels(pnl_right, 10);
        pnl_right.add(lbl_total_session_sales);

        btn_add_item.addActionListener(this::onAddItem);
        btn_barcode.addActionListener(e -> {
            BarcodePopup bp = new BarcodePopup((JFrame) SwingUtilities.getWindowAncestor(this), "Please scan the barcode", "OK");
        });
        btn_clear_all.addActionListener(e -> {
            if(JOptionPane.showConfirmDialog(this, "Are you sure you want to clear all items from cart?") != JOptionPane.YES_OPTION) {
                clearTable();
                CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Cart cleared successfully.", "OK", false);
            }
        });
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

        String name = (String) cb_search_by_name.getSelectedItem();
        Product new_product = null;
        for (Product product : allProducts) {
            if(product != null && product.getName().equalsIgnoreCase(name)){
                new_product = product;
                break;
            }
        }
        if(new_product == null){
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Product requested not found.", "OK", true);
            return;
        }
        int quantity = (int) spn_quantity.getValue();

        // validate if input is correct
        if(quantity<=0 || quantity>InventoryManager.getStockedUnits(new_product.getProductId(), current_cashier.getBranchId())) {// wrong quantity entered
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Invalid quantity entered.", "OK", true);
            return;
        }

        double total = quantity * new_product.getSellingPrice();
        boolean already_added = cart.containsKey(new_product);// check in cart
        cart.put(new_product, quantity);

        // update the cartProducts array from the cart map
        updateCartProductsArray();
        updateBillSummary();
    }

    private void updateCartProductsArray() {
        cartProducts.clear();
        for(Map.Entry<Product, Integer> entry: cart.entrySet()) {
            Product prod = entry.getKey();
            int prod_quantity = entry.getValue();
            CartProduct new_cartProduct = new CartProduct(  prod.getProductId(),
                                                            prod.getName(),
                                                            prod.getCategory(),
                                                            prod_quantity,
                                                            prod.getSellingPrice(),
                                                        prod.getSellingPrice() * prod_quantity);
            cartProducts.add(new_cartProduct);
        }
        tbl_items_added.refreshTable(cartProducts);
    }

    private void clearTable() {
        cart.clear();// remove all items from cart
        cartProducts.clear();
        tbl_items_added.refreshTable(cartProducts);
    }

    private void onCheckout(ActionEvent e) {
        if (cart.isEmpty()) {// if no product added in the cart
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "No items in cart", "OK", true);
            return;
        }

        // Show payment method popup
        String[] options = {"Cash", "Card"};
        int choice = JOptionPane.showOptionDialog(this, "Select payment method:", "Payment Method",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        if (choice == JOptionPane.CLOSED_OPTION) {
            return; // User closed the dialog
        }

        if (choice == 0) { // Cash payment
            String amountStr = JOptionPane.showInputDialog(this, "Enter amount received:", "Cash Payment", JOptionPane.PLAIN_MESSAGE);
            if (amountStr == null || amountStr.isEmpty()) {
                return; // User cancelled the input
            }

            try {
                double amountReceived = Double.parseDouble(amountStr);
                double total = Double.parseDouble(lbl_total.getText().replace("Rs. ", "").replace("/-", ""));
                if (amountReceived < total) {
                    CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Insufficient amount received.", "OK", true);
                    return;
                }

                double change = amountReceived - total;
                CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Checkout successful. Change: Rs. " + String.format("%.2f", change), "OK", false);
                total_session_sales += total;
            } catch (NumberFormatException ex) {
                CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Invalid amount entered.", "OK", true);
                return;
            }
        } else { // Card payment
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "Checkout successful. Payment received via card.", "OK", false);
            double total = Double.parseDouble(lbl_total.getText().replace("Rs. ", "").replace("/-", ""));
            total_session_sales += total;
        }

        try {
            BillManager.checkout(cart, current_cashier.getEmployeeId(), current_cashier.getBranchId());
        } catch (Exception ex) {
            CustomPopup.showPopup((JFrame) SwingUtilities.getWindowAncestor(this), "An error occurred while checking out. Apologies for the inconvenience.", "OK", true);
            return;
        }
        setCurrentCashInCounterLabel();

        // bill preview
        ReceiptManager.generateBill(new Bill(1,current_cashier.getEmployeeId(),cart));
        ReceiptManager.printReceipt();

        clearTable();
        cart.clear();
        updateCartProductsArray();
        updateBillSummary();
    }

    private void updateBillSummary() {
        // Recalculate subtotal, tax, and total
        double subtotal = 0;
        for (Product product : cart.keySet()) {
            int quantity = cart.get(product);
            subtotal += quantity * product.getSellingPrice();
        }

        // Assuming a simple tax rate for demonstration, update as needed
        double tax = subtotal * 0.15;
        double total = subtotal + tax;

        lbl_subtotal.setText("Rs. %.2f".formatted(subtotal));
        lbl_tax.setText("+Rs. %.2f".formatted(tax));
        lbl_total.setText("Rs. %.2f".formatted(total));
        total_session_sales = (float) total; // Update session sales
    }

    public class BarcodePopup extends JDialog {

        Color backgroundColor = Constants.backgroundColor;
        Color textColor = Constants.textColor;

        public BarcodePopup(Frame owner, String message, String buttonText) {
            super(owner, true); // Set modal
            setUndecorated(true); // Remove the title bar
            initBarcodePopup(message, buttonText);
        }

        private void initBarcodePopup(String message, String buttonText) {
            setLayout(new BorderLayout());
            setBackground(backgroundColor);
            setBounds(200, 100, Toolkit.getDefaultToolkit().getScreenSize().width - 400, 200);

            // Outer panel with rounded borders
            JPanel outerPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(getBackground());
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                }
            };
            outerPanel.setBackground(backgroundColor);
            outerPanel.setLayout(new BorderLayout());
            outerPanel.setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(20, Constants.textColor), // Outer rounded border
                    BorderFactory.createEmptyBorder(20, 20, 20, 20) // Inner padding
            ));
            add(outerPanel);

            // Message Label
            JLabel messageLabel = new JLabel("<html><div style='text-align: center; word-wrap: break-word; width: 280px;'>" + message + "</div></html>", SwingConstants.CENTER);
            messageLabel.setFont(new Font("Arial", Font.BOLD, 18));
            messageLabel.setForeground(textColor);
            outerPanel.add(messageLabel, BorderLayout.NORTH);

            // Barcode Text Field
            barcodeField = new JTextField();
            barcodeField.setBackground(backgroundColor);
            barcodeField.setForeground(backgroundColor);
            //change cursor color
            barcodeField.setCaretColor(backgroundColor);
            barcodeField.setBorder(BorderFactory.createCompoundBorder(
                    new RoundedBorder(20, Constants.backgroundColor), // Rounded border
                    BorderFactory.createEmptyBorder(5, 10, 5, 10) // Padding
            ));
            barcodeField.getDocument().addDocumentListener(new SymbolDetectionListener(barcodeField));
            outerPanel.add(barcodeField, BorderLayout.CENTER);

            // Button Panel with OK and Cancel buttons
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            buttonPanel.setOpaque(false); // Transparent background

            RoundedButton okButton = new RoundedButton(buttonText);
            okButton.addActionListener(e -> {
                dispose();
            });

            buttonPanel.add(okButton);

            outerPanel.add(buttonPanel, BorderLayout.SOUTH);

            setVisible(true);

            // Apply rounded corners to the dialog
            getRootPane().setWindowDecorationStyle(JRootPane.NONE);
            setShape(new java.awt.geom.RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
        }

        private class SymbolDetectionListener implements DocumentListener {
            private JTextField textField;

            public SymbolDetectionListener(JTextField textField) {
                this.textField = textField;
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                checkForSymbol();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                checkForSymbol();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // This method is not used for plain text fields but is required by the DocumentListener
            }

            private void checkForSymbol() {
                String scannedId = textField.getText();
                if (scannedId.contains("#")) {
                    scannedId.replace("#", "");
                    barcodeField.setText("");
                    // TODO: Add logic to search for product by id
                    Product new_product = null;
                    for (Product product : allProducts) {
                        if(product != null && product.getProductId() == Integer.parseInt(scannedId)){
                            new_product = product;
                            break;
                        }
                    }
                    if(new_product == null){
                        CustomPopup.showPopup(null, "Product requested not found.", "OK", true);
                        return;
                    }
                    int quantity = 1;

                    // validate if input is correct
                    if(quantity>InventoryManager.getStockedUnits(new_product.getProductId(), current_cashier.getBranchId())) {// wrong quantity entered
                        CustomPopup.showPopup(null, "Invalid quantity entered.", "OK", true);
                        return;
                    }

                    double total = quantity * new_product.getSellingPrice();
                    boolean already_added = cart.containsKey(new_product);// check in cart
                    cart.put(new_product, quantity);

                    // update the cartProducts array from the cart map
                    updateCartProductsArray();
                    updateBillSummary();
                }
            }
        }
    }

    public void setNamesCB(ArrayList<String> names) {
        cb_search_by_name.setItems(names);
    }
}
