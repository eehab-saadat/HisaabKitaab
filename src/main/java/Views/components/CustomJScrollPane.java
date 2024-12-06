package Views.components;

import Common.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class CustomJScrollPane extends JScrollPane {
    public CustomJScrollPane(JComponent view) {
        super(view);
        init();
    }

    public void init(){
        setBackground(Constants.backgroundColor);
        setForeground(Constants.textColor);
        setBorder(new EmptyBorder(0, 0, 0, 0));
        getViewport().setOpaque(false);
        setOpaque(false);
    }
}

