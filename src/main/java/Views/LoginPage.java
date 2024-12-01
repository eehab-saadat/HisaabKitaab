package Views;

import Common.Constants;
import Views.components.*;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;


public class LoginPage extends JPanel {

    JPanel loginPanel;
    JLabel loginLabel, usernameLabel, passwordLabel, roleLabel; // Added roleLabel
    RoundedTextField usernameField;
    RoundedPasswordField passwordField;

    public LoginPage() {
        setBackground(Constants.backgroundColor);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(0, 250, 0, 200));

        // Left Panel: Login Form
        loginPanel = new JPanel(new BorderLayout());
        loginPanel.setBackground(Constants.backgroundColor);
        loginPanel.setPreferredSize(new Dimension(300, 500));
        loginPanel.setMaximumSize(new Dimension(300, 500));
        loginPanel.setBorder(BorderFactory.createEmptyBorder(180, 0, 180, 0));

        // Panel to center-align the login label
        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        labelPanel.setBackground(Constants.backgroundColor); // Match background color
        loginLabel = new JLabel("Login");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 50));
        loginLabel.setForeground(Constants.textColor);
        labelPanel.add(loginLabel);

        // Adding labelPanel to the NORTH of loginPanel
        loginPanel.add(labelPanel, BorderLayout.NORTH);

        // Center Panel for fields
        JPanel allFieldsPanel = new JPanel();
        allFieldsPanel.setBackground(Constants.backgroundColor);
        allFieldsPanel.setLayout(new BoxLayout(allFieldsPanel, BoxLayout.Y_AXIS));
        allFieldsPanel.setBorder(BorderFactory.createEmptyBorder(45, 0, 45, 0));

        // Username
        usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        usernameLabel.setForeground(Constants.textColor);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT); // Left alignment
        allFieldsPanel.add(usernameLabel);
        allFieldsPanel.add(Box.createVerticalStrut(5));

        usernameField = new RoundedTextField(600, 40);
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT); // Align the text field
        allFieldsPanel.add(usernameField);
        allFieldsPanel.add(Box.createVerticalStrut(20));

        // Password
        passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordLabel.setForeground(Constants.textColor);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT); // Left alignment
        allFieldsPanel.add(passwordLabel);
        allFieldsPanel.add(Box.createVerticalStrut(5));

        passwordField = new RoundedPasswordField(600, 40);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT); // Align the password field
        allFieldsPanel.add(passwordField);

        // Role Selection (ComboBox)
        allFieldsPanel.add(Box.createVerticalStrut(20));

        roleLabel = new JLabel("Role");
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        roleLabel.setForeground(Constants.textColor);
        roleLabel.setAlignmentX(Component.LEFT_ALIGNMENT); // Left alignment
        allFieldsPanel.add(roleLabel);
        allFieldsPanel.add(Box.createVerticalStrut(5));

        RoundedComboBox<String> comboBox = new RoundedComboBox<>();
        comboBox.addItem("Super Admin");
        comboBox.addItem("Branch Manager");
        comboBox.addItem("Cashier");
        comboBox.addItem("Data Logger");

        comboBox.setPreferredSize(new Dimension(600, 40));
        comboBox.setMaximumSize(new Dimension(600, 40));

        comboBox.setSelectedIndex(2);
        comboBox.setAlignmentX(Component.LEFT_ALIGNMENT); // Align the combo box
        allFieldsPanel.add(comboBox);

        loginPanel.add(allFieldsPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.setPreferredSize(new Dimension(400, 40));
        buttonPanel.setBackground(Constants.backgroundColor);
        RoundedButton backButton = new RoundedButton("Back");
        RoundedButton loginButton = new RoundedButton("Log In");
        buttonPanel.add(backButton, BorderLayout.WEST);
        buttonPanel.add(loginButton, BorderLayout.EAST);

        loginPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Right Panel: Logo
        JPanel logoPanel = new JPanel(new BorderLayout());
        logoPanel.setBackground(Constants.backgroundColor);
        JLabel logoLabel = new JLabel();
        logoLabel.setIcon(new ImageIcon("src/main/resources/images/splash-screen-logo-dark.png")); // Update with your logo path
        logoPanel.add(logoLabel, BorderLayout.CENTER);

        add(loginPanel, BorderLayout.WEST);
        add(logoPanel, BorderLayout.EAST);
    }

    public static void main(String[] args) {
        MainFrame frame = new MainFrame();
        frame.setPanel(new LoginPage());
    }
}

