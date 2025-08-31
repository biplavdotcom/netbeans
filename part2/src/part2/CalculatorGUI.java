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
    private JButton addButton, subtractButton, multiplyButton;
    private JLabel resultLabel;

    public CalculatorGUI() {
        setTitle("Simple Calculator");
        setSize(450, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));
        setLocationRelativeTo(null); // center on screen

        // Input fields
        num1Field = new JTextField();
        num2Field = new JTextField();

        // Buttons with icons and names
        addButton = new JButton("Add", loadIcon("icons/add.png"));
        subtractButton = new JButton("Subtract", loadIcon("icons/subtract.png"));
        multiplyButton = new JButton("Multiply", loadIcon("icons/multiply.png"));

        // Tooltips
        addButton.setToolTipText("Add the two numbers");
        subtractButton.setToolTipText("Subtract second number from first");
        multiplyButton.setToolTipText("Multiply the two numbers");

        // Result label
        resultLabel = new JLabel("Result: ");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));

        // Add listeners
        addButton.addActionListener(this);
        subtractButton.addActionListener(this);
        multiplyButton.addActionListener(this);

        // Add to frame
        add(new JLabel("Number 1:"));
        add(num1Field);
        add(new JLabel("Number 2:"));
        add(num2Field);
        add(addButton);
        add(subtractButton);
        add(multiplyButton);
        add(resultLabel);

        setVisible(true);
    }

    // Load icon safely (fallback to null if not found)
    private ImageIcon loadIcon(String path) {
        java.net.URL imgURL = getClass().getResource(path);
        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Icon not found: " + path);
            return null;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(num1Field.getText());
            double n2 = Double.parseDouble(num2Field.getText());
            double result = 0;

            if (e.getSource() == addButton) {
                result = n1 + n2;
            } else if (e.getSource() == subtractButton) {
                result = n1 - n2;
            } else if (e.getSource() == multiplyButton) {
                result = n1 * n2;
            }

            resultLabel.setText("Result: " + result);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorGUI());
    }
}
