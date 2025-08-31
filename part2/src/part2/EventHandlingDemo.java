/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// 4. External Event Handler Class
class ExternalHandler implements ActionListener {
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(null, "Handled in another class!");
    }
}

public class EventHandlingDemo extends JFrame implements ActionListener {

    JButton btnSameClass, btnInnerClass, btnAnonymous, btnExternal;

    public EventHandlingDemo() {
        setTitle("Event Handling Demo");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // 1. Event handler in same class
        btnSameClass = new JButton("Same Class Handler");
        btnSameClass.addActionListener(this);
        add(btnSameClass);

        // 2. Event handler in inner class
        btnInnerClass = new JButton("Inner Class Handler");
        btnInnerClass.addActionListener(new InnerHandler());
        add(btnInnerClass);

        // 3. Event handler in anonymous inner class
        btnAnonymous = new JButton("Anonymous Class Handler");
        btnAnonymous.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Handled in anonymous inner class!");
            }
        });
        add(btnAnonymous);

        // 4. Event handler in another class
        btnExternal = new JButton("External Class Handler");
        btnExternal.addActionListener(new ExternalHandler());
        add(btnExternal);

        setVisible(true);
    }

    // 1. Handling event in the same class
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSameClass) {
            JOptionPane.showMessageDialog(this, "Handled in same class!");
        }
    }

    // 2. Inner class for event handling
    class InnerHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            JOptionPane.showMessageDialog(null, "Handled in inner class!");
        }
    }

    public static void main(String[] args) {
        new EventHandlingDemo();
    }
}
