package Views.components;

import Common.Constants;
import Models.Employee;
import Services.EmployeeManager;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;

public class ChangePasswordPopup extends JDialog {

    private RoundedPasswordField oldPasswordField;
    private RoundedPasswordField newPasswordField;
    private RoundedPasswordField confirmPasswordField;
    private String oldPassword;
    Employee emp;

    public ChangePasswordPopup(Frame owner, String title, Employee emp) {
        super(owner, true); // Set modal
        oldPassword = emp.getPassword();
        this.emp = emp;
        setUndecorated(true); // Remove the title bar
        initComponents(owner, title);
    }

    private void initComponents(Frame owner, String title) {
        setLayout(new BorderLayout());
        setBackground(Constants.backgroundColor);
        setSize(500, 350); // Increased height for title
        setLocationRelativeTo(null);

        // Shadow panel for drop shadow effect
        JPanel shadowPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int shadowGap = 5;
                int x = shadowGap, y = shadowGap, width = getWidth() - 2 * shadowGap, height = getHeight() - 2 * shadowGap;

                g2d.setColor(new Color(0, 0, 0, 50)); // Semi-transparent black
                g2d.fillRoundRect(x, y, width, height, 20, 20);
                g2d.dispose();
            }
        };
        shadowPanel.setOpaque(false);
        shadowPanel.setLayout(new BorderLayout());
        add(shadowPanel);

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
        outerPanel.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(20, Constants.textColor), // Outer rounded border
                BorderFactory.createEmptyBorder(20, 20, 20, 20) // Inner padding
        ));
        shadowPanel.add(outerPanel, BorderLayout.CENTER);

        // Title Panel
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Constants.textColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        outerPanel.add(titleLabel);

        outerPanel.add(Box.createRigidArea(new Dimension(0, 20))); // Add spacing below the title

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

        if(newPasswordInput.equals(Constants.DEFAULT_PASSWORD)){
            CustomPopup.showPopup(owner, "Password cannot be the default password!", "OK", true);
            return;
        }

        try {
            emp.setPassword(newPasswordInput);
        } catch (IllegalArgumentException e) {
            CustomPopup.showPopup(owner, "Password should be 8 characters long", "OK", true);
            return;
        }
        EmployeeManager.updateEmployee((emp));

        // Add logic to update the password (e.g., call a service or backend API)
        CustomPopup.showPopup(owner, "Password changed successfully!", "OK", false);
        dispose();
    }

    public static void showChangePasswordPopup(Frame owner, String title, Employee emp) {
        ChangePasswordPopup popup = new ChangePasswordPopup(owner, title, emp);
        popup.setVisible(true);
    }
}

// RoundedBorder Class
class RoundedBorder extends AbstractBorder {
    private int radius;
    private Color borderColor;

    public RoundedBorder(int radius, Color borderColor) {
        this.radius = radius;
        this.borderColor = borderColor;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(borderColor);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        g2d.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(radius / 2, radius / 2, radius / 2, radius / 2);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.left = insets.right = insets.top = insets.bottom = radius / 2;
        return insets;
    }
}
