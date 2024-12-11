package Views;

import Common.Constants;
import Models.Employee;
import Services.EmployeeManager;
import Services.utils.FileManager;
import Views.components.*;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends MainFrame {

    private JPanel loginPanel;
    private JLabel loginLabel, usernameLabel, passwordLabel, roleLabel;
    private RoundedTextField usernameField;
    private RoundedPasswordField passwordField;

    EmployeeManager employeeManager = new EmployeeManager();

    public LoginPage() {

        // Initialize and add the login panel
        loginPanel = createLoginPanel();
        add(loginPanel);

        loginPanel.setVisible(true);
        setVisible(true);
    }

    private JPanel createLoginPanel() {
        // Main Panel
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Constants.backgroundColor);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 250, 0, 200));

        // Left Panel: Login Form
        JPanel loginFormPanel = new JPanel(new BorderLayout());
        loginFormPanel.setBackground(Constants.backgroundColor);
        loginFormPanel.setPreferredSize(new Dimension(300, 500));
        loginFormPanel.setMaximumSize(new Dimension(300, 500));
        loginFormPanel.setBorder(BorderFactory.createEmptyBorder(180, 0, 180, 0));

        // Login Label
        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        labelPanel.setBackground(Constants.backgroundColor);
        loginLabel = new JLabel("Login");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 50));
        loginLabel.setForeground(Constants.textColor);
        labelPanel.add(loginLabel);
        loginFormPanel.add(labelPanel, BorderLayout.NORTH);

        // Center Panel for Fields
        JPanel allFieldsPanel = new JPanel();
        allFieldsPanel.setBackground(Constants.backgroundColor);
        allFieldsPanel.setLayout(new BoxLayout(allFieldsPanel, BoxLayout.Y_AXIS));
        allFieldsPanel.setBorder(BorderFactory.createEmptyBorder(45, 0, 45, 0));

        // Username
        usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        usernameLabel.setForeground(Constants.textColor);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        allFieldsPanel.add(usernameLabel);
        allFieldsPanel.add(Box.createVerticalStrut(5));

        usernameField = new RoundedTextField(600, 40);
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        allFieldsPanel.add(usernameField);
        allFieldsPanel.add(Box.createVerticalStrut(20));

        // Password
        passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordLabel.setForeground(Constants.textColor);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        allFieldsPanel.add(passwordLabel);
        allFieldsPanel.add(Box.createVerticalStrut(5));

        passwordField = new RoundedPasswordField(600, 40);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        allFieldsPanel.add(passwordField);

        // Role Selection (ComboBox)
        allFieldsPanel.add(Box.createVerticalStrut(20));

        roleLabel = new JLabel("Role");
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        roleLabel.setForeground(Constants.textColor);
        roleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        allFieldsPanel.add(roleLabel);
        allFieldsPanel.add(Box.createVerticalStrut(5));

        RoundedComboBox<String> comboBox = new RoundedComboBox<>();
        comboBox.addItem("Super Admin");
        comboBox.addItem("Branch Manager");
        comboBox.addItem("Cashier");
        comboBox.addItem("Data Logger");

        comboBox.setPreferredSize(new Dimension(600, 40));
        comboBox.setMaximumSize(new Dimension(600, 40));
        comboBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        allFieldsPanel.add(comboBox);

        loginFormPanel.add(allFieldsPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.setPreferredSize(new Dimension(400, 40));
        buttonPanel.setBackground(Constants.backgroundColor);
        RoundedButton clearButton = new RoundedButton("Clear");
        RoundedButton loginButton = new RoundedButton("Log In");
        buttonPanel.add(clearButton, BorderLayout.WEST);
        buttonPanel.add(loginButton, BorderLayout.EAST);

        clearButton.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            String role = (String) comboBox.getSelectedItem();
            char roleChar = role.charAt(0);

            if ("Super Admin".equals(role)) {
                if(username.equals("super") && password.equals("Super_123")){
                    new SuperAdminDashboard(null);
                    dispose();
                    return;
                }
                else{
                    CustomPopup.showPopup(this,  "Invalid Credentials", "OK", true);
                    return;
                }
            }

            Employee emp = employeeManager.login(username, password, roleChar);
            if(emp == null) {
                CustomPopup.showPopup(this,  "Invalid Credentials", "OK", true);
                return;
            } else {// start a thread for putting data from files to the remote SQL database
                new Thread(FileManager::push).start();
            }

            if ("Branch Manager".equals(role)) {
                new BranchManagerDashboard(emp);
                dispose();
            } else if ("Cashier".equals(role)) {
                new CashierDashboard(emp);
                dispose();
            } else if ("Data Logger".equals(role)) {
                new DataLoggerDashboard(emp);
                dispose();
            }
        });

        loginFormPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Right Panel: Logo
        JPanel logoPanel = new JPanel(new BorderLayout());
        logoPanel.setBackground(Constants.backgroundColor);
        JLabel logoLabel = new JLabel();
        logoLabel.setIcon(new ImageIcon("src/main/resources/images/splash-screen-logo-dark.png"));
        logoPanel.add(logoLabel, BorderLayout.CENTER);

        panel.add(loginFormPanel, BorderLayout.WEST);
        panel.add(logoPanel, BorderLayout.EAST);

        return panel;
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
