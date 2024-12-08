package Views.components;

import javax.swing.*;
import java.awt.*;

public class RoundedSpinner extends JSpinner {
    public RoundedSpinner() {
        super();
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        JComponent editor = this.getEditor();
        JFormattedTextField tf = ((JSpinner.DefaultEditor) editor).getTextField();
        tf.setBorder(null);
    }
    public RoundedSpinner(SpinnerModel model) {
        super(model);
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        JComponent editor = this.getEditor();
        JFormattedTextField tf = ((JSpinner.DefaultEditor) editor).getTextField();
        tf.setBorder(null);
    }
}
