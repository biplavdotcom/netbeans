package lab_4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class q4 extends JFrame implements ActionListener {
    private JTextField tf1, tf2;
    private JButton btnAdd, btnSub, btnMul;
    private JLabel lblResult;

    public q4() {
        setTitle("Simple Calculator");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Text fields
        tf1 = new JTextField(10);
        tf2 = new JTextField(10);
        add(new JLabel("Number 1:"));
        add(tf1);
        add(new JLabel("Number 2:"));
        add(tf2);

        // Buttons with icons
        btnAdd = new JButton("Add", new ImageIcon("add.png"));
        btnSub = new JButton("Subtract", new ImageIcon("subtract.png"));
        btnMul = new JButton("Multiply", new ImageIcon("multiply.png"));

        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);

        add(btnAdd);
        add(btnSub);
        add(btnMul);

        // Result label
        lblResult = new JLabel("Result: ");
        lblResult.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblResult);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            // Read numbers from text fields
            double num1 = Double.parseDouble(tf1.getText());
            double num2 = Double.parseDouble(tf2.getText());
            double result = 0;

            // Determine which button was clicked
            if (e.getSource() == btnAdd) {
                result = num1 + num2;
            } else if (e.getSource() == btnSub) {
                result = num1 - num2;
            } else if (e.getSource() == btnMul) {
                result = num1 * num2;
            }

            lblResult.setText("Result: " + result);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new q4();
    }
}
