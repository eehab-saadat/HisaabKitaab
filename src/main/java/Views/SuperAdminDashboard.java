package Views;

import Models.Employee;
import Services.BranchManager;
import Services.EmployeeManager;
import Views.components.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class SuperAdminDashboard extends MainFrame{


    public SuperAdminDashboard(Employee emp) {

        MainPanel mainPanel = new MainPanel(this, emp);
        setPanel(mainPanel);

        ArrayList<String> employeeColumns = new ArrayList<>(Arrays.asList("Employee ID", "Branch ID", "Name", "Address", "Phone", "Username", "Password", "Email", "Salary", "Type"));
        ArrayList<String> branchColumns = new ArrayList<>(Arrays.asList("Branch ID", "Address"));

        ModelsView branchManagersView = new ModelsView("Branch Managers", 'B', employeeColumns, true, false);
        ModelsView cashiersView = new ModelsView("Cashiers", 'C', employeeColumns, true, false);
        ModelsView dataLoggersView = new ModelsView("Data Loggers", 'D', employeeColumns, true, false);
        ModelsView branchesView = new ModelsView("Branches", BranchManager.getBranches(), branchColumns, true, false);

        mainPanel.addSideMenuOption("Branch Managers", branchManagersView, branchManagersView::refreshTable);
        mainPanel.addSideMenuOption("Cashiers", cashiersView, cashiersView::refreshTable);
        mainPanel.addSideMenuOption("Data Logger", dataLoggersView, dataLoggersView::refreshTable);
        mainPanel.addSideMenuOption("Branches", branchesView, branchesView::refreshTable);

        if(emp.isFirstTime()){
            ChangePasswordPopup.showChangePasswordPopup(this, "Change Default Password", emp);
        }

        mainPanel.setFirstPanel();
    }

    public static void main(String[] args) {
        //new SuperAdminDashboard();
    }
}
