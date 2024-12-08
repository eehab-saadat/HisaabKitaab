package Views;

import Models.Employee;
import Services.EmployeeManager;
import Views.components.*;

import java.util.ArrayList;
import java.util.Arrays;

public class SuperAdminDashboard extends MainFrame{



    EmployeeManager employeeManager;

    public SuperAdminDashboard(Employee emp) {

        employeeManager = new EmployeeManager();

        MainPanel mainPanel = new MainPanel(this, emp);
        setPanel(mainPanel);

        ArrayList<Employee> branchManagers = employeeManager.getEmployees('B');
        ArrayList<Employee> cashiers = employeeManager.getEmployees('C');
        ArrayList<Employee> dataLoggers = employeeManager.getEmployees('D');

        ArrayList<String> employeeColumns = new ArrayList<>(Arrays.asList("Employee ID", "Branch ID", "Name", "Address", "Phone", "Username", "Password", "Email", "Salary", "Type"));

        ModelsView branchManagersView = new ModelsView("Branch Managers", 'B', employeeColumns, true, false);
        ModelsView cashiersView = new ModelsView("Cashiers", 'C', employeeColumns, true, false);
        ModelsView dataLoggersView = new ModelsView("Data Loggers", 'D', employeeColumns, true, false);

        mainPanel.addSideMenuOption("Branch Managers", branchManagersView, branchManagersView::refreshTable);
        mainPanel.addSideMenuOption("Cashiers", cashiersView, cashiersView::refreshTable);
        mainPanel.addSideMenuOption("Data Logger", dataLoggersView, dataLoggersView::refreshTable);

        if(emp.isFirstTime()){
            ChangePasswordPopup.showChangePasswordPopup(this, "Change Default Password", emp);
        }

        mainPanel.setFirstPanel();
    }

    public static void main(String[] args) {
        //new SuperAdminDashboard();
    }
}
