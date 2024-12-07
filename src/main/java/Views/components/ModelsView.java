package Views.components;

import Common.Constants;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ModelsView extends JPanel {
    RoundedButton save;
    public ModelsView(String title, ArrayList<?> array, ArrayList<String> names, boolean isSearchable, boolean isFirstColumnEditable) {

        setLayout(new BorderLayout());
        setBackground(Constants.backgroundColor);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));

        ArrayList<String> newNames = new ArrayList<>();
        newNames.addAll(names);
        newNames.add("");

        TableView tableView = new TableView(array, newNames, isSearchable, isFirstColumnEditable);

        tableView.setPreferredSize(new Dimension(Toolkit.getDefaultToolkit().getScreenSize().width, 600));
        tableView.setMaximumSize(new Dimension(Toolkit.getDefaultToolkit().getScreenSize().width, 600));

        save = new RoundedButton("Save");

        save.addActionListener(e -> {
            ArrayList<ArrayList<String>> editedRows = tableView.getEditedRows();
            ArrayList<ArrayList<String>> deletedRows = tableView.getDeletedRows();

            System.out.println(editedRows);
            System.out.println(deletedRows);

            // Update and Delete in DB
        });

        JPanel lastLinePanel = new JPanel();
        lastLinePanel.setBackground(Constants.backgroundColor);
        lastLinePanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        lastLinePanel.add(save);

        add(tableView, BorderLayout.NORTH);
        add(lastLinePanel, BorderLayout.SOUTH);
    }
}