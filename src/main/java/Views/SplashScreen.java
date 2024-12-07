package Views;

import Common.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class SplashScreen extends JFrame {

    public SplashScreen() {
        setUndecorated(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.setBackground(Constants.backgroundColor); // Match background color

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setPreferredSize(new Dimension(600, 600)); // Fixed size
        mainPanel.setBackground(Constants.backgroundColor);

        try {
            BufferedImage logoImage = ImageIO.read(new File("src/main/resources/images/splash-screen-logo-dark.png"));
            JLabel logoLabel = new JLabel(new ImageIcon(logoImage));
            mainPanel.add(logoLabel, BorderLayout.CENTER);
        } catch (IOException e) {
            e.printStackTrace();
            JLabel logoLabel = new JLabel("Logo Missing");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 18));
            logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
            mainPanel.add(logoLabel, BorderLayout.CENTER);
        }

        JProgressBar progressBar = new JProgressBar(0, 1000);
        progressBar.setPreferredSize(new Dimension(400, 5));
        progressBar.setBackground(Constants.secondaryColor);
        progressBar.setForeground(Constants.textColor);
        progressBar.setBorderPainted(false);
        mainPanel.add(progressBar, BorderLayout.SOUTH);

        wrapperPanel.add(mainPanel);

        add(wrapperPanel, BorderLayout.CENTER);

        setVisible(true);

        for (int i = 0; i <= 1000; i++) {
            try {
                Thread.sleep(3);
                progressBar.setValue(i);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        dispose();
        new LoginPage();
    }

    public static void main(String[] args) {
        new SplashScreen();
    }
}
