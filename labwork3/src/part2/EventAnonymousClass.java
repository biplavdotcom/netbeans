/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EventAnonymousClass extends JFrame {
    JButton button;

    EventAnonymousClass() {
        setTitle("Event Handling - Anonymous Inner Class");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        button = new JButton("Click Me");

        // anonymous inner class
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Handled in ANONYMOUS inner class!");
            }
        });

        add(button, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        new EventAnonymousClass();
    }
}
