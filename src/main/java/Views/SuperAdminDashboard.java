package Views;

import Views.components.MainFrame;
import Views.components.MainPanel;

public class SuperAdminDashboard {
    public SuperAdminDashboard() {
        MainFrame mainFrame = new MainFrame();
        MainPanel mainPanel = new MainPanel(mainFrame);
        mainFrame.setPanel(mainPanel);
    }
}
