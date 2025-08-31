package EventHandling;

import java.awt.*;
import java.awt.event.*;

public class TextEventExample {
    public static void main(String[] args) {
        Frame frame = new Frame("TextListener Example");
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout());

        Label label = new Label("Type something: ");
        TextField textField = new TextField(20);
        Label textlabel = new Label("Typed text");

        // Add TextListener
        textField.addTextListener(new TextListener() {
            public void textValueChanged(TextEvent e) {
                textlabel.setText(textField.getText());
            }
        });

        frame.add(label);
        frame.add(textField);
        frame.add(textlabel);

        frame.setVisible(true);

        // Window close handler
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
    }
}
