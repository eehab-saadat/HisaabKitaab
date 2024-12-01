package Views;

import Common.Constants;
import Models.Branch;
import Views.components.MainFrame;
import Views.components.MainPanel;
import Views.components.RoundedButton;
import Views.components.TableView;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AllObjectsView extends JPanel {
    RoundedButton save;
    public AllObjectsView(String title, ArrayList<?> array, String[] names, boolean isSearchable) {
        setLayout(new BorderLayout());
        setBackground(Constants.backgroundColor);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        TableView tableView = new TableView(array, names, isSearchable);

        tableView.setPreferredSize(new Dimension(Toolkit.getDefaultToolkit().getScreenSize().width, 600));
        tableView.setMaximumSize(new Dimension(Toolkit.getDefaultToolkit().getScreenSize().width, 600));

        save = new RoundedButton("Save");

        save.addActionListener(e -> {
            ArrayList<ArrayList<String>> data = tableView.getTableData();
            ArrayList<String> objectsString = new ArrayList<>();
            for(ArrayList<String> row : data) {
                String line = "";
                boolean hello = true;
                for(String s : row) {
                    if(hello) {
                        line = s;
                        hello = false;
                    } else {
                        line = "," + s;
                    }
                }
                objectsString.add(line);
            }
            System.out.println(objectsString);
        });

        JPanel lastLinePanel = new JPanel();
        lastLinePanel.setBackground(Constants.backgroundColor);
        lastLinePanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        lastLinePanel.add(save);

        add(tableView, BorderLayout.NORTH);
        add(lastLinePanel, BorderLayout.SOUTH);
    }
}
