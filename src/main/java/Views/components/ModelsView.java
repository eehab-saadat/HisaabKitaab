package Views.components;

import Common.Constants;
import Models.Employee;
import Models.Vendor;
import Services.BranchManager;
import Services.EmployeeManager;
import Services.ProductManager;
import Services.VendorManager;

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
            //tableView.refreshTable(BillManager.getBills());
        }
        else{
            tableView.refreshTable(EmployeeManager.getEmployees(type));
        }

    }


}