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

            // getting values from the form
            String emp_name = txt_emp_name.getText();
            if(emp_name == null || emp_name.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please enter a name", "OK", true);
                return;
            }
            String address = txt_emp_address.getText();
            if(address == null || address.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please enter an address", "OK", true);
                return;
            }
            String phone = txt_emp_phone.getText();
            if(phone == null || phone.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please enter a valid phone number", "OK", true);
                return;
            }
            String username = txt_emp_username.getText();
            if (username == null || username.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please enter a username", "OK", true);
                return;
            }
            String email = txt_emp_email.getText();
            if (email == null || email.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please enter an email", "OK", true);
                return;
            }
            if (!email.contains("@") || !email.contains(".")) {
                CustomPopup.showPopup(null, "Error: Invalid email address", "OK", true);
                return;
            }
            int salary = (int) spn_emp_salary.getValue();
            String type = (String) cb_employee_type.getSelectedItem();
            if (type == null || type.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please select an employee type", "OK", true);
                return;
            }
            int branch_id = 0;
            try {
                branch_id = Integer.parseInt((String) Objects.requireNonNull(cb_emp_branch.getSelectedItem()));
            } catch (Exception ex) {
                CustomPopup.showPopup(null, "Error: invalid branch id entered.", "Ok", true);
                return;
            }
            // do writing in thread
            int finalBranch_id = branch_id;
            new Thread(() -> {
                try {
                    EmployeeManager.addEmployee(
                            finalBranch_id,
                            emp_name,
                            address,
                            phone,
                            username,
                            email,
                            salary,
                            type.charAt(0)
                    );
                    form.clearForm();
                    CustomPopup.showPopup(null, "Employee added successfully!!", "OK", false);

                } catch (Exception ex) {
                    CustomPopup.showPopup(null, "Error: Could not add employee. Details: " + ex.getMessage(), "OK", true);
                    System.out.println("Error: " + ex.getMessage());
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

            // get the values from the form and add the vendor
            String new_vendor_name = vendor_name.getText(),
                    new_vendor_address = vendor_address.getText(),
                    new_vendor_phone = vendor_phone.getText();
            // validation
            if(new_vendor_name.isEmpty() || new_vendor_address.isEmpty() || new_vendor_phone.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please fill all fields", "OK", true);
                return;
            }
            if(new_vendor_phone.length() < 10) {
                CustomPopup.showPopup(null, "Error: Invalid phone number", "OK", true);
                return;
            }
            new Thread(() -> {
                try {
                    VendorManager.addVendor(
                            new_vendor_name,
                            new_vendor_address,
                            new_vendor_phone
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
            // getting all values first for validation
            String manufacturer_name = txt_manufacturer_name.getText();
            String manufacturer_address  = txt_manufacturer_address.getText();
            String manufacturer_email = txt_manufacturer_email.getText();
            // validation
            if(manufacturer_name.isEmpty() || manufacturer_address.isEmpty() || manufacturer_email.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please fill all fields", "OK", true);
                return;
            }
            if(!manufacturer_email.contains("@") || !manufacturer_email.contains(".")) {
                CustomPopup.showPopup(null, "Error: Invalid email address", "OK", true);
                return;
            }
            new Thread(() -> {
                try {
                    ManufacturerManager.addManufacturer(
                            manufacturer_name,
                            manufacturer_address,
                            manufacturer_email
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
        if(vendors == null || vendors.isEmpty()) {
            CustomPopup.showPopup(null, "Error: No vendors found. Please add a vendor first.", "OK", true);
        }
        if(categories == null || categories.isEmpty()) {
            CustomPopup.showPopup(null, "Error: No categories found. Please add a category first.", "OK", true);
        }
        if(manufacturers == null || manufacturers.isEmpty()) {
            CustomPopup.showPopup(null, "Error: No manufacturers found. Please add a manufacturer first.", "OK", true);
        }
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

            // getting the variables + validation
            String product_name = txt_name.getText();
            if(product_name==null || product_name.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please enter a product name", "OK", true);
                return;
            }
            String category = (String) cb_category.getSelectedItem();
            if (category == null || category.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please select a category", "OK", true);
                return;
            }
            String vendor = (String) cb_vendors.getSelectedItem();
            if (vendor == null || vendor.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please select a vendor", "OK", true);
                return;
            }
            String manufacturer = (String) cb_manufacturer.getSelectedItem();
            if (manufacturer == null || manufacturer.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please select a manufacturer", "OK", true);
                return;
            }
            double cost_price = (double) spn_cost_price.getValue();
            double sell_price = (double) spn_sell_price.getValue();
            if (cost_price < 0 || sell_price < 0) {
                CustomPopup.showPopup(null, "Error: Prices cannot be negative", "OK", true);
                return;
            } else if (sell_price < cost_price) {
                CustomPopup.showPopup(null, "Error: Selling price cannot be less than cost price", "OK", true);
                return;
            }
            new Thread(() -> {
                try {
                    // add product to the database
                    ProductManager.addProduct(
                            product_name,
                            CategoryManager.getCategoryId(category),
                            ManufacturerManager.getManufacturerId(manufacturer),
                            VendorManager.getVendorId(vendor),
                            cost_price,
                            sell_price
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
        try {
            ArrayList<Product> products = ProductManager.getProducts();
            if(products == null || products.isEmpty()) {
                CustomPopup.showPopup(null, "Error: No products found. Please add a product first.", "OK", true);
            }
            ArrayList<String> product_names = new ArrayList<>();
            for (Product product : products) {
                if (product != null) product_names.add(product.getName());
            }
            RoundedComboBox<String> cb_products = new RoundedComboBox<>(product_names.toArray(new String[0]));
            ArrayList<Vendor> vendors = VendorManager.getVendors();
            ArrayList<String> vendor_names = new ArrayList<>();
            for (Vendor vendor : vendors) {
                if (vendor != null) vendor_names.add(vendor.getName());
            }
            if (vendor_names.isEmpty()) {
                CustomPopup.showPopup(null, "Error: No vendors found. Please add a vendor first.", "OK", true);
            }
            RoundedComboBox<String> cb_vendors = new RoundedComboBox<>(vendor_names.toArray(new String[0]));
            ArrayList<Manufacturer> manufacturers = ManufacturerManager.getManufacturers();
            ArrayList<String> manufacturer_names = new ArrayList<>();
            for (Manufacturer manufacturer : manufacturers) {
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
                int productId = products.stream().filter(product -> product.getName().equals(cb_products.getSelectedItem())).findFirst().map(Product::getProductId).orElse(-1);
                if (productId == -1) {
                    CustomPopup.showPopup(null, "Error: Could not find product. Please try again", "OK", true);
                    return;
                }

                new Thread(() -> {// thread for writing
                    try {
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
        } catch (Exception ex) {
            CustomPopup.showPopup(null, "Error: Could not load products form correctly. Details: " + ex.getMessage(), "OK", true);
        }
        return null;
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
            // get the values from the form and add the branch
            String branch_address = txt_branch_address.getText();
            if (branch_address == null || branch_address.isEmpty()) {
                CustomPopup.showPopup(null, "Error: Please enter a branch address", "OK", true);
                return;
            }
            new Thread(() -> {
                try {
                    // add branch to the database
                    BranchManager.addBranch(
                            branch_address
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
