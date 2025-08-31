/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;

import javax.swing.*;
import java.awt.*;

public class DialogBoxExample {
    public static void main(String[] args) {
        // Create the main frame
        JFrame frame = new JFrame("Main Window");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        
        // Create the dialog
        JDialog dialog = new JDialog(frame, "My Dialog", true); // true = modal
        dialog.setSize(250, 150);
        dialog.setLayout(new FlowLayout());

        // Add components to dialog
        dialog.add(new JLabel("This is a dialog box."));
        dialog.add(new JButton("OK"));

        // Show dialog immediately (for demonstration; normally you trigger it from a listener)
        dialog.setLocationRelativeTo(frame); // center on parent
        dialog.setVisible(true);

        frame.setVisible(true);
    }
}

