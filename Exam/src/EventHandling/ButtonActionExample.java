/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EventHandling;

import javax.swing.*;
import java.awt.event.*;

public class ButtonActionExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Button Action Example");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JButton clickButton = new JButton("Click Me");
        clickButton.setBounds(90, 50, 120, 30);
        frame.add(clickButton);

        JLabel messageLabel = new JLabel("Waiting...");
        messageLabel.setBounds(100, 100, 200, 30);
        frame.add(messageLabel);

        // Add ActionListener to the button
        clickButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                messageLabel.setText("Button Clicked!");
            }
        });

        frame.setVisible(true);
    }
}

