/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EventHandling;


import javax.swing.*;
import java.awt.event.*;

public class CalculatorExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Add & Subtract");
        frame.setSize(300, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Input fields
        JLabel label1 = new JLabel("Number 1:");
        label1.setBounds(30, 30, 80, 25);
        frame.add(label1);

        JTextField field1 = new JTextField();
        field1.setBounds(120, 30, 130, 25);
        frame.add(field1);

        JLabel label2 = new JLabel("Number 2:");
        label2.setBounds(30, 70, 80, 25);
        frame.add(label2);

        JTextField field2 = new JTextField();
        field2.setBounds(120, 70, 130, 25);
        frame.add(field2);

        // Buttons
        JButton addButton = new JButton("Add");
        addButton.setBounds(40, 110, 90, 30);
        frame.add(addButton);

        JButton subButton = new JButton("Subtract");
        subButton.setBounds(140, 110, 110, 30);
        frame.add(subButton);

        // Result field
        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(30, 160, 80, 25);
        frame.add(resultLabel);

        JTextField resultField = new JTextField();
        resultField.setBounds(120, 160, 130, 25);
        resultField.setEditable(false);
        frame.add(resultField);

        // ActionListener for Add button
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(field1.getText());
                    int num2 = Integer.parseInt(field2.getText());
                    resultField.setText(Integer.toString(num1 + num2));
                } catch (NumberFormatException ex) {
                    resultField.setText("Invalid input!");
                }
            }
        });

        // ActionListener for Subtract button
        subButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(field1.getText());
                    int num2 = Integer.parseInt(field2.getText());
                    resultField.setText(Integer.toString(num1 - num2));
                } catch (NumberFormatException ex) {
                    resultField.setText("Invalid input!");
                }
            }
        });

        frame.setVisible(true);
    }
}
