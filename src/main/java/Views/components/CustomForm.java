package Views.components;

import javax.swing.*;
import java.awt.*;

public class CustomForm extends JPanel {
    // attributes
    JLabel lbl_title;
    JPanel pnl_form;

    public CustomForm(String title,) {
        init();
    }

    public void init() {
        // main leyout of the form
        this.setLayout(new BorderLayout());

    }

}
