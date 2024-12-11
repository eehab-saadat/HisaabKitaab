package Views.components;

import Common.Constants;
import Models.Manufacturer;
import Models.Product;
import Models.Vendor;
import Services.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

public class FormFactory {

    public static CustomForm createAddEmployeeForm(ArrayList<String> emp_types, ArrayList<String> branches) {

        if(branches == null || branches.isEmpty()) {
            CustomPopup.showPopup(null, "Error: No branches found. Please add a branch first.", "OK", true);
        }

        LinkedHashMap<String, Component> form_elements = new LinkedHashMap<>();

        // creating elements
        RoundedTextField txt_emp_name = new RoundedTextField(150, 30);
        RoundedTextField txt_emp_username = new RoundedTextField(150, 30);
        RoundedTextField txt_emp_address = new RoundedTextField(150, 30);
        RoundedTextField txt_emp_phone = new RoundedTextField(150, 30);
        RoundedTextField txt_emp_email = new RoundedTextField(150, 30);
        JSpinner spn_emp_salary = new RoundedSpinner(new SpinnerNumberModel(0, 0, 100000, 1000));
        RoundedComboBox<String> cb_employee_type = new RoundedComboBox<String>(emp_types.toArray( new String[0]));;
        RoundedComboBox<String> cb_emp_branch = new RoundedComboBox<>(branches.toArray(new String[0]));

        // putting elements in the form
        form_elements.put("Name:", txt_emp_name);
        form_elements.put("Username:", txt_emp_username);
        form_elements.put("Address:", txt_emp_address);
        form_elements.put("Phone:", txt_emp_phone);
        form_elements.put("Email:", txt_emp_email);
        form_elements.put("Salary:", spn_emp_salary);
        form_elements.put("Tyoe:", cb_employee_type);
        form_elements.put("Branch:", cb_emp_branch);

        // adding actions
        CustomForm form = new CustomForm("New Employee", "addEmployee", form_elements);
        RoundedButton btn_submit = form.getSubmitButton();
        btn_submit.addActionListener(e -> {
            // do writing in thread
            new Thread(() -> {
                try {
                    EmployeeManager.addEmployee(
                            Integer.parseInt((String) Objects.requireNonNull(cb_emp_branch.getSelectedItem())),
                            txt_emp_name.getText(),
                            txt_emp_address.getText(),
                            txt_emp_phone.getText(),
                            txt_emp_username.getText(),
                            txt_emp_email.getText(),
                            (int) spn_emp_salary.getValue(),
                            Constants.EMPLOYEE_TYPE_CODES.get((String) cb_employee_type.getSelectedItem())
                    );
                    form.clearForm();
                    CustomPopup.showPopup(null, "Employee added successfully!!", "OK", false);

                } catch (Exception ex) {
                    CustomPopup.showPopup(null, "Error: Could not add employee. Details: " + ex.getMessage(), "OK", true);
                }
            }).start();
        });

        return form;
    }
    public static CustomForm createAddVendorForm() {
        LinkedHashMap<String, Component> form_elements = new LinkedHashMap<>();
        // creating elements
        RoundedTextField vendor_name = new RoundedTextField(150, 30);
        vendor_name.setPreferredSize(new Dimension(150, 30));
        RoundedTextField vendor_address = new RoundedTextField(150, 30);
        vendor_address.setPreferredSize(new Dimension(150, 30));
        RoundedTextField vendor_phone = new RoundedTextField(150, 30);
        vendor_phone.setPreferredSize(new Dimension(150, 30));
        // putting elements in the form
        form_elements.put("Name:", vendor_name);
        form_elements.put("Address:", vendor_address);
        form_elements.put("Phone:", vendor_phone);
        // adding actions
        CustomForm form = new CustomForm("New Vendor", "addVendor", form_elements);
        RoundedButton btn_submit = form.getSubmitButton();
        btn_submit.addActionListener(e -> {
            new Thread(() -> {
                try {
                    VendorManager.addVendor(
                            vendor_name.getText(),
                            vendor_address.getText(),
                            vendor_phone.getText()
                    );
                    form.clearForm();
                    CustomPopup.showPopup(null, "Vendor added successfully!!", "OK", false);
                } catch (Exception ex) {
                    CustomPopup.showPopup(null, "Error: Could not add vendor. Details: " + ex.getMessage(), "OK", true);
                }
            }).start();
        });
        return form;
    }
    public static CustomForm createAddManufacturerForm() {
        LinkedHashMap<String, Component> form_elements = new LinkedHashMap<>();
        // creating elements
        RoundedTextField txt_manufacturer_name = new RoundedTextField(150, 30);
        RoundedTextField txt_manufacturer_address = new RoundedTextField(150, 30);
        RoundedTextField txt_manufacturer_email = new RoundedTextField(150, 30);
        // putting elements in the form
        form_elements.put("Name:", txt_manufacturer_name);
        form_elements.put("Address:", txt_manufacturer_address);
        form_elements.put("Email:", txt_manufacturer_email);
        // adding actions
        CustomForm form = new CustomForm("New Manufacturer", "addManufacturer", form_elements);
        RoundedButton btn_submit = form.getSubmitButton();
        btn_submit.addActionListener(e -> {
            new Thread(() -> {
                try {
                    ManufacturerManager.addManufacturer(
                            txt_manufacturer_name.getText(),
                            txt_manufacturer_address.getText(),
                            txt_manufacturer_email.getText()
                    );
                    form.clearForm();
                    CustomPopup.showPopup(null, "Manufacturer added successfully!!", "OK", false);
                } catch (Exception ex) {
                    form.clearForm();
                    CustomPopup.showPopup(null, "Error: Could not add manufacturer. Details: " + ex.getMessage(), "OK", true);
                }
            }).start();
        });
        return form;
    }
    public static CustomForm createAddProductForm(ArrayList<String> vendors, ArrayList<String> categories, ArrayList<String> manufacturers) {
        LinkedHashMap<String, Component> form_elements = new LinkedHashMap<>();
        // creating elements
        RoundedTextField txt_name = new RoundedTextField(100, 25);
        RoundedComboBox cb_category = new RoundedComboBox(categories.toArray(new String[0]));
        RoundedComboBox cb_vendors = new RoundedComboBox(vendors.toArray(new String[0]));
        JSpinner spn_cost_price = new RoundedSpinner(new SpinnerNumberModel(0.0, 0.0, 100000.0, 1));
        JSpinner spn_sell_price = new RoundedSpinner(new SpinnerNumberModel(0.0, 0.0, 100000.0, 1));
        RoundedComboBox cb_manufacturer = new RoundedComboBox(manufacturers.toArray(new String[0]));
        // putting elements in the form
        form_elements.put("Name:", txt_name);
        form_elements.put("Category:", cb_category);
        form_elements.put("Vendor:", cb_vendors);
        form_elements.put("Cost Price:", spn_cost_price);
        form_elements.put("Selling Price:", spn_sell_price);
        form_elements.put("Manufacturer:", cb_manufacturer);
        // adding actions
        CustomForm form = new CustomForm("New Product", "addProduct", form_elements);
        RoundedButton btn_submit = form.getSubmitButton();
        btn_submit.addActionListener(e -> {
            new Thread(() -> {
                try {
                    // add product to the database
                    ProductManager.addProduct(
                            txt_name.getText(),
                            CategoryManager.getCategoryId((String) cb_category.getSelectedItem()),
                            0, // prompt for manufactuerer name
                            VendorManager.getVendorId((String) cb_vendors.getSelectedItem()),
                            (double) spn_cost_price.getValue(),
                            (double) spn_sell_price.getValue()
                    );
                    form.clearForm();
                    CustomPopup.showPopup(null, "Product added successfully!!", "OK", false);
                } catch (Exception ex) {
                    form.clearForm();
                    CustomPopup.showPopup(null, "Error: Could not add product. Details: " + ex.getMessage(), "OK", true);
                }
            }).start();
        });
        return form;
    }
    public static CustomForm createUpdateInventoryForm(ArrayList<Integer> branches) {
        LinkedHashMap<String, Component> form_elements = new LinkedHashMap<>();
        // creating elements
        ArrayList<Product> products = ProductManager.getProducts();
        ArrayList<String> product_names = new ArrayList<>();
        for (Product product: products) {
            if(product!=null) product_names.add(product.getName());
        }
        RoundedComboBox<String> cb_products = new RoundedComboBox<>(product_names.toArray(new String[0]));
        ArrayList<Vendor> vendors = VendorManager.getVendors();
        for(Vendor vendor: vendors) {
            if(vendor!=null) product_names.add(vendor.getName());
        }
        RoundedComboBox<String> cb_vendors = new RoundedComboBox<>(product_names.toArray(new String[0]));
        ArrayList<Manufacturer> manufacturers = ManufacturerManager.getManufacturers();
        ArrayList<String> manufacturer_names = new ArrayList<>();
        for(Manufacturer manufacturer: manufacturers) {
            if (manufacturer != null) manufacturer_names.add(manufacturer.getName());
        }
        RoundedComboBox<String> cb_manufacturer = new RoundedComboBox<>(manufacturer_names.toArray(new String[0]));
        RoundedSpinner spn_quantity_perCarton = new RoundedSpinner(new SpinnerNumberModel(0, 0, 1000, 1));
        RoundedSpinner spn_cartons = new RoundedSpinner(new SpinnerNumberModel(0, 0, 10000, 1));
        RoundedComboBox<Integer> cb_branch = new RoundedComboBox<>(branches.toArray(new Integer[0]));

        // putting elements in the form
        form_elements.put("Product:", cb_products);
        form_elements.put("Vendor:", cb_vendors);
        form_elements.put("Manufacturer:", cb_manufacturer);
        form_elements.put("Units per Carton:", spn_quantity_perCarton);
        form_elements.put("Cartons:", spn_cartons);
        form_elements.put("Branch:", cb_branch);
        // adding actions
        CustomForm form = new CustomForm("Update Inventory", "updateInventory", form_elements);
        RoundedButton btn_submit = form.getSubmitButton();
        btn_submit.addActionListener(e -> {
            new Thread(() -> {
                try {
                    // add product to the database
                    int productId = -1;
                    for (Product product : products) {
                        if (product.getName().equals((String) cb_products.getSelectedItem())) {
                            productId = product.getProductId();
                            break;
                        }
                    }
                    InventoryManager.addProduct(
                            productId,
                            (int) cb_branch.getSelectedItem(),
                            Integer.parseInt(spn_quantity_perCarton.getValue().toString()) * Integer.parseInt(spn_cartons.getValue().toString())
                    );
                    form.clearForm();
                    CustomPopup.showPopup(null, "Inventory updated successfully!!", "OK", false);
                } catch (Exception ex) {
                    form.clearForm();
                    CustomPopup.showPopup(null, "Error: Could not update inventory. Details: " + ex.getMessage(), "OK", true);
                }
            }).start();
        });

        return form;
    }
    public static CustomForm createAddBranchForm() {
        LinkedHashMap<String, Component> form_elements = new LinkedHashMap<>();
        // creating elements
        RoundedTextField txt_branch_address = new RoundedTextField(150, 30);
        // putting elements in the form
        form_elements.put("Address:", txt_branch_address);
        // adding actions
        CustomForm form = new CustomForm("New Branch", "addBranch", form_elements);
        RoundedButton btn_submit = form.getSubmitButton();
        btn_submit.addActionListener(e -> {
            new Thread(() -> {
                try {
                    // add branch to the database
                    BranchManager.addBranch(
                            txt_branch_address.getText()
                    );
                    form.clearForm();
                    CustomPopup.showPopup(null, "Branch added successfully!!", "OK", false);
                } catch (Exception ex) {
                    form.clearForm();
                    CustomPopup.showPopup(null, "Error: Could not add branch. Details: " + ex.getMessage(), "OK", true);
                }
            }).start();
        });
        return form;
    }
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
//                private int employeeId;
//                private int branchId;
//                private String password;
//                private char type;
                RoundedTextField txt_emp_name = new RoundedTextField(150, 30);
                RoundedTextField txt_emp_username = new RoundedTextField(150, 30);
                RoundedTextField txt_emp_address = new RoundedTextField(150, 30);
                RoundedTextField txt_emp_phone = new RoundedTextField(150, 30);
                RoundedTextField txt_emp_email = new RoundedTextField(150, 30);
                JSpinner spn_emp_salary = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1000));
                String[] dummy_types = new String[Constants.EMPLOYEE_TYPES.size()];
                Constants.EMPLOYEE_TYPES.toArray(dummy_types);
                RoundedComboBox<String> cb_employee_type = new RoundedComboBox<String>(dummy_types);
                String[] dummy_branches = new String[]{"Branch 1", "Branch 2", "Branch 3", "Branch 4"};// todo:
                RoundedComboBox<String> cb_emp_branch = new RoundedComboBox<>(dummy_branches);
                // putting elements in the form
                form_elements.put("name", txt_emp_name);
                form_elements.put("username", txt_emp_username);
                form_elements.put("address", txt_emp_address);
                form_elements.put("phone", txt_emp_phone);
                form_elements.put("email", txt_emp_email);
                form_elements.put("salary", spn_emp_salary);
                form_elements.put("type", cb_employee_type);
                form_elements.put("branch", cb_emp_branch);
                return new CustomForm("New Employee", "addEmployee", form_elements);

            case "new_manufacturer":
//                private String name;
//                private String address;
//                private String email;
                RoundedTextField txt_manufacturer_name = new RoundedTextField(150, 30);
                RoundedTextField txt_manufacturer_address = new RoundedTextField(150, 30);
                RoundedTextField txt_manufacturer_email = new RoundedTextField(150, 30);
                form_elements.put("name", txt_manufacturer_name);
                form_elements.put("address", txt_manufacturer_address);
                form_elements.put("email", txt_manufacturer_email);
                return new CustomForm("New Manufacturer", "addManufacturer", form_elements);

            default:
                return null;
        }
    }

    public static void main(String[] args) {
        // crete fummy form to testproduct
        // deep dopy into employee type
        ArrayList<String> employee_types = new ArrayList<>(Constants.EMPLOYEE_TYPES);

        ArrayList<String> branches = new ArrayList<>();
        branches.add("1");
        branches.add("2");
        branches.add("3");


        CustomForm form = FormFactory.createAddEmployeeForm(employee_types, branches);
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
