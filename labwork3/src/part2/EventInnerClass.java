/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EventInnerClass extends JFrame {
    JButton button;

    EventInnerClass() {
        setTitle("Event Handling - Inner Class");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        button = new JButton("Click Me");
        button.addActionListener(new MyHandler()); // inner class

        add(button, BorderLayout.CENTER);
        setVisible(true);
    }

    // Inner class implementing ActionListener
    class MyHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JOptionPane.showMessageDialog(null, "Handled in INNER class!");
        }
    }

    public static void main(String[] args) {
        new EventInnerClass();
    }
}
