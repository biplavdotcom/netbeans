/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package menu;

import javax.swing.*;
import java.awt.event.*;

public class Menu{

    public static void main(String[] args) {
        // Create a new JFrame
        JFrame frame = new JFrame("Menu Example");

        // Create a menu bar
        JMenuBar menuBar = new JMenuBar();

        // Create a "File" menu
        JMenu fileMenu = new JMenu("File");

        // Create "New", "Save", and "Exit" menu items
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        // Add action listeners to handle menu item actions
        newItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Action for "New"
                JOptionPane.showMessageDialog(frame, "New file created");
            }
        });

        saveItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Action for "Save"
                JOptionPane.showMessageDialog(frame, "File saved");
            }
        });

        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Action for "Exit"
                System.exit(0);  // Exit the application
            }
        });

        // Add menu items to the "File" menu
        fileMenu.add(newItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();  // Adds a separator between Save and Exit
        fileMenu.add(exitItem);

        // Add the "File" menu to the menu bar
        menuBar.add(fileMenu);

        // Set the menu bar for the frame
        frame.setJMenuBar(menuBar);

        // Set the frame properties
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}