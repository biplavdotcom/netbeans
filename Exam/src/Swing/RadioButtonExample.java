/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;

import javax.swing.*;
import java.awt.event.*;

public class RadioButtonExample {
    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("JRadioButton Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(null); // Using absolute positioning for simplicity

        // Create radio buttons
        JRadioButton rb1 = new JRadioButton("Male");
        rb1.setBounds(50, 50, 100, 30);

        JRadioButton rb2 = new JRadioButton("Female");
        rb2.setBounds(50, 80, 100, 30);

        // Group the radio buttons so only one can be selected
        ButtonGroup bg = new ButtonGroup();
        bg.add(rb1);
        bg.add(rb2);

        // Create a button
        JButton btn = new JButton("Submit");
        btn.setBounds(50, 120, 100, 30);

        // Add components to frame
        frame.add(rb1);
        frame.add(rb2);
        frame.add(btn);

        frame.setVisible(true);
    }
}
