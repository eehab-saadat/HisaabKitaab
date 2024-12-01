//package Views.components;
//
//import Common.Constants;
//
//import javax.swing.*;
//import java.awt.*;
//import java.util.LinkedHashMap;
//
///*
//    Object[] obj = pack();
//    switch (this.formType) {
//        case "addProduct":
//            // construct a project and request add to Db using product manager
//            break;
//        case "addVendor":
//            // construct a vendor and request add to Db using vendor manager
//            break;
//        case "addBranch":
//            // construct a branch and request add to Db using branch manager
//            break;
//        case "addEmployee":
//            // construct a employee and request add to Db using employee manager
//            break;
//        default:
//            System.out.println("Invalid form type");
//    }
// */
//public class FormFactory {
//    public static CustomForm createForm(String type) {
//        switch (type) {
//            case "new_product":
//                LinkedHashMap<String, Component> form_elements = new LinkedHashMap<>();
//                RoundedTextField name = new RoundedTextField(100, 25);
//                String[] categories = {"Electronics", "Clothing", "Grocery", "Furniture"};
//                // todo: get all categories from the database
//                JComboBox<String> category = new JComboBox<>(categories);
//                form_elements.put("name", name);
//
//                return new CustomForm("New Product", "addProduct", form_elements);
//            case "new_vendor":
//                return new CustomForm("New Vendor", "add");
//            default:
//                return null;
//        }
//
//    }
//}
