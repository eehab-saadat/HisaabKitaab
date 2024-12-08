package Views.components;

import Common.Constants;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.plaf.basic.*;

class AutoCompleteComboBoxTest extends JFrame {
    private JComboBox comboBox;
    public AutoCompleteComboBoxTest() {
        setTitle("AutoCompleteComboBox");
        String[] countries = new String[] {"india", "australia", "newzealand", "england", "germany",
                "france", "ireland", "southafrica", "bangladesh", "holland", "america"};
        comboBox = new AutoCompleteComboBox<>(countries);
        add(comboBox, BorderLayout.NORTH);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public static void main(String []args) {
        new AutoCompleteComboBoxTest();
    }
}

// Implementtion of AutoCompleteComboBox
public class AutoCompleteComboBox<E> extends JComboBox<E> {
    public int caretPos = 0;
    public JTextField tfield = null;
    public AutoCompleteComboBox(E[] countries) {
        super(countries);
        setEditor(new RoundedComboBoxEditor());
        setEditable(true);
        setUI(new RoundedComboBox.RoundedComboBoxUI());
        //setBackground(Constants.fadedColor);
        //setForeground(Constants.backgroundColor);
        setFont(new Font("Arial", Font.PLAIN, 16));
        setPreferredSize(new Dimension(200, 40));
        setMaximumSize(new Dimension(200, 40));
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setOpaque(false);
    }
    public void setSelectedIndex(int index) {
        super.setSelectedIndex(index);
        tfield.setText(getItemAt(index).toString());
        tfield.setSelectionEnd(caretPos + tfield.getText().length());
        tfield.moveCaretPosition(caretPos);
    }

    public void setWidth(int width) {
        Dimension size = new Dimension(width, getPreferredSize().height);
        setPreferredSize(size);
        setMaximumSize(size);
        setMinimumSize(size);
        revalidate();
    }

    public void setEditor(ComboBoxEditor editor) {
        super.setEditor(editor);
        if(editor.getEditorComponent() instanceof JTextField) {
            tfield = (JTextField) editor.getEditorComponent();
            tfield.setBackground(Constants.backgroundColor);
            tfield.addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent ke) {
                    char key = ke.getKeyChar();
                    if (!(Character.isLetterOrDigit(key) || Character.isSpaceChar(key) )) return;
                    caretPos = tfield.getCaretPosition();
                    String text="";
                    try {
                        text = tfield.getText(0, caretPos);
                    } catch (javax.swing.text.BadLocationException e) {
                        e.printStackTrace();
                    }
                    for (int i=0; i < getItemCount(); i++) {
                        String element = (String) getItemAt(i);
                        if (element.startsWith(text)) {
                            setSelectedIndex(i);
                            return;
                        }
                    }
                }
            });
        }
    }

    public void setItems(ArrayList<E> productIds) {
        removeAllItems();
        for (E productId : productIds) {
            addItem(productId);
        }
    }

    // custom Editor class:
    class RoundedComboBoxEditor extends BasicComboBoxEditor {
        private RoundedTextField editorComponent;

        public RoundedComboBoxEditor() {
            editorComponent = new RoundedTextField();
        }

        @Override
        public Component getEditorComponent() {
            return editorComponent;
        }

        @Override
        public void setItem(Object anObject) {
            if (anObject != null) {
                editorComponent.setText(anObject.toString());
            } else {
                editorComponent.setText("");
            }
        }

        @Override
        public Object getItem() {
            return editorComponent.getText();
        }

        public RoundedTextField getEditorTextField() {
            return editorComponent;
        }
    }

}