package Views.components;

import Common.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;
import java.awt.*;

public class CustomJTable extends JTable {
    public CustomJTable(Object[][] data, Object[] columnNames) {
        super(data, columnNames);
        init();
    }

    public CustomJTable(int r, int c) {
        super(r, c);
        init();
    }

    public CustomJTable(TableModel tableModel) {
        super(tableModel);
        init();
    }

    public CustomJTable() {
        super();
        init();
    }

    public void init(){
        setBackground(Constants.backgroundColor);
        setForeground(Constants.textColor);
        setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Constants.textColor));
        setGridColor(Constants.textColor);
        setIntercellSpacing(new Dimension(5, 5));
        setSelectionBackground(Constants.fadedColor);
        setSelectionForeground(Constants.textColor);

        getTableHeader().setForeground(Constants.textColor);
        getTableHeader().setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(2, 2, 0, 0, Constants.textColor), BorderFactory.createMatteBorder(0, 0, 2, 0, Constants.backgroundColor)));

        setOpaque(false);
        setRowHeight(30);

        // Set divider color between headers globally
        UIManager.put("TableHeader.cellBorder", BorderFactory.createMatteBorder(0, 0, 0, 2, Constants.textColor)); // Divider on the right

// Set the table header
        JTableHeader header = getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setHorizontalAlignment(JLabel.CENTER);  // Align text to center
                label.setFont(new Font("Arial", Font.BOLD, 14));  // Set font
                label.setForeground(Constants.backgroundColor);  // Set text color
                label.setBackground(Constants.textColor);  // Set background color
                label.setPreferredSize(new Dimension(label.getWidth(), 30));  // Set height
                label.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 2, Constants.textColor)); // Divider color on right side
                return label;
            }
        });

    }
}
