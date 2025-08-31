/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;
import javax.swing.*;

public class NullLayoutExampleGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("User Form - No Layout");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // No layout manager

        // Name Label and TextField
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 80, 25);  //x axis, y axis, width, height
        JTextField nameField = new JTextField();
        nameField.setBounds(120, 30, 150, 25); 

        // Email Label and TextField
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 70, 80, 25);
        JTextField emailField = new JTextField();
        emailField.setBounds(120, 70, 150, 25);

        // Gender Label and ComboBox
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(30, 110, 80, 25);
        JComboBox<String> genderBox = new JComboBox<>(new String[] {
            "Select", "Male", "Female", "Other"
        });
        genderBox.setBounds(120, 110, 150, 25);

        // Add components to frame
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(genderLabel);
        frame.add(genderBox);

        frame.setVisible(true);
    }
}

