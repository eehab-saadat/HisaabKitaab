package Views;

import Common.Constants;
import Models.Branch;
import Models.Employee;
import Models.Manufacturer;
import Models.Vendor;
import Services.*;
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


        // custom forms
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
        ArrayList<Branch> allBranches = BranchManager.getBranches();
        ArrayList<String> branchNames = new ArrayList<>();
        for(Branch branch : allBranches){
            if(branch!=null) branchNames.add(branch.getAddress());
        }
        ArrayList<String> allEMployeeTypes = new ArrayList<>(Arrays.asList(Constants.MANAGER, Constants.CASHIER, Constants.DATALOGGER));
        CustomForm newEmployeeForm = FormFactory.createAddEmployeeForm(allEMployeeTypes, branchNames);
        CustomForm newBranchForm = FormFactory.createAddBranchForm();

        ModelsView branchManagersView = new ModelsView("Branch Managers", 'B', employeeColumns, true, false);
        ModelsView cashiersView = new ModelsView("Cashiers", 'C', employeeColumns, true, false);
        ModelsView dataLoggersView = new ModelsView("Data Loggers", 'D', employeeColumns, true, false);
        ModelsView branchesView = new ModelsView("Branches", BranchManager.getBranches(), branchColumns, true, false);

        mainPanel.addSideMenuOption("Branch Managers", branchManagersView, branchManagersView::refreshTable);
        mainPanel.addSideMenuOption("Cashiers", cashiersView, cashiersView::refreshTable);
        mainPanel.addSideMenuOption("Data Logger", dataLoggersView, dataLoggersView::refreshTable);
        mainPanel.addSideMenuOption("Branches", branchesView, branchesView::refreshTable);
        mainPanel.addSideMenuOption("Reports", new ReportsPanel(this));
        mainPanel.addSideMenuOption("New Employee", newEmployeeForm);
        mainPanel.addSideMenuOption("New Branch", newBranchForm);

        mainPanel.setFirstPanel();
    }

    public static void main(String[] args) {
        new SuperAdminDashboard(EmployeeManager.getEmployee(1));
    }
}
