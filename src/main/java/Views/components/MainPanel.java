package Views.components;

import Common.Constants;
import Models.Employee;
import Views.LoginPage;
import Views.SplashScreen;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Objects;

public class MainPanel extends JPanel {

    int maxWidth = Toolkit.getDefaultToolkit().getScreenSize().width;
    int maxHeight = Toolkit.getDefaultToolkit().getScreenSize().height;

    JPanel headerPanel, logoPanel, hamburgerPanel, sidePanel, rightPanel, overlayPanel, insideContentPanel, insideInsideContentPanel, contentTitlePanel;
    CircularProfilePicture profilePicture;
    ImageIcon logo, hamburger, cross, wifiOn, wifiOff;
    JLabel crossLabel, hamburgerLabel, wifiLabel, contentTitleLabel;
    JLayeredPane contentPanel;
    boolean isSidePanelVisible = false;
    boolean isFirst = true;

    JPanel currentPanel = null;
    JPanel highlightedPanel = null;
    JLabel highlightedLabel = null;
    JPanel firstPanel = null;
    JPanel firstOptionPanel = null;
    JLabel firstOptionLabel = null;
    String firstPanelText = null;

    Employee emp;

    public MainPanel(Frame owner, Employee emp) {
        super(null);
        this.emp = emp;
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
        setBackground(Constants.backgroundColor);

        // HEADER

        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBounds(0, 0, maxWidth, 60);
        headerPanel.setBackground(Constants.backgroundColor);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, Constants.textColor), // Bottom border
                BorderFactory.createEmptyBorder(0, 30, 0, 30) // Padding
        ));

        //// Right Panel

        rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Constants.backgroundColor);
        rightPanel.setPreferredSize(new Dimension(110, 60));

        ////// Profile Picture

        profilePicture = new CircularProfilePicture("src/main/resources/images/defaultProfileImage.png", owner);
        profilePicture.setBackground(Constants.backgroundColor);
        profilePicture.setPreferredSize(new Dimension(50, 50));

        ////// Wifi Logo

        wifiOn = new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource(Constants.getPath("/images/wifi-on.png")))).getImage().getScaledInstance(40, 35, Image.SCALE_SMOOTH));
        wifiOff = new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource(Constants.getPath("/images/wifi-off.png")))).getImage().getScaledInstance(40, 35, Image.SCALE_SMOOTH));

        wifiLabel = new JLabel(wifiOn);

        rightPanel.add(wifiLabel, BorderLayout.WEST);
        rightPanel.add(profilePicture, BorderLayout.EAST);

        //// Logo

        logo = new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource(Constants.getPath("/images/logo.png")))).getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));

        logoPanel = new JPanel();
        logoPanel.setBackground(Constants.backgroundColor);
        logoPanel.setPreferredSize(new Dimension(60, 60));
        logoPanel.add(new JLabel(logo));

        //// Hamburger/Cross Menu

        hamburger =new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource(Constants.getPath("/images/hamburger.png")))).getImage().getScaledInstance(35, 30, Image.SCALE_SMOOTH));

        cross = new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource(Constants.getPath("/images/cross.png")))).getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH));

        crossLabel = new JLabel(cross);

        hamburgerPanel = new JPanel(new BorderLayout());
        hamburgerPanel.setBackground(Constants.backgroundColor);
        hamburgerPanel.setPreferredSize(new Dimension(110, 60));
        hamburgerLabel = new JLabel(hamburger);
        hamburgerPanel.add(hamburgerLabel, BorderLayout.WEST);

        hamburgerLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                toggleSidePanel();
                overlayPanel.setVisible(true);
            }
        });

        crossLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                toggleSidePanel();
                overlayPanel.setVisible(false);
            }
        });

        // SIDE PANEL

        sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setAlignmentY(Component.TOP_ALIGNMENT);
        sidePanel.setBackground(Constants.backgroundColor);
        sidePanel.setBounds(-200, 60, 200, maxHeight - 60); // Initially hidden (off-screen)
        sidePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 2, Constants.textColor), // Right border
                BorderFactory.createEmptyBorder(0, 0, 0, 0) // Padding
        ));

        headerPanel.add(logoPanel, BorderLayout.CENTER);
        headerPanel.add(rightPanel, BorderLayout.EAST);
        headerPanel.add(hamburgerPanel, BorderLayout.WEST);

        // Replace contentPanel with JLayeredPane
        contentPanel = new JLayeredPane();
        contentPanel.setBounds(0, 60, maxWidth, maxHeight - 60);
        contentPanel.setBackground(Constants.backgroundColor);
        contentPanel.setLayout(null); // Absolute layout for JLayeredPane

        contentTitleLabel = new JLabel("");
        contentTitleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        contentTitleLabel.setForeground(Constants.textColor);
        contentTitleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        contentTitleLabel.setPreferredSize(new Dimension(maxWidth, 60));
        contentTitleLabel.setMaximumSize(contentTitleLabel.getPreferredSize());
        contentTitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        contentTitlePanel = new JPanel();
        contentTitlePanel.setLayout(new BorderLayout());
        contentTitlePanel.add(contentTitleLabel, BorderLayout.CENTER);
        contentTitlePanel.setBackground(Constants.backgroundColor);
        contentTitlePanel.setMaximumSize(contentTitlePanel.getPreferredSize());

        insideInsideContentPanel = new JPanel();
        insideInsideContentPanel.setLayout(new BorderLayout());
        insideInsideContentPanel.setBackground(Constants.backgroundColor);

