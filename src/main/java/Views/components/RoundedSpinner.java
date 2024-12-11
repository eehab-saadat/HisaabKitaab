package Views.components;

import Common.Constants;

import javax.swing.*;
import javax.swing.plaf.basic.BasicSpinnerUI;
import java.awt.*;

public class RoundedSpinner extends JSpinner {

    // Variables for color customization
    private Color backgroundColor = Constants.textColor; // Default background color
    private Color borderColor = Constants.textColor; // Default border color
    private Color textColor = Constants.backgroundColor; // Default text color
    private Color buttonBackgroundColor = Constants.textColor; // Default button background color
    private Color buttonTextColor = Constants.backgroundColor; // Default button text color

    public RoundedSpinner() {
        super();
        setUI(new RoundedSpinnerUI(this));
        initialize();
    }

    public RoundedSpinner(SpinnerModel model) {
        super(model);
        setUI(new RoundedSpinnerUI(this));
        initialize();
    }

    private void initialize() {
        setBackground(backgroundColor);
        setForeground(textColor);
        setFont(new Font("Arial", Font.PLAIN, 16));
        setPreferredSize(new Dimension(200, 40));
        setMaximumSize(new Dimension(200, 40));
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        setOpaque(false);
    }

    public void setColors(Color backgroundColor, Color borderColor, Color textColor, Color buttonBackgroundColor, Color buttonTextColor) {
        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;
        this.textColor = textColor;
        this.buttonBackgroundColor = buttonBackgroundColor;
        this.buttonTextColor = buttonTextColor;
        repaint();
    }

    static class RoundedSpinnerUI extends BasicSpinnerUI {
        private final RoundedSpinner spinner;

        public RoundedSpinnerUI(RoundedSpinner spinner) {
            this.spinner = spinner;
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Paint background with rounded left side
            g2.setColor(spinner.backgroundColor);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 20, 20);
            g2.fillRect(c.getWidth() / 2, 0, c.getWidth() / 2, c.getHeight()); // Square right side

            // Paint border with rounded left side
            g2.setColor(spinner.borderColor);
            g2.drawRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 20, 20);
            g2.drawRect(c.getWidth() / 2, 0, c.getWidth() / 2 - 1, c.getHeight() - 1);

            super.paint(g, c);
        }

        @Override
        protected Component createNextButton() {
            JButton nextButton = new JButton("▲");
            styleButton(nextButton);
            nextButton.addActionListener(e -> {try{
                spinner.setValue(spinner.getNextValue());
            }catch(Exception ex) {}}); // Decrement value // Increment value
            return nextButton;
        }

        @Override
        protected Component createPreviousButton() {
            JButton prevButton = new JButton("▼");
            styleButton(prevButton);
            prevButton.addActionListener(e -> {try{
                spinner.setValue(spinner.getPreviousValue());
            }catch(Exception ex) {}}); // Decrement value
            return prevButton;
        }


        private void styleButton(JButton button) {
            button.setBorder(BorderFactory.createEmptyBorder());
            button.setContentAreaFilled(false);
            button.setForeground(spinner.buttonTextColor);
            button.setFont(new Font("Arial", Font.BOLD, 12));
            button.setBackground(spinner.buttonBackgroundColor);
        }

        @Override
        protected JComponent createEditor() {
            JComponent editor = super.createEditor();
            if (editor instanceof DefaultEditor) {
                JFormattedTextField textField = ((DefaultEditor) editor).getTextField();
                textField.setBackground(spinner.backgroundColor); // Set text field background
                textField.setForeground(spinner.textColor);      // Set text field text color
                textField.setFont(new Font("Arial", Font.PLAIN, 16));
                textField.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                textField.setOpaque(false);                      // Ensure transparency matches parent
            }
            return editor;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Custom Rounded JSpinner");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.setLayout(new FlowLayout());

            SpinnerModel model = new SpinnerNumberModel(1, 0, 100, 1);
            RoundedSpinner spinner = new RoundedSpinner(model);

            // Set custom colors
            spinner.setColors(
                    new Color(255, 255, 255),  // Background color
                    new Color(100, 100, 100), // Border color
                    new Color(0, 0, 0),       // Text color
                    new Color(200, 200, 200), // Button background color
                    new Color(50, 50, 50)     // Button text color
            );

            frame.add(spinner);
            frame.getContentPane().setBackground(new Color(240, 240, 240));
            frame.setVisible(true);
        });
    }
}
