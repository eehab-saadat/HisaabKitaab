package Views;

import Models.Employee;
import Models.Product;
import Models.Vendor;
import Services.EmployeeManager;
import Views.components.*;

import java.util.ArrayList;
import java.util.Arrays;

public class DataLoggerDashboard extends MainFrame {

    ArrayList<Product> allProducts;
    ArrayList<Vendor> allVendors;
    Employee emp;


    public DataLoggerDashboard(Employee emp) {

        MainPanel mainPanel = new MainPanel(this, emp);
        setPanel(mainPanel);
        if(emp.isFirstTime()){
            ChangePasswordPopup.showChangePasswordPopup(this, "Change Default Password", emp);
        }
        //init();

        mainPanel.setFirstPanel();
    }

    private void init() {

    }

    public static void main(String[] args) {
        new DataLoggerDashboard(EmployeeManager.getEmployee(3));
    }
}
