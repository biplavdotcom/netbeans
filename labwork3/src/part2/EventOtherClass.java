/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Main GUI class
public class EventOtherClass extends JFrame {
    JButton button;

    EventOtherClass() {
        setTitle("Event Handling - Another Class");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        button = new JButton("Click Me");
        button.addActionListener(new ExternalHandler()); // external handler

        add(button, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        new EventOtherClass();
    }
}

// Separate event handler class
class ExternalHandler implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(null, "Handled in ANOTHER class!");
    }
}
