/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;

import javax.swing.*;
import java.awt.*;

public class ToolBarExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Toolbar Example");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a toolbar
        JToolBar toolBar = new JToolBar();

        // Add buttons to the toolbar
        JButton newButton = new JButton("New");
        JButton openButton = new JButton("Open");
        JButton saveButton = new JButton("Save");

        toolBar.add(newButton);
        toolBar.add(openButton);
        toolBar.add(saveButton);

        // Add separator and more buttons
        toolBar.addSeparator();
        JButton printButton = new JButton("Print");
        toolBar.add(printButton);

        // Add toolbar to the top of the frame
        frame.add(toolBar, BorderLayout.NORTH);

        // Add a dummy text area in center
        JTextArea textArea = new JTextArea();
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        frame.setVisible(true);
    }
}
