package EventHandling;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;
import java.awt.event.*;

public class FocusEventExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Focus Event Demo");
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField textField1 = new JTextField();
        textField1.setBounds(50, 30, 200, 30);
        frame.add(textField1);

        JTextField textField2 = new JTextField();
        textField2.setBounds(50, 70, 200, 30);
        frame.add(textField2);

        JLabel messageLabel = new JLabel();
        messageLabel.setBounds(50, 110, 200, 30);
        frame.add(messageLabel);

        // Add focus listener
        FocusListener focusListener = new FocusListener() {
            public void focusGained(FocusEvent e) {
                messageLabel.setText("Focus gained: " + ((JTextField) e.getSource()).getName());
            }

            public void focusLost(FocusEvent e) {
                messageLabel.setText("Focus lost: " + ((JTextField) e.getSource()).getName());
            }
        };

        // Set names for identification
        textField1.setName("TextField1");
        textField2.setName("TextField2");

        textField1.addFocusListener(focusListener);
        textField2.addFocusListener(focusListener);

        frame.setVisible(true);
    }
}
