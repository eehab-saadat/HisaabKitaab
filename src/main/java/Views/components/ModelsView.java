package Views.components;

import Common.Constants;
import Models.*;
import Services.*;

import javax.swing.*;
import java.awt.*;
import java.lang.reflect.Method;
import java.util.ArrayList;

public class ModelsView extends JPanel {
    RoundedButton save;
    TableView tableView;
    char type;
    Method method = null;
    String title;
    Employee emp = null;

    public ModelsView(String title, ArrayList<?> array, ArrayList<String> names, boolean isSearchable, boolean isFirstColumnEditable) {

        setLayout(new BorderLayout());
        setBackground(Constants.backgroundColor);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));

        this.title = title;
        ArrayList<String> newNames = new ArrayList<>();
        newNames.addAll(names);
        newNames.add("");

        tableView = new TableView(array, newNames, isSearchable, isFirstColumnEditable);

        tableView.setPreferredSize(new Dimension(Toolkit.getDefaultToolkit().getScreenSize().width, 600));
        tableView.setMaximumSize(new Dimension(Toolkit.getDefaultToolkit().getScreenSize().width, 600));

        save = new RoundedButton("Save");

        save.addActionListener(e -> {
            ArrayList<ArrayList<String>> editedRows = tableView.getEditedRows();
            ArrayList<Integer> deletedRows = tableView.getDeletedRows();
            System.out.println(editedRows);
            System.out.println(deletedRows);

            String line = "";
            ArrayList<String> stringObjects = new ArrayList<>();
            for(ArrayList<String> row: editedRows){
                for(String cell: row){
                    line += cell + ",";
                }
                stringObjects.add(line);
                line = "";
            }

            if(title.equals("Products")) {
                for(String row: stringObjects){
                    ProductManager.updateProduct(new Product(row));
                }
                for(int id: deletedRows){
                    ProductManager.deleteProduct(id);
                }
            }
            else if(title.equals("Vendors")){
                for(String row: stringObjects){
                    VendorManager.updateVendor(new Vendor(row));
                }
                for(int id: deletedRows){
                    VendorManager.deleteVendor(id);
                }
            }
            else if(title.equals("Branches")){
                for(String row: stringObjects){
                    BranchManager.updateBranch(new Branch(row));
                }
                for(int id: deletedRows){
                    BranchManager.deleteBranch(id);
                }
            }
            else if(title.equals("Bills") || title.equals("Bills History")){
                for(String row: stringObjects){
                    //BillManager.updateBill(new Bill(row));
                }
                for(int id: deletedRows){
                    //BillManager.deleteBill(id);
                }
            }
            else{
                for(String row: stringObjects){
                    EmployeeManager.updateEmployee(new Employee(row));
                }
                for(int id: deletedRows){
                    EmployeeManager.deleteEmployee(id);
                }
            }


            // Update and Delete in DB
        });

        JPanel lastLinePanel = new JPanel();
        lastLinePanel.setBackground(Constants.backgroundColor);
        lastLinePanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        lastLinePanel.add(save);

        add(tableView, BorderLayout.NORTH);
        add(lastLinePanel, BorderLayout.SOUTH);
    }

    public ModelsView(String title, char type, ArrayList<String> names, boolean isSearchable, boolean isFirstColumnEditable) {
        this(title, EmployeeManager.getEmployees(type), names, isSearchable, isFirstColumnEditable);
        this.type = type;
    }

    public ModelsView(String title, ArrayList<?> objects, ArrayList<String> names, boolean isSearchable, boolean isFirstColumnEditable, Employee emp) {
        this(title, objects, names, isSearchable, isFirstColumnEditable);
        this.type = type;
        this.emp = emp;
    }

    public void refreshTable() {
        if(title.equals("Products")) {
            tableView.refreshTable(ProductManager.getProducts());
        }
        else if(title.equals("Vendors")){
            tableView.refreshTable(VendorManager.getVendors());
        }
        else if(title.equals("Branches")){
            tableView.refreshTable(BranchManager.getBranches());
        }
        else if(title.equals("Bills")){
            tableView.refreshTable(BillManager.getAllBills(emp.getBranchId(), "branch"));
        }
        else if(title.equals("Bills History")){
            tableView.refreshTable(BillManager.getAllBills(emp.getEmployeeId(), "cashier"));
        }
        else{
            tableView.refreshTable(EmployeeManager.getEmployees(type));
        }

    }


}