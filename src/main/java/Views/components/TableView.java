package Views.components;

import Common.*;
import Models.Bill;
import Services.BillManager;
import Services.ReceiptManager;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableModel;
import java.awt.*;
import java.util.*;
import java.util.function.Consumer;

public class TableView extends JPanel {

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

    Set<Integer> editedIds = new HashSet<>();
    Set<Integer> deletedIds = new HashSet<>();

    ArrayList<ArrayList<String>> editedRows = new ArrayList<>();

    private Consumer<Integer> delete_callback;

    public TableView(ArrayList<?> objects, ArrayList<String> columnNamesList, boolean isSearchable, boolean isFirstColumnEditable) {
        data = new ArrayList<>();
        if(objects==null){
            objects = new ArrayList<>();
        }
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
    }

    public int getRowCount() {
        return table.getRowCount();
    }

    public void setDeleteButtonCallback(Consumer<Integer> delete_callback) {
        this.delete_callback = delete_callback;
    }

    public ArrayList<ArrayList<String>> getData() {
        return data;
    }

    public ArrayList<ArrayList<String>> getEditedRows() {
        editedRows = new ArrayList<>();

        for(ArrayList<String> arr : original){
            if(editedIds.contains(Integer.parseInt(arr.get(0)))){
                editedRows.add(arr);
            }
        }

        return editedRows;
    }

    public ArrayList<Integer> getDeletedRows() {
        ArrayList<Integer> deletedRows = new ArrayList<>(deletedIds);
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
                if (isFirstColumnEditable) {
                    return true;
                } else {
                    return column != 0;
                }
            }
        };

        tableModel.addTableModelListener(e -> {
            if (e.getType() == javax.swing.event.TableModelEvent.UPDATE) {
                int row = e.getFirstRow();
                int column = e.getColumn();

                if (row >= 0 && column > 0 && row < filteredIndices.size()) {
                    int originalIndex = filteredIndices.get(row);

                    String newValue = (String) tableModel.getValueAt(row, column);
                    ArrayList<String> originalRow = original.get(originalIndex);

                    if (column < originalRow.size()) {
                        originalRow.set(column, newValue);
                        editedIds.add(Integer.parseInt(originalRow.get(0))); // Track edited IDs
                    }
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
        if (isSearchable) {
            add(searchBarPanel);
            add(Box.createRigidArea(new Dimension(0, 20)));
        }
        add(scrollPane);

        revalidate();
        repaint();
    }

    private void setupButtonRenderersAndEditors() {
        try {
            // Set up Delete button
            table.getColumn("").setCellRenderer(new ButtonRenderer("Delete"));
            table.getColumn("").setCellEditor(new ButtonEditor(new JCheckBox(), table, "Delete"));

            // Set up Preview button
            if (Arrays.asList(columnNames).contains("Preview")) {
                table.getColumn("Preview").setCellRenderer(new ButtonRenderer("Preview"));
                table.getColumn("Preview").setCellEditor(new ButtonEditor(new JCheckBox(), table, "Preview"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private ImageIcon getImageFromRowData(ArrayList<String> rowData) {
        int billImageId = Integer.parseInt(rowData.get(0));
        int cashierImageId = Integer.parseInt(rowData.get(1));
        ReceiptManager.generateBill(new Bill(billImageId, cashierImageId, BillManager.getBillItems(billImageId)));
        //ReceiptManager.printReceipt();
        String imagePath = "src/main/java/Storage/receipts/BillReceipt.png";
        try {
            if (imagePath != null && !imagePath.isEmpty()) {
                return new ImageIcon(getClass().getResource(imagePath));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void showImagePopup(ImageIcon image) {
        // Display the image in a popup
        JLabel label = new JLabel(image);
        JScrollPane scrollPane = new JScrollPane(label);
        scrollPane.setPreferredSize(new Dimension(500, 500));
        JOptionPane.showMessageDialog(this, scrollPane, "Image Preview", JOptionPane.PLAIN_MESSAGE);
    }


    public void refreshTable(ArrayList<?> objects) {
        data.clear();
        for (Object object : objects) {
            String[] arr = object.toString().split(",");
            ArrayList<String> row = new ArrayList<>();
            for (String s : arr) {
                row.add(s);
            }
            data.add(row);
        }
        original = new ArrayList<>(data);
        createTable();
    }

    public void refreshTablee(ArrayList<ArrayList<String>> data) {
        this.data = data;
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
        refreshTablee(data);
    }

    public void addRow(ArrayList<String> arr){
        original.add(arr);
        data.add(arr);
        handleSearchTextChange();
    }

    public TableModel getTable() {
        return table.getModel();
    }

    public static class ButtonRenderer extends JButton implements TableCellRenderer {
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

    public class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private final String actionType; // To differentiate between "Delete" and "Preview"
        private int clickedRow = -1; // To track the clicked row

        public ButtonEditor(JCheckBox checkBox, JTable table, String actionType) {
            super(checkBox);
            this.actionType = actionType;
            button = new JButton(actionType);
            button.setOpaque(true);

            button.addActionListener(e -> {
                if (clickedRow >= 0 && clickedRow < filteredIndices.size()) {
                    if ("Delete".equals(actionType)) {
                        handleDeleteAction(table, clickedRow);
                    } else if ("Preview".equals(actionType)) {
                        handlePreviewAction(table, clickedRow);
                    }
                }
                fireEditingStopped(); // End editing after handling the action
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

        private void handlePreviewAction(JTable table, int row) {
            ArrayList<String> rowData = original.get(filteredIndices.get(row));
            ImageIcon image = getImageFromRowData(rowData);
            if (image != null) {
                showImagePopup(image);
            } else {
                System.out.println("null");
                //JOptionPane.showMessageDialog(this, "No image available for preview.", "Preview Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void handleDeleteAction(JTable table, int row) {
            if (row >= 0 && row < filteredIndices.size()) {
                int originalIndex = filteredIndices.get(row);

                // Mark the row as deleted by adding its ID to deletedIds
                deletedIds.add(Integer.parseInt(original.get(originalIndex).get(0)));

                // Remove the row from the original data
                original.remove(originalIndex);

                // Remove the row's mapping from filteredIndices
                filteredIndices.remove(row);

                // Rebuild filteredIndices to reflect shifts in the original list
                for (int i = 0; i < filteredIndices.size(); i++) {
                    if (filteredIndices.get(i) > originalIndex) {
                        filteredIndices.set(i, filteredIndices.get(i) - 1);
                    }
                }

                if (delete_callback != null) {
                    delete_callback.accept(originalIndex);
                }

                // Refresh the table display
                handleSearchTextChange();
            }
        }
    }



}
