package Views.components;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;

import Common.Constants;
import Models.Product;
import Services.ProductManager;
import Views.components.RoundedButton;

public class CustomForm extends JPanel {
    // public attributes //

    // GUI components
    String formType;
    JLabel lbl_title;
    JPanel pnl_form;
    RoundedButton btn_clear, btn_submit;

    // non gui attributes
    LinkedHashMap<String, Component> form_elements;


    public CustomForm(String title, String formType, LinkedHashMap<String, Component> form_elements) {
        this.form_elements = form_elements;
        this.formType = formType;
        init(title);
    }

    public LinkedHashMap<String, Component> getForm_elements() {
        return form_elements;
    }

    public void init(String title) {
        // main leyout of the form
        this.setLayout(new BorderLayout());
        this.setBackground(Constants.backgroundColor);

        // add titile in the north
        lbl_title = new JLabel(title);
        lbl_title.setForeground(Constants.textColor);
        lbl_title.setFont(new Font("Arial", Font.BOLD, 20));
        lbl_title.setHorizontalAlignment(SwingConstants.CENTER);
        this.add(lbl_title, BorderLayout.NORTH);

        // add form in the center
        pnl_form = new JPanel();
        setUpForm();
    }

    private void setUpButtons() {
        JPanel pnl_buttons = new JPanel();
        pnl_buttons.setLayout(new FlowLayout());
        pnl_buttons.setBackground(Constants.backgroundColor);

        btn_clear = new RoundedButton("Clear");
        btn_submit = new RoundedButton("Submit");

        pnl_buttons.add(btn_clear);
        pnl_buttons.add(btn_submit);
        addActionListeners();

        this.add(pnl_buttons, BorderLayout.SOUTH);
    }

    public void clearForm() {
        for (String key : form_elements.keySet()) {
            if (form_elements.get(key) instanceof JTextField) {
                ((JTextField) form_elements.get(key)).setText("");
            } else if (form_elements.get(key) instanceof JComboBox) {
                ((JComboBox<?>) form_elements.get(key)).setSelectedIndex(0);
            } else if (form_elements.get(key) instanceof JSpinner) {
                ((JSpinner) form_elements.get(key)).setValue(0);
            } else if (form_elements.get(key) instanceof JCheckBox) {
                ((JCheckBox) form_elements.get(key)).setSelected(false);
            } else if (form_elements.get(key) instanceof JTextArea) {
                ((JTextArea) form_elements.get(key)).setText("");
            } else if (form_elements.get(key) instanceof JPasswordField) {
                ((JPasswordField) form_elements.get(key)).setText("");
            }
        }
    }
    public void addActionListeners() {
        // clearing the form
        btn_clear.addActionListener(e -> {
           clearForm();
        });
        // getting all info and adding to DB
        btn_submit.addActionListener(e -> {
            // TODO: pack the object and save to DB
            switch (this.formType) {
                case "addProduct":
                    // construct a project and request add to Db using product manager
//                    ProductManager.addProduct(
//                            ((RoundedTextField) form_elements.get("txt_name")).getText(),
//                            ((RoundedComboBox<String>) form_elements.get("category")).getSelectedItem().toString(),
//                            ((RoundedComboBox<String>) form_elements.get("vendor")).getSelectedItem().toString(),
//                            (double) ((JSpinner) form_elements.get("cost price")).getValue(),
//                            (double) ((JSpinner) form_elements.get("selling price")).getValue()
//                    );
                    break;
                case "addVendor":
                    // construct a vendor and request add to Db using vendor manager
                    break;
                case "addBranch":
                    // construct a branch and request add to Db using branch manager
                    break;
                case "addEmployee":
                    // construct a employee and request add to Db using employee manager
                    break;
                case "addManufacturer":
                    // construct a manufacturer and request add to Db using manufacturer manager
                    break;
                default:
                    System.out.println("Invalid form type");
            }
            clearForm();
        });
    }

    private Object[] pack() {
        Object[] data = new Object[form_elements.size()];
        int i = 0;
        for(String key: form_elements.keySet()) {
            if (form_elements.get(key) instanceof JTextField) {
                data[i] = ((JTextField) form_elements.get(key)).getText();
            } else if (form_elements.get(key) instanceof JComboBox) {
                data[i] = ((JComboBox<?>) form_elements.get(key)).getSelectedItem();
            } else if (form_elements.get(key) instanceof JSpinner) {
                data[i] = ((JSpinner) form_elements.get(key)).getValue();
            } else if (form_elements.get(key) instanceof JCheckBox) {
                data[i] = ((JCheckBox) form_elements.get(key)).isSelected();
            } else if (form_elements.get(key) instanceof JTextArea) {
                data[i] = ((JTextArea) form_elements.get(key)).getText();
            } else if (form_elements.get(key) instanceof JPasswordField) {
                data[i] = ((JPasswordField) form_elements.get(key)).getPassword();
            }
            i++;
        }
        return data;
    }

    public void setUpForm() {
        pnl_form.setLayout(new GridLayout(form_elements.size()+1, 2, 4,4));
        pnl_form.setBackground(Constants.backgroundColor);
        for (String key : form_elements.keySet()) {
            JLabel lbl = new JLabel(key);
            lbl.setForeground(Constants.textColor);
            lbl.setFont(new Font("Arial", Font.BOLD, 16));
            pnl_form.add(lbl);
            pnl_form.add(form_elements.get(key));
        }
        this.add(pnl_form, BorderLayout.CENTER);
        setUpButtons();
    }

    public String getFormType() {
        return formType;
    }

}
