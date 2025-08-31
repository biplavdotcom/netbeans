/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EventSameClass extends JFrame implements ActionListener {
    JButton button;

    EventSameClass() {
        setTitle("Event Handling - Same Class");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        button = new JButton("Click Me");
        button.addActionListener(this); // same class handles event

        add(button, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Handled in SAME class!");
    }

    public static void main(String[] args) {
        new EventSameClass();
    }
}

