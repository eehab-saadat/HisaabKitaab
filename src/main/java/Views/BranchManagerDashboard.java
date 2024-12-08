package Views;

import Common.Constants;
import Models.Employee;
import Services.EmployeeManager;
import Views.components.*;

import java.util.ArrayList;
import java.util.Arrays;

public class BranchManagerDashboard extends MainFrame {

    EmployeeManager employeeManager;

    public BranchManagerDashboard(Employee emp){
        super();

        employeeManager = new EmployeeManager();

        MainPanel mainPanel = new MainPanel(this);
        setPanel(mainPanel);

        ArrayList<Employee> cashiers = employeeManager.getEmployees('C');
        ArrayList<Employee> dataLoggers = employeeManager.getEmployees('D');

        ArrayList<String> employeeColumns = new ArrayList<>(Arrays.asList("Employee ID", "Branch ID", "Name", "Address", "Phone", "Username", "Password", "Email", "Salary", "Type"));

        ModelsView cashiersView = new ModelsView("Cashiers", cashiers, employeeColumns, true, false);
        ModelsView dataLoggersView = new ModelsView("Data Loggers", dataLoggers, employeeColumns, true, false);

        mainPanel.addSideMenuOption("Cashiers", cashiersView, cashiersView::refreshTable);
        mainPanel.addSideMenuOption("Data Logger", dataLoggersView, dataLoggersView::refreshTable);

        if(true){
            ChangePasswordPopup.showChangePasswordPopup(this, Constants.DEFAULT_PASSWORD, "Change Default Password");
        }

        mainPanel.setFirstPanel();
    }

    public static void main(String[] args) {
        //new BranchManagerDashboard();
    }
}
