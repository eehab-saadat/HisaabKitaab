package Views;

import Models.Employee;
import Models.Product;
import Services.EmployeeManager;
import Services.ProductManager;
import Services.VendorManager;
import Views.components.ChangePasswordPopup;
import Views.components.MainFrame;
import Views.components.MainPanel;
import Views.components.ModelsView;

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

        mainPanel.addSideMenuOption("Products", productsView, productsView::refreshTable);
        mainPanel.addSideMenuOption("Vendors", vendorsView, vendorsView::refreshTable);

        if(emp.isFirstTime()){
            ChangePasswordPopup.showChangePasswordPopup(this, "Change Default Password", emp);
        }

        mainPanel.setFirstPanel();
    }

    public static void main(String[] args) {
        new DataLoggerDashboard(EmployeeManager.getEmployee(3));
    }

}