// Base layer for main content
        insideContentPanel = new JPanel();
        insideContentPanel.setLayout(new BoxLayout(insideContentPanel, BoxLayout.Y_AXIS));
        insideContentPanel.setBounds(0, 0, maxWidth, maxHeight - 60);
        insideContentPanel.setBackground(Constants.backgroundColor);

        insideContentPanel.add(contentTitlePanel);
        insideContentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        insideContentPanel.add(insideInsideContentPanel);

// Add insideContentPanel to contentPanel at the default layer
        contentPanel.add(insideContentPanel, JLayeredPane.DEFAULT_LAYER);

// Overlay Panel
        overlayPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(0, 0, 0, 100)); // Semi-transparent black
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        overlayPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                toggleSidePanel();
                overlayPanel.setVisible(false);
            }
        });
        overlayPanel.setBounds(0, 0, maxWidth, maxHeight - 60);
        overlayPanel.setOpaque(false);
        overlayPanel.setVisible(false);

// Add overlayPanel to contentPanel at the popup layer
        contentPanel.add(overlayPanel, JLayeredPane.POPUP_LAYER);

// Handle resizing
        contentPanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                insideContentPanel.setBounds(0, 0, contentPanel.getWidth(), contentPanel.getHeight());
                overlayPanel.setBounds(0, 0, contentPanel.getWidth(), contentPanel.getHeight());
            }
        });


        add(headerPanel);
        add(sidePanel);
        add(contentPanel);
    }

    public void addSideMenuOption(String text, JPanel panel) {
        JPanel temp = new JPanel();
        temp.setLayout(new BoxLayout(temp, BoxLayout.LINE_AXIS));
        temp.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, Constants.textColor),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        temp.setBackground(Constants.backgroundColor);
        temp.setPreferredSize(new Dimension(200, 40));
        temp.setMaximumSize(temp.getPreferredSize());
        JLabel tempLabel = new JLabel(text);
        temp.setFont(new Font("Arial", Font.PLAIN, 20));
        tempLabel.setForeground(Constants.textColor);
        temp.add(tempLabel);

        temp.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (currentPanel == panel) {
                    System.out.println("Already selected");
                    return;
                }
                currentPanel = panel;
                highlightOption(temp, tempLabel);
                setContentAction(text, panel);
            }
        });

        if(isFirst){
            firstPanel = panel;
            firstOptionPanel = temp;
            firstOptionLabel = tempLabel;
            firstPanelText = text;
            isFirst = false;
        }


        sidePanel.add(temp);
        sidePanel.repaint();
        sidePanel.revalidate();
    }

    public void addSideMenuOption(String text, JPanel panel, RefreshTable refreshTable) {
        JPanel temp = new JPanel();
        temp.setLayout(new BoxLayout(temp, BoxLayout.LINE_AXIS));
        temp.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, Constants.textColor),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        temp.setBackground(Constants.backgroundColor);
        temp.setPreferredSize(new Dimension(200, 40));
        temp.setMaximumSize(temp.getPreferredSize());
        JLabel tempLabel = new JLabel(text);
        temp.setFont(new Font("Arial", Font.PLAIN, 20));
        tempLabel.setForeground(Constants.textColor);
        temp.add(tempLabel);

        temp.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (currentPanel == panel) {
                    System.out.println("Already selected");
                    return;
                }
                currentPanel = panel;
                highlightOption(temp, tempLabel);
                setContentAction(text, panel);
                refreshTable.refreshTable();
            }
        });

        if(isFirst){
            firstPanel = panel;
            firstOptionPanel = temp;
            firstOptionLabel = tempLabel;
            firstPanelText = text;
            isFirst = false;
        }


        sidePanel.add(temp);
        sidePanel.repaint();
        sidePanel.revalidate();
    }

    private void highlightOption(JPanel panel, JLabel label) {
        if (highlightedPanel != null) {
            highlightedPanel.setBackground(Constants.backgroundColor);
            highlightedLabel.setForeground(Constants.textColor);
        }
        highlightedPanel = panel;
        highlightedLabel = label;
        highlightedPanel.setBackground(Constants.textColor);
        highlightedLabel.setForeground(Constants.backgroundColor);
    }

    private void setContentAction(String text,JPanel panel) {
        System.out.println("Setting content action");
        insideInsideContentPanel.removeAll();
        insideInsideContentPanel.add(panel, BorderLayout.CENTER);
        contentTitleLabel.setText(text);
        overlayPanel.setVisible(false);
        toggleSidePanel();
        repaint();
        revalidate();
    }


    public void setFirstPanel() {
        if (firstPanel == null || firstOptionPanel == null || firstOptionLabel == null) {
            return; // Safeguard if no first panel is set
        }
        currentPanel = firstPanel; // Set the current panel to the first panel
        highlightOption(firstOptionPanel, firstOptionLabel);

        System.out.println("Setting content action");
        insideInsideContentPanel.removeAll();
        insideInsideContentPanel.add(firstPanel, BorderLayout.CENTER);
        contentTitleLabel.setText(firstPanelText);
        repaint();
        revalidate();
        repaint();
        revalidate();
    }


    private void toggleSidePanel() {
        if (isSidePanelVisible) {
            hamburgerPanel.setEnabled(false);
            new Thread(() -> {
                for (int x = 0; x >= -200; x -= 10) {
                    sidePanel.setBounds(x, 60, 200, maxHeight-60);
                    try {
                        Thread.sleep(10); // For smooth animation
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                isSidePanelVisible = false;
                hamburgerPanel.removeAll();
                hamburgerPanel.add(hamburgerLabel, BorderLayout.WEST);
                hamburgerPanel.repaint();
                hamburgerPanel.revalidate();
            }).start();
        } else {
            new Thread(() -> {
                for (int x = -200; x <= 0; x += 10) {
                    sidePanel.setBounds(x, 60, 200, maxHeight-60);
                    try {
                        Thread.sleep(10); // For smooth animation
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                isSidePanelVisible = true;
                hamburgerPanel.removeAll();
                hamburgerPanel.add(crossLabel, BorderLayout.WEST);
                hamburgerPanel.repaint();
                hamburgerPanel.revalidate();
            }).start();
        }
    }

    class CircularProfilePicture extends JPanel {

        private BufferedImage circularImage;
        private JPopupMenu profileMenu;
        Frame owner;

        public CircularProfilePicture(String imagePath, Frame owner) {
            this.owner = owner;
            try {
                BufferedImage originalImage = ImageIO.read(new File(imagePath));
                originalImage = ImageResizer.resizeImage(originalImage, 50, 50);

                circularImage = createCircularImage(originalImage);

                profileMenu = new JPopupMenu();
                profileMenu.setBackground(Constants.backgroundColor);
                profileMenu.setBorder(BorderFactory.createLineBorder(Constants.textColor, 2));
                JMenuItem logoutMenuItem = new JMenuItem("Logout");
                logoutMenuItem.setBackground(Constants.backgroundColor);
                logoutMenuItem.setForeground(Constants.textColor);
                logoutMenuItem.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(2, 2, 2, 2, Constants.textColor),
                        BorderFactory.createEmptyBorder(10, 10, 10, 10)
                ));
                JMenuItem changePasswordMenuItem = new JMenuItem("Change Password");
                changePasswordMenuItem.setBackground(Constants.backgroundColor);
                changePasswordMenuItem.setForeground(Constants.textColor);
                changePasswordMenuItem.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(2, 2, 2, 2, Constants.textColor),
                        BorderFactory.createEmptyBorder(10, 10, 10, 10)
                ));
                JMenuItem changeModeMenuItem = new JMenuItem("Toggle Mode");
                changeModeMenuItem.setBackground(Constants.backgroundColor);
                changeModeMenuItem.setForeground(Constants.textColor);
                changeModeMenuItem.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(2, 2, 2, 2, Constants.textColor),
                        BorderFactory.createEmptyBorder(10, 10, 10, 10)
                ));

                logoutMenuItem.addActionListener(e -> logout());
                changePasswordMenuItem.addActionListener(e -> changePassword());
                changeModeMenuItem.addActionListener(e -> changeMode());

                profileMenu.add(changePasswordMenuItem);
                profileMenu.add(logoutMenuItem);
                //profileMenu.add(changeModeMenuItem);

                this.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent evt) {
                        if (evt.getButton() == java.awt.event.MouseEvent.BUTTON1) { // Left-click
                            profileMenu.show(evt.getComponent(), evt.getX(), evt.getY());
                        }
                    }
                });
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        private BufferedImage createCircularImage(BufferedImage originalImage) {
            int diameter = Math.min(originalImage.getWidth(), originalImage.getHeight());

            BufferedImage circularImage = new BufferedImage(diameter, diameter, BufferedImage.TYPE_INT_ARGB);

            Graphics2D g2 = circularImage.createGraphics();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Ellipse2D.Double circle = new Ellipse2D.Double(0, 0, diameter, diameter);
            g2.setClip(circle);

            int x = (originalImage.getWidth() - diameter) / 2;
            int y = (originalImage.getHeight() - diameter) / 2;
            g2.drawImage(originalImage, -x, -y, null);

            g2.dispose();
            return circularImage;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (circularImage != null) {
                int x = (getWidth() - circularImage.getWidth()) / 2;
                int y = (getHeight() - circularImage.getHeight()) / 2;
                g.drawImage(circularImage, x, y, null);
            }
        }

        private void logout() {
            new LoginPage();
            owner.dispose();
        }

        private void changePassword() {
            if(emp == null){
                CustomPopup.showPopup(owner, "Super Admin Cannot Change Password", "OK", true);
            }
            else{
                ChangePasswordPopup.showChangePasswordPopup(owner, "Change Password", emp);
            }

        }

        private void changeMode() {
            Constants.toggleColorMode();
            updateColors(owner);
            owner.repaint();
            owner.revalidate();
            repaint();
            revalidate();
        }

        private void updateColors(Component component) {
            if (component instanceof JPanel) {
                component.setBackground(Constants.backgroundColor);
                for (Component child : ((JPanel) component).getComponents()) {
                    updateColors(child); // Recursively update all child components
                }
            } else if (component instanceof JLabel) {
                component.setForeground(Constants.textColor);
            }
        }


        static class ImageResizer {

            public static BufferedImage resizeImage(BufferedImage originalImage, int width, int height) {
                // Multi-step scaling
                BufferedImage tempImage = originalImage;
                int currentWidth = originalImage.getWidth();
                int currentHeight = originalImage.getHeight();

                while (currentWidth > width * 2 || currentHeight > height * 2) {
                    currentWidth /= 2;
                    currentHeight /= 2;
                    tempImage = scale(tempImage, currentWidth, currentHeight, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                }

                // Final scale to target size
                BufferedImage resizedImage = scale(tempImage, width, height, RenderingHints.VALUE_INTERPOLATION_BICUBIC);

                // Apply sharpening filter
                return applySharpeningFilter(resizedImage);
            }

            private static BufferedImage scale(BufferedImage image, int width, int height, Object interpolationHint) {
                BufferedImage scaledImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = scaledImage.createGraphics();
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, interpolationHint);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.drawImage(image, 0, 0, width, height, null);
                g2d.dispose();
                return scaledImage;
            }

            private static BufferedImage applySharpeningFilter(BufferedImage image) {
                // Sharpening kernel
                float[] sharpenKernel = {
                        0f, -1f, 0f,
                        -1f, 5f, -1f,
                        0f, -1f, 0f
                };
                Kernel kernel = new Kernel(3, 3, sharpenKernel);
                ConvolveOp op = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);
                return op.filter(image, null);
            }
        }
    }
}


