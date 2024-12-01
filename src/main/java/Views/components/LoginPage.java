package Views.components;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    public LoginPage() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(15, 15, 30)); // Dark background color

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20); // Spacing between components

        // Left Panel: Login Form
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(15, 15, 30));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel loginLabel = new JLabel("Login");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 36));
        loginLabel.setForeground(Color.WHITE);
        loginLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField usernameField = new JTextField(15);
        usernameField.setPreferredSize(new Dimension(250, 40));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 18));
        usernameField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        usernameField.setBackground(new Color(30, 30, 50));
        usernameField.setForeground(Color.WHITE);

        JTextField passwordField = new JPasswordField(15);
        passwordField.setPreferredSize(new Dimension(250, 40));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        passwordField.setBackground(new Color(30, 30, 50));
        passwordField.setForeground(Color.WHITE);

        JButton backButton = new JButton("Back");
        backButton.setPreferredSize(new Dimension(100, 40));
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(new Color(15, 15, 30));
        backButton.setFocusPainted(false);

        JButton loginButton = new JButton("Log In");
        loginButton.setPreferredSize(new Dimension(100, 40));
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(Color.WHITE);
        loginButton.setForeground(new Color(15, 15, 30));
        loginButton.setFocusPainted(false);

        // Add components to left panel
        leftPanel.add(loginLabel);
        leftPanel.add(Box.createVerticalStrut(20)); // Spacing
        leftPanel.add(new JLabel("Username")).setForeground(Color.WHITE);
        leftPanel.add(usernameField);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(new JLabel("Password")).setForeground(Color.WHITE);
        leftPanel.add(passwordField);
        leftPanel.add(Box.createVerticalStrut(15));

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(15, 15, 30));
        buttonPanel.add(backButton);
        buttonPanel.add(Box.createHorizontalStrut(10)); // Spacing
        buttonPanel.add(loginButton);

        leftPanel.add(buttonPanel);

        // Right Panel: Logo
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(15, 15, 30));

        JLabel logoLabel = new JLabel();
        logoLabel.setIcon(new ImageIcon("src/main/resources/images/logo-dark.png")); // Update with your logo path
        rightPanel.add(logoLabel);

        // Add Panels to Frame
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(leftPanel, gbc);

        gbc.gridx = 1;
        add(rightPanel, gbc);

        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}
