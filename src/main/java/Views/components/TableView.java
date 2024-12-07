package Views.components;

import Common.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

public class TableView extends JPanel {

    JPanel lastLinePanel;
    CustomJTable table;
    DefaultTableModel tableModel;
    JButton back, add;
    RoundedTextField searchBar;
    CustomJScrollPane scrollPane;

    ArrayList<ArrayList<String>> data;
    ArrayList<ArrayList<String>> original;
    String[] columnNames;

    boolean isFirstColumnEditable = false;
    boolean isSearchable = false;

    private ArrayList<Integer> filteredIndices = new ArrayList<>();

    ArrayList<ArrayList<String>> editedRows = new ArrayList<>();
    ArrayList<ArrayList<String>> deletedRows = new ArrayList<>();

    public TableView(ArrayList<?> objects, ArrayList<String> columnNamesList, boolean isSearchable, boolean isFirstColumnEditable) {
        data = new ArrayList<>();
        for (Object object : objects) {
            String[] arr = object.toString().split(",");
            ArrayList<String> row = new ArrayList<>();
            for (String s : arr) {
                row.add(s);
            }
            data.add(row);
        }
        columnNames = new String[columnNamesList.size()];
        columnNames = columnNamesList.toArray(columnNames);
        setBackground(Constants.backgroundColor);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        this.data = data;
        original = new ArrayList<>(data);
        this.columnNames = columnNames;
        this.isFirstColumnEditable = isFirstColumnEditable;
        this.isSearchable = isSearchable;

        searchBar = new RoundedTextField();
        searchBar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                handleSearchTextChange();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                handleSearchTextChange();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                handleSearchTextChange();
            }
        });

        createTable();
        System.out.println("jj"+original);
    }

    public ArrayList<ArrayList<String>> getEditedRows() {
        editedRows = new ArrayList<>();

        // Compare each row in 'original' with the current 'data' to identify changes
        for (int i = 0; i < original.size(); i++) {
            ArrayList<String> originalRow = original.get(i);
            ArrayList<String> currentRow = data.get(i);

            System.out.println("ll");
            System.out.println(originalRow);
            System.out.println(currentRow);

            if (!originalRow.equals(currentRow)) {
                editedRows.add(new ArrayList<>(currentRow)); // Add the updated row
            }
        }

        return editedRows;
    }

    public ArrayList<ArrayList<String>> getDeletedRows() {
        return deletedRows;
    }


    private void createTable() {
        data.sort(Comparator.comparing(a -> a.get(0)));

        // Initialize filteredIndices to map directly to the original dataset
        filteredIndices.clear();
        for (int i = 0; i < original.size(); i++) {
            filteredIndices.add(i);
        }

        // Override the DefaultTableModel to make the first column uneditable
        tableModel = new DefaultTableModel(
                data.stream().map(u -> u.toArray(new String[0])).toArray(String[][]::new),
                columnNames
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                if(isFirstColumnEditable){
                    return true;
                }
                else{
                    return column != 0;
                }
            }
        };

        tableModel.addTableModelListener(e -> {
            if (e.getType() == javax.swing.event.TableModelEvent.UPDATE) {
                int row = e.getFirstRow();
                int column = e.getColumn();
                if (row >= 0 && row < original.size() && column > 0) { // Skip updates for the first column
                    ArrayList<String> dataRow = original.get(row);
                    if (column < dataRow.size()) {
                        String newValue = (String) tableModel.getValueAt(row, column);
                        dataRow.set(column, newValue);

                        if (!filteredIndices.isEmpty() && row < filteredIndices.size()) {
                            int originalIndex = filteredIndices.get(row);
                            if (originalIndex >= 0 && originalIndex < original.size()) {
                                ArrayList<String> originalRow = original.get(originalIndex);
                                originalRow.set(column, newValue);
                            }
                        }
                    }
                    handleSearchTextChange();
                }
            }
        });

        table = new CustomJTable(tableModel);
        setupButtonRenderersAndEditors();
        scrollPane = new CustomJScrollPane(table);

        ImageIcon searchIcon = new ImageIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource(Constants.getPath("/images/search.png")))).getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        JPanel searchBarPanel = new JPanel();
        searchBarPanel.setLayout(new BoxLayout(searchBarPanel, BoxLayout.X_AXIS));
        searchBarPanel.add(searchBar);
        searchBarPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        searchBarPanel.add(new JLabel(searchIcon));
        searchBarPanel.setBackground(Constants.backgroundColor);

        removeAll();
        if (isSearchable){
            add(searchBarPanel);
            add(Box.createRigidArea(new Dimension(0, 20)));
        }
        add(scrollPane);

        revalidate();
        repaint();
    }


    private void setupButtonRenderersAndEditors() {
        try {
            table.getColumn("").setCellRenderer(new ButtonRenderer("Delete"));
            table.getColumn("").setCellEditor(new ButtonEditor(new JCheckBox(), table, "Delete"));
        } catch(Exception e){

        }
    }

    public void refreshTable(ArrayList<ArrayList<String>> newData) {
        this.data = newData;
        createTable();
    }

    private void handleSearchTextChange() {
        String text = searchBar.getText().toLowerCase();
        data.clear();
        filteredIndices.clear();

        for (int i = 0; i < original.size(); i++) {
            ArrayList<String> row = original.get(i);
            if (row.stream().anyMatch(cell -> cell.toLowerCase().contains(text))) {
                data.add(new ArrayList<>(row));
                filteredIndices.add(i);
            }
        }
        refreshTable(data);
    }

    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer(String label) {
            setOpaque(true);
            setBackground(Constants.textColor);
            setBorder(BorderFactory.createLineBorder(Constants.backgroundColor, 2));
            setForeground(Constants.backgroundColor);
            setText(label);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private int clickedRow = -1; // To track the clicked row

        public ButtonEditor(JCheckBox checkBox, JTable table, String label) {
            super(checkBox);
            button = new JButton(label);
            button.setOpaque(true);
            button.addActionListener(e -> {
                if (clickedRow >= 0 && clickedRow < filteredIndices.size()) {
                    handleDeleteAction(table, clickedRow);
                }
                fireEditingStopped(); // End editing after handling the delete action
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            clickedRow = row; // Capture the clicked row here
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return button.getText();
        }

        @Override
        public boolean stopCellEditing() {
            clickedRow = -1; // Reset clickedRow when editing stops
            return super.stopCellEditing();
        }

        private void handleDeleteAction(JTable table, int row) {
            if (row >= 0 && row < filteredIndices.size()) {
                int originalIndex = filteredIndices.get(row);

                // Add the deleted row to the deletedRows list
                if (originalIndex >= 0 && originalIndex < original.size()) {
                    deletedRows.add(original.get(originalIndex));
                    original.remove(originalIndex);

                    // Update the filteredIndices list
                    filteredIndices.remove(row);

                    // Rebuild the filteredIndices to account for index shifts
                    for (int i = 0; i < filteredIndices.size(); i++) {
                        if (filteredIndices.get(i) > originalIndex) {
                            filteredIndices.set(i, filteredIndices.get(i) - 1);
                        }
                    }

                    // Refresh the filtered data
                    handleSearchTextChange();
                }
            }
        }
    }


}
