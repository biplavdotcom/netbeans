/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Layout;

import javax.swing.*;
import java.awt.*;

public class FlowLayoutExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("FlowLayout Example");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set FlowLayout (left aligned with 10px horizontal & vertical gap)
        frame.setLayout(new FlowLayout());

        // Add components
        frame.add(new JLabel("Name:"));
        frame.add(new JTextField(10));

        frame.add(new JLabel("Age:"));
        frame.add(new JTextField(3));

        JButton submitButton = new JButton("Submit");
        frame.add(submitButton);

        frame.setVisible(true);
    }
}
