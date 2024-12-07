package Views.components;

import Common.Constants;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxEditor;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.util.ArrayList;

public class RoundedTextField extends JTextField {
    private final int cornerRadius;

    public RoundedTextField() {
        super();
        cornerRadius = 20;

        // Set preferred size based on provided width and height
        setPreferredSize(new Dimension(400, 40));
        setMaximumSize(new Dimension(400, 40));
        setFont(new Font("Arial", Font.PLAIN, 18));
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setBackground(Constants.fadedColor);
        setForeground(Constants.textColor);
        setOpaque(false);
    }

    public RoundedTextField(int width, int height) {
        this();
        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fill the background with a rounded rectangle
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

        // Paint the text field's text and caret
        super.paintComponent(g2);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw a border with rounded corners
        g2.setColor(Constants.fadedColor);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, cornerRadius, cornerRadius);
        g2.dispose();
    }
}