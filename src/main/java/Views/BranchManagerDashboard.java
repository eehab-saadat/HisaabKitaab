package Views;

import Common.Constants;
import Models.Bill;
import Models.Employee;
import Models.Product;
import Services.*;
import Models.*;
import Services.EmployeeManager;
import Services.ProductManager;
import Views.components.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class BranchManagerDashboard extends MainFrame {

    public BranchManagerDashboard(Employee emp){
        super();

        //all bill history
        //all products


        MainPanel mainPanel = new MainPanel(this, emp);
        setPanel(mainPanel);

        ArrayList<Employee> cashiers = EmployeeManager.getEmployees('C');
        ArrayList<Employee> dataLoggers = EmployeeManager.getEmployees('D');
        ArrayList<Product> products = ProductManager.getProducts();

        ArrayList<String> employeeColumns = new ArrayList<>(Arrays.asList("Employee ID", "Branch ID", "Name", "Address", "Phone", "Username", "Password", "Email", "Salary", "Type"));
        ArrayList<String> productColumns = new ArrayList<>(Arrays.asList("Product ID", "Name", "Category", "Manufacturer", "Vendor", "Cost Price", "Selling Price"));
        ArrayList<String> billColumns = new ArrayList<>(Arrays.asList("Bill ID", "Cashier ID", "Total", "Tax", "Grand Total"));

        System.out.println(BillManager.getAllBills(emp.getBranchId(), "branch"));

        ModelsView cashiersView = new ModelsView("Cashiers", 'C', employeeColumns, true, false);
        ModelsView dataLoggersView = new ModelsView("Data Loggers", 'D', employeeColumns, true, false);
        ModelsView productsView = new ModelsView("Products", ProductManager.getProducts(), productColumns, true, false);
        ModelsView billsView = new ModelsView("Bills", BillManager.getAllBills(emp.getBranchId(), "branch"), billColumns, true, false, emp);

        // getting forms from the form factory
        ArrayList<String> employee_types = new ArrayList<>(Arrays.asList(Constants.CASHIER, Constants.DATALOGGER));
        ArrayList<String> branch_ids = new ArrayList<>(Arrays.asList(String.valueOf(emp.getBranchId())));
        ArrayList<Vendor> vendors = VendorManager.getVendors();
        ArrayList<String> vendorNames = new ArrayList<>();
        for(Vendor vendor : vendors){
            if(vendor!=null) vendorNames.add(vendor.getName());
        }

        ArrayList<String> categories = CategoryManager.getCategories();

        ArrayList<Manufacturer> manufacturers =  ManufacturerManager.getManufacturers();
        ArrayList<String> manufacturerNames = new ArrayList<>();
        for(Manufacturer manufacturer : manufacturers){
            if(manufacturer!=null) manufacturerNames.add(manufacturer.getName());
        }


        CustomForm newEmployeeForm = FormFactory.createAddEmployeeForm(employee_types, branch_ids);
        CustomForm newProductForm = FormFactory.createAddProductForm(vendorNames, categories, manufacturerNames);
        CustomForm newManufacturerForm = FormFactory.createAddManufacturerForm();
        CustomForm newVendorForm = FormFactory.createAddVendorForm();

        mainPanel.addSideMenuOption("Cashiers", cashiersView, cashiersView::refreshTable);
        mainPanel.addSideMenuOption("Data Logger", dataLoggersView, dataLoggersView::refreshTable);
        mainPanel.addSideMenuOption("Products", productsView, productsView::refreshTable);
        mainPanel.addSideMenuOption("Bills", billsView, billsView::refreshTable);
        mainPanel.addSideMenuOption("New Employee", newEmployeeForm);
        mainPanel.addSideMenuOption("New Product", newProductForm);
        mainPanel.addSideMenuOption("New Manufacturer", newManufacturerForm);
        mainPanel.addSideMenuOption("New Vendor", newVendorForm);


        if(emp.isFirstTime()){
            ChangePasswordPopup.showChangePasswordPopup(this, "Change Default Password", emp);
        }

        mainPanel.setFirstPanel();
    }

    public static void main(String[] args) {
        new BranchManagerDashboard(EmployeeManager.getEmployee(1));
    }
}
