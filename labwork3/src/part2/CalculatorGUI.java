/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {
    private JTextField num1Field, num2Field;
    private JButton addBtn, subBtn, mulBtn;
    private JLabel resultLabel;

    public CalculatorGUI() {
        // Frame title and layout
        setTitle("Simple Calculator");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Input fields
        num1Field = new JTextField(10);
        num2Field = new JTextField(10);

        // Buttons with icons (you can replace with your own icons)
        addBtn = new JButton(new ImageIcon("addi.png")); // put add.png in icons folder
        subBtn = new JButton(new ImageIcon("subtract.png")); // subtract.png
        mulBtn = new JButton(new ImageIcon("multiply.png")); // multiply.png

        // Add tooltip text for clarity
        addBtn.setToolTipText("Add");
        subBtn.setToolTipText("Subtract");
        mulBtn.setToolTipText("Multiply");

        // Label for result
        resultLabel = new JLabel("Result: ");

        // Add components
        add(new JLabel("Number 1:"));
        add(num1Field);
        add(new JLabel("Number 2:"));
        add(num2Field);
        add(addBtn);
        add(subBtn);
        add(mulBtn);
        add(resultLabel);

        // Register listeners
        addBtn.addActionListener(this);
        subBtn.addActionListener(this);
        mulBtn.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(num1Field.getText());
            double n2 = Double.parseDouble(num2Field.getText());
            double result = 0;

            if (e.getSource() == addBtn) {
                result = n1 + n2;
            } else if (e.getSource() == subBtn) {
                result = n1 - n2;
            } else if (e.getSource() == mulBtn) {
                result = n1 * n2;
            }

            resultLabel.setText("Result: " + result);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}

