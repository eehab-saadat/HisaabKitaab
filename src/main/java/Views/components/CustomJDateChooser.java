package Views.components;

import Common.Constants;
import com.toedter.calendar.JDateChooser;
import com.toedter.calendar.JTextFieldDateEditor;

import javax.swing.*;
import java.awt.*;

public class CustomJDateChooser extends JDateChooser {

    public CustomJDateChooser() {
        super();
        customizeAppearance();
    }

    private void customizeAppearance() {
        // Customize the date editor (text field)
        JTextFieldDateEditor editor = (JTextFieldDateEditor) this.getDateEditor();
        editor.setFont(new Font("Arial", Font.BOLD, 14));
        editor.setForeground(Constants.backgroundColor);
        editor.setBackground(Constants.textColor);
        editor.setBorder(BorderFactory.createLineBorder(Constants.textColor, 2));
        editor.setCaretColor(Constants.backgroundColor);
        setPreferredSize(new Dimension(200, 40));

        // Customize the calendar popup
        JComponent popup = (JComponent) this.getCalendarButton().getParent();
        popup.setBackground(Constants.backgroundColor);
        popup.setBorder(BorderFactory.createLineBorder(Constants.textColor, 2));

        // Customize calendar button
        JButton calendarButton = this.getCalendarButton();
        calendarButton.setText("📅");
        calendarButton.setFont(new Font("Arial", Font.PLAIN, 14));
        calendarButton.setBackground(Constants.textColor);
        calendarButton.setForeground(Constants.textColor);

        // Add mouse hover effect to the button
        calendarButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                calendarButton.setBackground(Constants.textColor);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                calendarButton.setBackground(Constants.textColor);
            }
        });
    }
}
