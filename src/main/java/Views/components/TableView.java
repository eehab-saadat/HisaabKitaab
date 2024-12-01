package Views.components;

import Common.*;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

public class TableView extends JPanel {

    JPanel lastLinePanel;
    static CustomJTable table;
    DefaultTableModel tableModel;
    JButton back, add;
    RoundedTextField searchBar;
    CustomJScrollPane scrollPane;

    ArrayList<ArrayList<String>> data;
    ArrayList<ArrayList<String>> original;
    String[] columnNames;
    String type;

    public TableView(ArrayList<?> objects, String[] columnNames, boolean isSearchable) {
        data = new ArrayList<>();
        for(Object object:objects){
            String[] arr = object.toString().split(",");
            ArrayList<String> row = new ArrayList<>();
            for(String s:arr){
                row.add(s);
            }
            data.add(row);
        }
        setBackground(Constants.backgroundColor);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        this.data = data;
        original = new ArrayList<>(data);
        this.columnNames = columnNames;

        back = new JButton("Back");
        back.setMaximumSize(new Dimension(200, 35));
        back.setPreferredSize(new Dimension(200, 35));
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            }
        });
        add = new JButton("Add");
        add.setMaximumSize(new Dimension(200, 35));
        add.setPreferredSize(new Dimension(200, 35));
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            }
        });

        searchBar = new RoundedTextField();
        searchBar.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                onTextChange();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                onTextChange();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                onTextChange();
            }

            private void onTextChange() {
                String text = searchBar.getText().toLowerCase();
                data.clear();
                for (ArrayList<String> row : original) {
                    for (String cell : row) {
                        cell = cell.toLowerCase();
                        if (cell.contains(text)) {
                            data.add(row);
                            break;
                        }
                    }
                }
                refreshTable(data);
                revalidate();
                repaint();
                searchBar.requestFocusInWindow();
            }
        });

        createTable();
    }

    public static ArrayList<ArrayList<String>> getTableData() {
        // Get data from the table
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        int rows = model.getRowCount();
        int cols = model.getColumnCount();
        ArrayList<ArrayList<String>> returnData = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            ArrayList<String> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                row.add(model.getValueAt(i, j).toString());
            }
            returnData.add(row);

        }
        return returnData;
    }

    private void createTable() {
        data.sort(Comparator.comparing(a -> a.get(0)));

        // Create the table model and table
        tableModel = new DefaultTableModel(
                data.stream().map(u -> u.toArray(new String[0])).toArray(String[][]::new),
                columnNames
        );

        // Create a new JTable instance
        table = new CustomJTable(tableModel);

        // Set up button renderers and editors
        setupButtonRenderersAndEditors();

        // Create and set up scroll pane for the table
        scrollPane = new CustomJScrollPane(table);

        ImageIcon searchIcon = new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource(Constants.getPath("/images/search.png")))).getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        JPanel searchBarPanel = new JPanel();
        searchBarPanel.setLayout(new BoxLayout(searchBarPanel, BoxLayout.X_AXIS));
        searchBarPanel.add(searchBar);
        searchBarPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        searchBarPanel.add(new JLabel(searchIcon));
        searchBarPanel.setBackground(Constants.backgroundColor);


        removeAll();


        add(searchBarPanel);
        add(Box.createRigidArea(new Dimension(0, 20)));
        add(scrollPane);



        // Refresh the main panel
        revalidate();
        repaint();
    }

    private void setupButtonRenderersAndEditors() {
        table.getColumn("Delete").setCellRenderer(new ButtonRenderer("Delete"));
        table.getColumn("Delete").setCellEditor(new ButtonEditor(new JCheckBox(), table, "Delete"));
    }

    // Example of how you can call refreshTable after delete or add operations
    public void refreshTable(ArrayList<ArrayList<String>> newData) {
        this.data = newData; // Update the data
        createTable(); // Recreate the table with the new data
    }

    class ButtonRenderer extends JButton implements TableCellRenderer {

        String label;

        public ButtonRenderer(String label) {
            setOpaque(true);
            setBackground(Constants.textColor);
            setBorder(BorderFactory.createLineBorder(Constants.backgroundColor, 2));
            setForeground(Constants.backgroundColor);
            this.label = label;
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            setText(label);
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean isPushed;

        public ButtonEditor(JCheckBox checkBox, JTable table, String label) {
            super(checkBox);
            this.label = label;
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    fireEditingStopped();
                }
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            button.setText(label);
            isPushed = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                int row = getRow();
                if (label.equals("Edit")) {

                } else if (label.equals("Delete")) {

                }
            }
            return label;
        }


        private int getRow() {
            return table.getEditingRow(); // Return current row being edited
        }


        @Override
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }

}
