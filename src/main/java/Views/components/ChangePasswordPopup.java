package Views.components;

import Common.Constants;

import javax.swing.*;
import java.awt.*;

public class ChangePasswordPopup extends JDialog {

    private RoundedPasswordField oldPasswordField;
    private RoundedPasswordField newPasswordField;
    private RoundedPasswordField confirmPasswordField;
    private String oldPassword; // This could be fetched from the backend for validation

    public ChangePasswordPopup(Frame owner, String oldPassword) {
        super(owner, true); // Set modal
        this.oldPassword = oldPassword;
        setUndecorated(true); // Remove the title bar
        initComponents(owner);
    }

    private void initComponents(Frame owner) {
        setLayout(new BorderLayout());
        setBackground(Constants.backgroundColor);
        setSize(500, 300);
        setLocationRelativeTo(null);

        // Outer panel with rounded borders
        JPanel outerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        outerPanel.setBackground(Constants.backgroundColor);
        outerPanel.setLayout(new BoxLayout(outerPanel, BoxLayout.Y_AXIS));
        outerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(outerPanel);

        // Add panels for each input
        outerPanel.add(createFieldPanel("Old Password:       ", oldPasswordField = new RoundedPasswordField()));
        outerPanel.add(Box.createRigidArea(new Dimension(0, 20))); // Add spacing

        outerPanel.add(createFieldPanel("New Password:     ", newPasswordField = new RoundedPasswordField()));
        outerPanel.add(Box.createRigidArea(new Dimension(0, 20))); // Add spacing

        outerPanel.add(createFieldPanel("Confirm Password:", confirmPasswordField = new RoundedPasswordField()));
        outerPanel.add(Box.createRigidArea(new Dimension(0, 40))); // Add spacing

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false); // Transparent background

        RoundedButton submitButton = new RoundedButton("Submit");
        submitButton.addActionListener(e -> handleSubmit(owner));
        buttonPanel.add(submitButton);

        RoundedButton cancelButton = new RoundedButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);

        outerPanel.add(buttonPanel);

        // Apply rounded corners to the dialog
        getRootPane().setWindowDecorationStyle(JRootPane.NONE);
        setShape(new java.awt.geom.RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }

    private JPanel createFieldPanel(String labelText, JTextField textField) {
        JPanel fieldPanel = new JPanel();
        fieldPanel.setLayout(new GridBagLayout());
        fieldPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        fieldPanel.setBackground(Constants.backgroundColor);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 0, 10);

        // Label
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setForeground(Constants.textColor);
        label.setPreferredSize(new Dimension(150, 30)); // Set fixed width for labels
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        fieldPanel.add(label, gbc);

        // TextField
        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
        fieldPanel.add(textField, gbc);

        return fieldPanel;
    }

    private void handleSubmit(Frame owner) {
        String oldPasswordInput = oldPasswordField.getText();
        String newPasswordInput = newPasswordField.getText();
        String confirmPasswordInput = confirmPasswordField.getText();

        if (!oldPasswordInput.equals(oldPassword)) {
            CustomPopup.showPopup(owner, "Old password is incorrect!", "OK", true);
            return;
        }

        if (newPasswordInput.isEmpty() || confirmPasswordInput.isEmpty()) {
            CustomPopup.showPopup(owner, "Please fill in all fields!", "OK", true);
            return;
        }

        if (!newPasswordInput.equals(confirmPasswordInput)) {
            CustomPopup.showPopup(owner, "Passwords do not match!", "OK", true);
            return;
        }

        // Add logic to update the password (e.g., call a service or backend API)
        CustomPopup.showPopup(owner, "Password changed successfully!", "OK", false);
        dispose();
    }

    public static void showChangePasswordPopup(Frame owner, String oldPassword) {
        ChangePasswordPopup popup = new ChangePasswordPopup(owner, oldPassword);
        popup.setVisible(true);
    }

    public static void main(String[] args) {
        ChangePasswordPopup.showChangePasswordPopup(null, Constants.DEFAULT_PASSWORD);
    }
}
