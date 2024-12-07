package Views.components;

import Common.Constants;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;

public class RoundedComboBox<E> extends JComboBox<E> {

    public RoundedComboBox() {
        super();
        setUI(new RoundedComboBoxUI());
        setBackground(Constants.backgroundColor);
        setForeground(Constants.backgroundColor);
        setFont(new Font("Arial", Font.PLAIN, 16));
        setPreferredSize(new Dimension(200, 40));
        setMaximumSize(new Dimension(200, 40));
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        //setOpaque(false);
    }

    public RoundedComboBox(E[] items) {
        super(items);
        setUI(new RoundedComboBoxUI());
        setBackground(Constants.backgroundColor);
        setForeground(Constants.backgroundColor);
        setFont(new Font("Arial", Font.PLAIN, 16));
        setPreferredSize(new Dimension(200, 40));
        setMaximumSize(new Dimension(200, 40));
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        //setOpaque(false);
    }

    public static class RoundedComboBoxUI extends BasicComboBoxUI {
        @Override
        protected JButton createArrowButton() {
            JButton arrowButton = new JButton("▼");
            arrowButton.setBorder(BorderFactory.createEmptyBorder());
            arrowButton.setContentAreaFilled(false);
            arrowButton.setForeground(Constants.backgroundColor);
            arrowButton.setFont(new Font("Arial", Font.BOLD, 12));
            arrowButton.setBackground(Constants.fadedColor);
            return arrowButton;
        }

        @Override
        public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Constants.backgroundColor); // Highlight background color for the selected item
            g2.fillRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 20, 20);
        }

        @Override
        public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Constants.textColor); // Text color for selected item in field currently
            FontMetrics fm = g2.getFontMetrics();
            String text = getDisplayValue();
            int textX = bounds.x + 10; // Add padding to the left
            int textY = bounds.y + ((bounds.height - fm.getHeight()) / 2) + fm.getAscent();
            g2.drawString(text, textX, textY);
        }

        private String getDisplayValue() {
            Object selectedItem = comboBox.getSelectedItem();
            return selectedItem == null ? "" : selectedItem.toString();
        }

        @Override
        protected ListCellRenderer<Object> createRenderer() {
            return (list, value, index, isSelected, cellHasFocus) -> {
                JLabel label = new JLabel(value.toString());
                label.setFont(new Font("Arial", Font.PLAIN, 16));
                label.setOpaque(true);
                if (isSelected) {
                    label.setBackground(Constants.fadedColor); // Background for dropdown
                    label.setForeground(Constants.backgroundColor);
                } else {
                    label.setBackground(Constants.backgroundColor); // Highlight background for dropdown item
                    label.setForeground(Constants.textColor);
                }
                label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                return label;
            };
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Paint rounded background
            g2.setColor(Constants.fadedColor); // ComboBox background color
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 20, 20);


            super.paint(g2, c);
        }
    }

    public void setWidth(int width) {
        Dimension size = new Dimension(width, getPreferredSize().height);
        setPreferredSize(size);
        setMaximumSize(size);
        setMinimumSize(size);
        revalidate();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Custom Rounded JComboBox");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        String[] items = {"Option 1", "Option 2", "Option 3", "Option 4"};
        RoundedComboBox<String> comboBox = new RoundedComboBox<>();
        comboBox.setModel(new DefaultComboBoxModel<>(items));

        frame.add(comboBox);
        comboBox.setBackground(Constants.backgroundColor);
        comboBox.setOpaque(true);
        //frame.getContentPane().setBackground(Constants.backgroundColor);
        frame.setVisible(true);
    }
}
