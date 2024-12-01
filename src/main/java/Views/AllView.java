package Views;

import Common.*;
import Views.components.MainPanel;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

public class AllView extends JPanel {

    JPanel lastLinePanel;
    JTable table;
    DefaultTableModel tableModel;
    JButton back, add;
    JTextField searchBar;

    ArrayList<ArrayList<String>> data;
    ArrayList<ArrayList<String>> original;
    String[] columnNames;
    String type;

    public AllView(ArrayList<ArrayList<String>> data, String[] columnNames) {
        this.data = data;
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

        searchBar = new JTextField();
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
                String text = searchBar.getText();
                data.clear();
                for (ArrayList<String> row : original) {
                    for (String cell : row) {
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

        lastLinePanel = new JPanel();
        lastLinePanel.setMaximumSize(new Dimension(500, 50));
        lastLinePanel.add(back);
        if(!type.equals("tariffTax") && !type.equals("billingInfo")) {
            lastLinePanel.add(Box.createRigidArea(new Dimension(1, 0)));
            lastLinePanel.add(add);
        }

        createTable();
    }

    private void createTable() {
        data.sort(Comparator.comparing(a -> a.get(0)));

        // Create the table model and table
        tableModel = new DefaultTableModel(
                data.stream().map(u -> u.toArray(new String[0])).toArray(String[][]::new),
                columnNames
        );

        // Create a new JTable instance
        table = new JTable(tableModel);

        // Set up button renderers and editors
        setupButtonRenderersAndEditors();

        // Create and set up scroll pane for the table
        JScrollPane scrollPane = new JScrollPane(table);

        removeAll();
        add(searchBar);
        add(Box.createRigidArea(new Dimension(0, 20)));
        add(scrollPane);
        add(Box.createRigidArea(new Dimension(0, 20)));
        add(lastLinePanel);

        // Refresh the main panel
        revalidate();
        repaint();
    }

    private void setupButtonRenderersAndEditors() {
        if(type == "tariffTax" || type == "NADRADB"){}
        else{
            table.getColumn("Delete").setCellRenderer(new ButtonRenderer("Delete"));
            table.getColumn("Delete").setCellEditor(new ButtonEditor(new JCheckBox(), table, "Delete"));
        }
        table.getColumn("Edit").setCellRenderer(new ButtonRenderer("Edit"));
        table.getColumn("Edit").setCellEditor(new ButtonEditor(new JCheckBox(), table, "Edit"));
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
            setBackground(Constants.backgroundColor);
            setBorder(BorderFactory.createLineBorder(Constants.textColor, 2));
            setForeground(Constants.textColor);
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
