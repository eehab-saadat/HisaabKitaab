package Views.components;

import Common.Constants;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {
    public int cornerRadius;

    public RoundedButton(String text) {
        super(text);
        cornerRadius = 20;
        setBackground(Constants.textColor);  // Background color
        setForeground(Constants.backgroundColor);  // Text color
        setPreferredSize(new Dimension(130, 40));  // Size of the button
        setFont(new Font("Arial", Font.BOLD, 18));  // Font of the text
        setContentAreaFilled(false);  // Make sure the area is transparent
        setFocusPainted(false);  // Remove the focus border
        setBorderPainted(false);  // Remove the border
    }

    public void setBackGroundColor(Color color) {
        // set the background color of the button
        setBackground(color);
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Paint the background
        Graphics2D g2 = (Graphics2D) g.create();

        // Enable anti-aliasing for smooth edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw the button background
        if (getModel().isPressed()) {
            g2.setColor(new Color(220, 220, 220));  // Pressed color
        } else if (getModel().isRollover()) {
            g2.setColor(new Color(240, 240, 240));  // Hover color
        } else {
            g2.setColor(new Color(255, 255, 255));  // Default color
        }

        // Draw the rounded background
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

        // Dispose the graphics object
        g2.dispose();

        // Call the superclass to handle the text drawing (this will draw the text automatically)
        super.paintComponent(g);
    }
}
