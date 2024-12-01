package Views.components;
import Common.Constants;

import javax.swing.*;
import java.awt.*;
import java.lang.constant.Constable;

public class CustomButton extends JButton{
    public int cornerRadius;

    public CustomButton(String text) {
        super(text);
        cornerRadius = 20;
        setBackground(Constants.textColor);
        setForeground(Constants.backgroundColor);
        setPreferredSize(new Dimension(130, 40));
        setFont(new Font("Arial", Font.PLAIN, 18));
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Enable anti-aliasing for smoother edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw button background
        if (getModel().isPressed()) {
            g2.setColor(new Color(220, 220, 220)); // Pressed color
        } else if (getModel().isRollover()) {
            g2.setColor(new Color(240, 240, 240)); // Hover color
        } else {
            g2.setColor(new Color(255, 255, 255)); // Default color
        }

        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

        // Draw button text
        g2.setColor(new Color(15, 15, 30)); // Text color
        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(getText());
        int textHeight = fm.getHeight();
        g2.drawString(
                getText(),
                (getWidth() - textWidth) / 2,
                (getHeight() + textHeight) / 2 - fm.getDescent()
        );

        g2.dispose();
        super.paintComponent(g);
    }
}
