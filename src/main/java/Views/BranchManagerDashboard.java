package Views;

import Common.Constants;
import Models.Employee;
import Models.Product;
import Services.EmployeeManager;
import Services.ProductManager;
import Views.components.*;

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

        ModelsView cashiersView = new ModelsView("Cashiers", 'C', employeeColumns, true, false);
        ModelsView dataLoggersView = new ModelsView("Data Loggers", 'D', employeeColumns, true, false);
        ModelsView productsView = new ModelsView("Products", products, productColumns, true, false);

        mainPanel.addSideMenuOption("Cashiers", cashiersView, cashiersView::refreshTable);
        mainPanel.addSideMenuOption("Data Logger", dataLoggersView, dataLoggersView::refreshTable);
        mainPanel.addSideMenuOption("Products", productsView, productsView::refreshTable);

        if(emp.isFirstTime()){
            ChangePasswordPopup.showChangePasswordPopup(this, "Change Default Password", emp);
        }

        mainPanel.setFirstPanel();
    }

    public static void main(String[] args) {
        new BranchManagerDashboard(EmployeeManager.getEmployee(1));
    }
}
