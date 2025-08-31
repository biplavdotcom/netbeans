import javax.swing.*;
import java.awt.event.*;

public class KeyEventExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("KeyEvent Example");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel label = new JLabel("Press any key in the field:");
        label.setBounds(30, 30, 200, 20);
        frame.add(label);

        JTextField textField = new JTextField();
        textField.setBounds(30, 60, 200, 25);
        frame.add(textField);

        JLabel keyLabel = new JLabel("Key: ");
        keyLabel.setBounds(30, 100, 200, 25);
        frame.add(keyLabel);

        // Add KeyListener to the text field
        textField.addKeyListener(new KeyListener() {
            public void keyPressed(KeyEvent e) {
                keyLabel.setText("Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
            }

            public void keyReleased(KeyEvent e) {
                // Optional: Display on release
                 keyLabel.setText("Key Released: " + KeyEvent.getKeyText(e.getKeyCode()));
            }

            public void keyTyped(KeyEvent e) {
                // Optional: Display typed character
                // keyLabel.setText("Key Typed: " + e.getKeyChar());
            }
        });

        frame.setVisible(true);
    }
}
