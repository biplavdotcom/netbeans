/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingDemoGUI {
    public static void main(String[] args) {
        // Step 1: Create the frame window
        JFrame frame = new JFrame("My Swing GUI Demo");

        // Set custom icon for frame
        ImageIcon frameIcon = new ImageIcon("icon.png"); // replace with path to your logo
        frame.setIconImage(frameIcon.getImage());

        frame.setSize(600, 500);
        frame.setLayout(null); // Using absolute positioning
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Step 2: Labels
        JLabel nameLabel = new JLabel("Your Name: Sundip Pahim Limbu");
        nameLabel.setBounds(20, 20, 250, 25);

        // Label with icon
        ImageIcon labelIcon = new ImageIcon("icon.png"); // replace with path to your icon
        JLabel iconLabel = new JLabel("Icon Label", labelIcon, JLabel.LEFT);
        iconLabel.setBounds(20, 60, 200, 50);

        // Step 3: Text field with colorful border and tooltip
        JTextField textField = new JTextField();
        textField.setBounds(20, 120, 200, 25);
        textField.setToolTipText("Enter your text here");
        textField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));

        // Step 4: Text area with scroll bars
        JTextArea textArea = new JTextArea();
        textArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(textArea, 
                                    JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, 
                                    JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds(20, 160, 300, 100);

        // Step 5: Check box
        JCheckBox checkBox = new JCheckBox("Accept Terms & Conditions");
        checkBox.setBounds(20, 280, 250, 25);

        // Step 6: Password field
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(20, 320, 200, 25);
        passwordField.setToolTipText("Enter password");

        // Step 7: Radio buttons
        JRadioButton rb1 = new JRadioButton("Male");
        JRadioButton rb2 = new JRadioButton("Female");
        rb1.setBounds(20, 360, 100, 25);
        rb2.setBounds(130, 360, 100, 25);

        // Group the radio buttons
        ButtonGroup bg = new ButtonGroup();
        bg.add(rb1);
        bg.add(rb2);

        // Step 8: Push button
        JButton button = new JButton("Submit");
        button.setBounds(20, 400, 100, 30);

        // Step 9: Combo box
        String[] comboItems = {"Select One", "Option 1", "Option 2", "Option 3"};
        JComboBox<String> comboBox = new JComboBox<>(comboItems);
        comboBox.setBounds(150, 400, 150, 30);

        // Add all components to frame
        frame.add(nameLabel);
        frame.add(iconLabel);
        frame.add(textField);
        frame.add(scrollPane);
        frame.add(checkBox);
        frame.add(passwordField);
        frame.add(rb1);
        frame.add(rb2);
        frame.add(button);
        frame.add(comboBox);

        // Make frame visible
        frame.setVisible(true);
    }
}
