package Views.components;

import Common.Constants;

import javax.swing.*;
import java.awt.*;

public class CustomPopup extends JDialog {

    Color backgroundColor = Constants.backgroundColor;
    Color textColor = Constants.textColor;

    public CustomPopup(Frame owner, String message, String buttonText) {
        super(owner, true); // Set modal
        setUndecorated(true); // Remove the title bar
        initComponents(message, buttonText);
    }

    public CustomPopup(Frame owner, String message, String buttonText, boolean isError) {
        super(owner, true); // Set modal
        setUndecorated(true); // Remove the title bar
        if (isError) {
            backgroundColor = Constants.errorColor;
        } else {
            backgroundColor = Constants.successColor;
            textColor = Constants.backgroundColor;
        }
        initComponents(message, buttonText);
    }

    private void initComponents(String message, String buttonText) {
        setLayout(new BorderLayout());
        setBackground(backgroundColor);
        setSize(400, 200);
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
        outerPanel.setBackground(backgroundColor);
        outerPanel.setLayout(new BorderLayout());
        outerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(outerPanel);

        // Message Label
        JLabel messageLabel = new JLabel("<html><div style='text-align: center; word-wrap: break-word; width: 280px;'>" + message + "</div></html>", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 20));
        messageLabel.setForeground(textColor);
        outerPanel.add(messageLabel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false); // Transparent background

        RoundedButton okButton = new RoundedButton(buttonText);
        okButton.addActionListener(e -> dispose());
        buttonPanel.add(okButton);

        outerPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Apply rounded corners to the dialog
        getRootPane().setWindowDecorationStyle(JRootPane.NONE);
        setShape(new java.awt.geom.RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }

    public static void showPopup(Frame owner, String message, String buttonText, boolean isError) {
        CustomPopup popup = new CustomPopup(owner, message, buttonText, isError);
        popup.setVisible(true);
    }
}
