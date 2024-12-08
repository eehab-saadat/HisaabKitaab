package Views.components;

import Common.Constants;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class MainFrame extends JFrame {

    public MainFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setVisible(true);
        setBackground(Constants.backgroundColor);
        setResizable(false);

        // Add custom header
        addCustomHeader();
    }

    private void addCustomHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(getWidth(), 50));
        headerPanel.setBackground(Constants.backgroundColor);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setOpaque(false);

        // Close button with image icon
        JLabel closeButton = new JLabel(new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource("/images/close.png"))).getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH)));
        closeButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                System.exit(0);
            }
        });

        // Dismiss button with image icon
        JLabel dismissButton = new JLabel(new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource("/images/minimize.png"))).getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH)));
        dismissButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        dismissButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                setState(Frame.ICONIFIED);
            }
        });
        buttonPanel.add(dismissButton);
        buttonPanel.add(closeButton);

        headerPanel.add(buttonPanel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);
    }

    public void setPanel(JPanel panel) {
        add(panel);
        revalidate();
        repaint();
    }
}
