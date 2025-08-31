/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class SwingGUIExample {
    public static void main(String[] args) {
        // Create JFrame (window)
        JFrame frame = new JFrame("My Swing GUI Example");

        // Set custom icon on top-left corner
        ImageIcon logo = new ImageIcon("logo.png"); // Replace with your image
        frame.setIconImage(logo.getImage());

        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // Use absolute layout for simplicity

        // Label with text (your name)
        JLabel nameLabel = new JLabel("Name: Sundip Pahim Limbu");
        nameLabel.setBounds(30, 20, 200, 25);
        frame.add(nameLabel);

        // Label with icon
        JLabel iconLabel = new JLabel(new ImageIcon("logo.png"));
        iconLabel.setBounds(250, 10, 64, 64);
        frame.add(iconLabel);

        // Text Field with border and tooltip
        JTextField textField = new JTextField();
        textField.setBounds(30, 60, 200, 25);
        textField.setToolTipText("Enter your email here");
        textField.setBorder(new LineBorder(Color.BLUE, 2));
        frame.add(textField);

        // Text Area with scrollbars
        JTextArea textArea = new JTextArea(5, 20);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(30, 100, 300, 100);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        frame.add(scrollPane);

        // CheckBox
        JCheckBox checkBox = new JCheckBox("I agree to the terms");
        checkBox.setBounds(30, 210, 200, 25);
        frame.add(checkBox);

        // Password Field
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(30, 250, 200, 25);
        passwordField.setToolTipText("Enter password");
        frame.add(passwordField);

        // Radio Buttons
        JRadioButton maleRadio = new JRadioButton("Male");
        JRadioButton femaleRadio = new JRadioButton("Female");
        maleRadio.setBounds(30, 290, 100, 25);
        femaleRadio.setBounds(140, 290, 100, 25);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        frame.add(maleRadio);
        frame.add(femaleRadio);

        // Push Button
        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(30, 330, 100, 30);
        frame.add(submitButton);

        // ComboBox
        String[] countries = {"Nepal", "India", "China", "USA"};
        JComboBox<String> comboBox = new JComboBox<>(countries);
        comboBox.setBounds(30, 370, 150, 25);
        frame.add(comboBox);

        // Show frame
        frame.setVisible(true);
    }
}
