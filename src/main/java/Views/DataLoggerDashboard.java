package Views;

import Models.Employee;
import Models.Manufacturer;
import Models.Product;
import Models.Vendor;
import Services.EmployeeManager;
import Services.ProductManager;
import Services.VendorManager;
import Views.components.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class DataLoggerDashboard extends MainFrame {
    public DataLoggerDashboard(Employee emp){
        super();
        MainPanel mainPanel = new MainPanel(this, emp);
        setPanel(mainPanel);

        ArrayList<Product> products = ProductManager.getProducts();

        ArrayList<String> productColumns = new ArrayList<>(Arrays.asList("Product ID", "Name", "Category", "Manufacturer", "Vendor", "Cost Price", "Selling Price"));
        ArrayList<String> vendorColumns = new ArrayList<>(Arrays.asList("Vendor ID", "Name", "Address", "Phone"));

        ModelsView productsView = new ModelsView("Products", products, productColumns, true, false);
        ModelsView vendorsView = new ModelsView("Vendors", VendorManager.getVendors(), vendorColumns, true, false);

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

        CustomForm newProductForm = FormFactory.createAddProductForm(vendorNames, categories, manufacturerNames);
        CustomForm newVendorForm = FormFactory.createAddVendorForm();
        CustomForm newManufacturerForm = FormFactory.createAddManufacturerForm();
        ArrayList<Integer> branchname = new ArrayList<>();
        branchname.add(emp.getBranchId());
        CustomForm UpdateINventoryForm = FormFactory.createUpdateInventoryForm(branchname);

        mainPanel.addSideMenuOption("Products", productsView, productsView::refreshTable);
        mainPanel.addSideMenuOption("Vendors", vendorsView, vendorsView::refreshTable);
        mainPanel.addSideMenuOption("New Product", newProductForm);
        mainPanel.addSideMenuOption("New Vendor", newVendorForm);
        mainPanel.addSideMenuOption("New Manufacturer", newManufacturerForm);
        mainPanel.addSideMenuOption("Update Inventory", UpdateINventoryForm);

        if(emp.isFirstTime()){
            ChangePasswordPopup.showChangePasswordPopup(this, "Change Default Password", emp);
        }

        mainPanel.setFirstPanel();
    }

    public static void main(String[] args) {
        new DataLoggerDashboard(EmployeeManager.getEmployee(3));
    }

}
