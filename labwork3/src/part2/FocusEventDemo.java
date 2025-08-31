/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.event.*;

public class FocusEventDemo extends JFrame implements FocusListener {
    JTextField text1, text2;

    public FocusEventDemo() {
        setTitle("Focus Event Demo");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        text1 = new JTextField("First Field", 15);
        text2 = new JTextField("Second Field", 15);

        text1.addFocusListener(this);
        text2.addFocusListener(this);

        JPanel panel = new JPanel();
        panel.add(text1);
        panel.add(text2);

        add(panel);
        setVisible(true);
    }

    public void focusGained(FocusEvent e) {
        JTextField src = (JTextField) e.getSource();
        src.setText("Focused!");
    }

    public void focusLost(FocusEvent e) {
        JTextField src = (JTextField) e.getSource();
        src.setText("Lost Focus!");
    }

    public static void main(String[] args) {
        new FocusEventDemo();
    }
}

