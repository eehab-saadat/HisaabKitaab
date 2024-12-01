package Views.components;

import Common.Constants;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;

/*
    Object[] obj = pack();
    switch (this.formType) {
        case "addProduct":
            // construct a project and request add to Db using product manager
            break;
        case "addVendor":
            // construct a vendor and request add to Db using vendor manager
            break;
        case "addBranch":
            // construct a branch and request add to Db using branch manager
            break;
        case "addEmployee":
            // construct a employee and request add to Db using employee manager
            break;
        default:
            System.out.println("Invalid form type");
    }
 */
public class FormFactory {
    public static CustomForm createForm(String type) {
        LinkedHashMap<String, Component> form_elements = new LinkedHashMap<>();
        switch (type) {
            case "new_product":
                RoundedTextField txt_name = new RoundedTextField(100, 25);
                String[] dummy_categories = {"Electronics", "Clothing", "Grocery", "Furniture"};
                String[] dummy_vendors = {"Vendor 1", "Vendor 2", "Vendor 3", "Vendor 4"};
                // todo: get all categories, manu, vendors from the database
                RoundedComboBox<String> cb_category = new RoundedComboBox<String>(dummy_categories);
                RoundedComboBox<String> cb_vendors = new RoundedComboBox<String>(dummy_vendors);
                // double costPrice, double sellingPrice
                JSpinner spn_cost_price = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 100000.0, 1));
                JSpinner spn_sell_price = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 100000.0, 1));
                form_elements.put("txt_name", txt_name);
                form_elements.put("category", cb_category);
                form_elements.put("vendor", cb_vendors);
                form_elements.put("cost price", spn_cost_price);
                form_elements.put("selling price", spn_sell_price);
                return new CustomForm("New Product", "addProduct", form_elements);

            case "new_vendor":
                RoundedTextField vendor_name = new RoundedTextField(150, 30);
                vendor_name.setPreferredSize(new Dimension(150, 30));
                RoundedTextField vendor_address = new RoundedTextField(150, 30);
                vendor_address.setPreferredSize(new Dimension(150, 30));
                RoundedTextField vendor_phone = new RoundedTextField(150, 30);
                vendor_phone.setPreferredSize(new Dimension(150, 30));
                form_elements.put("txt_name", vendor_name);
                form_elements.put("address", vendor_address);
                form_elements.put("phone", vendor_phone);
                return new CustomForm("New Vendor", "addVendor", form_elements);

            case "new_branch":
                // has name and address
                RoundedTextField txt_branch_name = new RoundedTextField(150, 30);
                RoundedTextField txt_branch_address = new RoundedTextField(150, 30);
                form_elements.put("txt_name", txt_branch_name);
                form_elements.put("address", txt_branch_address);
                return new CustomForm("New Branch", "addBranch", form_elements);

            case "new_employee":
                // has name, address, phone, username, password, email, salary, type
                RoundedTextField txt_emp_name = new RoundedTextField(150, 30);
                RoundedTextField txt_emp_address = new RoundedTextField(150, 30);
                RoundedTextField txt_emp_phone = new RoundedTextField(150, 30);
                RoundedTextField txt_emp_username = new RoundedTextField(150, 30);
                JPasswordField txt_emp_password = new JPasswordField(150);
                RoundedTextField txt_emp_email = new RoundedTextField(150, 30);
                JSpinner spn_emp_salary = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1000));
                JRadioButton rb_emp_type = new JRadioButton("Manager");
                form_elements.put("txt_name", txt_emp_name);
                form_elements.put("address", txt_emp_address);
                form_elements.put("phone", txt_emp_phone);
                form_elements.put("username", txt_emp_username);
                form_elements.put("password", txt_emp_password);
                form_elements.put("email", txt_emp_email);
                form_elements.put("salary", spn_emp_salary);
                form_elements.put("type", rb_emp_type);
                return new CustomForm("New Employee", "addEmployee", form_elements);
            default:
                return null;
        }
    }

    public static void main(String[] args) {
        // crete fummy form to test
        CustomForm form = createForm("new_vendor");
        form.setVisible(true);
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());
        frame.add(form, BorderLayout.CENTER);
        frame.getContentPane().setBackground(Constants.fadedColor);
        frame.setVisible(true);
    }
}
