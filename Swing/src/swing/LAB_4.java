package lab_4;
import javax.swing.*;
import java.awt.*;  

public class LAB_4 {
    public static void main(String[] args) {
    JFrame frame = new JFrame("Samarpan Piya");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new FlowLayout());

        // Label
        JLabel label = new JLabel("Enter your name:");
        frame.add(label);

        // Text field
        JTextField textField = new JTextField(15);
        frame.add(textField);

        // Text area with scrollbars
        JTextArea textArea = new JTextArea(5, 20);
        JScrollPane scrollPane = new JScrollPane(
                textArea,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS
        );
        frame.add(scrollPane);

        // Check box
        JCheckBox checkBox = new JCheckBox("Subscribe to newsletter");
        frame.add(checkBox);

        // Password field
        JPasswordField passwordField = new JPasswordField(15);
        frame.add(passwordField);

        // Radio buttons (grouped)
        JRadioButton option1 = new JRadioButton("Male");
        JRadioButton option2 = new JRadioButton("Female");
        ButtonGroup group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        frame.add(option1);
        frame.add(option2);

        // Push button
        JButton button = new JButton("Submit");
        frame.add(button);

        // Combo box
        String[] choices = {"Option 1", "Option 2", "Option 3"};
        JComboBox comboBox = new JComboBox(choices);
        frame.add(comboBox);

        // Show frame
        frame.setVisible(true);
    }
}
