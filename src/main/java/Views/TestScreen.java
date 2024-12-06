package Views;
import Models.Branch;
import Views.components.MainFrame;
import Views.components.MainPanel;

import java.util.ArrayList;

public class TestScreen {

    public static void main(String[] args) {
////        //2d array sample
////        ArrayList<ArrayList<String>> data = new ArrayList<>();
////        ArrayList<String> row1 = new ArrayList<>();
////        row1.add("John Doe");
////        row1.add("123");
////        row1.add("CSE");
////        data.add(row1);
////
////        //1d array sample
//        String[] column = {"Name", "Roll Number", "Department", "Delete"};
//        MainFrame mainFrame = new MainFrame();
//        MainPanel mainPanel = new MainPanel();
//        mainFrame.setPanel(mainPanel);
////
//        Branch branch1 = new Branch(123, "CSE");
//        Branch branch2 = new Branch(124, "EEE");
//        Branch branch3 = new Branch(125, "BBA");
//
//        ArrayList<Branch> branches = new ArrayList<>();
//        branches.add(branch1);
//        branches.add(branch3);
//        branches.add(branch2);
//
//        ArrayList<Branch> branches2 = new ArrayList<>();
//        branches2.add(branch1);
//        branches2.add(branch2);
//
//        ModelsView allObjectsView = new ModelsView("Branches", branches, column, true, false);
//        ModelsView allObjectsView2 = new ModelsView("Branches", branches2, column, false, false);
//
//
//        mainPanel.addSideMenuOption("Branches", new ModelsView("Branches", branches, column, true, false));
//        mainPanel.addSideMenuOption("Branches2", new ModelsView("Branches", branches2, column, false, false));
//
//        mainPanel.setFirstPanel();
        new LoginPage();
    }
}
