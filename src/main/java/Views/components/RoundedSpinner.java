package Views.components;

import javax.swing.*;

public class RoundedSpinner extends JSpinner {
    public RoundedSpinner() {
        super();
        JComponent editor = this.getEditor();
        JFormattedTextField tf = ((JSpinner.DefaultEditor) editor).getTextField();
        tf.setBorder(null);
    }
}
