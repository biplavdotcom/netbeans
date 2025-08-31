/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;
import javax.swing.*;
import java.awt.event.*;

public class CheckboxExample {
    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("JCheckBox Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(null); // Using absolute positioning for simplicity

        // Create checkboxes
        JCheckBox cb1 = new JCheckBox("Java");
        cb1.setBounds(50, 50, 100, 30);  //x axis, y axis, width, height

        JCheckBox cb2 = new JCheckBox("Python");
        cb2.setBounds(50, 80, 100, 30);   //x axis, y axis, width, height

        JCheckBox cb3 = new JCheckBox("C++");
        cb3.setBounds(50, 110, 100, 30);   // axis, y axis, width, height

        // Create a button
        JButton btn = new JButton("Show Selection");
        btn.setBounds(50, 150, 150, 30);  //x axis, y axis, width, height


        // Add components to frame
        frame.add(cb1);
        frame.add(cb2);
        frame.add(cb3);
        frame.add(btn);

        frame.setVisible(true);
    }
}

