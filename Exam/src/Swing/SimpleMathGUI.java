package Swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleMathGUI extends JFrame {
    
    public SimpleMathGUI() {
        JTextField numberField1 = new JTextField(5);
        JTextField numberField2 = new JTextField(5);
        JLabel resultLabel = new JLabel("Result: ");
        JButton calculateButton = new JButton("Click for sum, release for difference");

        calculateButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int sum = Integer.parseInt(numberField1.getText()) + Integer.parseInt(numberField2.getText());
                resultLabel.setText("Sum: " + sum);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                int difference = Integer.parseInt(numberField1.getText()) - Integer.parseInt(numberField2.getText());
                resultLabel.setText("Difference: " + difference);
            }
        });

        add(numberField1);
        add(numberField2);
        add(calculateButton);
        add(resultLabel);

        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        new SimpleMathGUI();
    }
}
