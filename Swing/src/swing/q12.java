package lab_4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class q12 extends JFrame implements ActionListener{
     private JButton btnInfo, btnQuestion, btnError, btnWarning, btnConfirm, btnInput, btnOption;

    public q12() {
        setTitle("JOptionPane Dialog Demo");
        setSize(600, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Create buttons
        btnInfo = new JButton("Information Dialog");
        btnQuestion = new JButton("Question Dialog");
        btnError = new JButton("Error Dialog");
        btnWarning = new JButton("Warning Dialog");
        btnConfirm = new JButton("Confirm Dialog");
        btnInput = new JButton("Input Dialog");
        btnOption = new JButton("Option Dialog");

        // Add action listeners
        btnInfo.addActionListener(this);
        btnQuestion.addActionListener(this);
        btnError.addActionListener(this);
        btnWarning.addActionListener(this);
        btnConfirm.addActionListener(this);
        btnInput.addActionListener(this);
        btnOption.addActionListener(this);

        // Add buttons to frame
        add(btnInfo);
        add(btnQuestion);
        add(btnError);
        add(btnWarning);
        add(btnConfirm);
        add(btnInput);
        add(btnOption);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnInfo) {
            JOptionPane.showMessageDialog(this, "This is an information dialog", "Information", JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == btnQuestion) {
            JOptionPane.showMessageDialog(this, "This is a question dialog", "Question", JOptionPane.QUESTION_MESSAGE);
        } else if (e.getSource() == btnError) {
            JOptionPane.showMessageDialog(this, "This is an error dialog", "Error", JOptionPane.ERROR_MESSAGE);
        } else if (e.getSource() == btnWarning) {
            JOptionPane.showMessageDialog(this, "This is a warning dialog", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (e.getSource() == btnConfirm) {
            int result = JOptionPane.showConfirmDialog(this, "Do you want to continue?", "Confirm", JOptionPane.YES_NO_OPTION);
            JOptionPane.showMessageDialog(this, "Selected option: " + (result == JOptionPane.YES_OPTION ? "Yes" : "No"));
        } else if (e.getSource() == btnInput) {
            String input = JOptionPane.showInputDialog(this, "Enter your name:");
            JOptionPane.showMessageDialog(this, "You entered: " + input);
        } else if (e.getSource() == btnOption) {
            Object[] options = {"Red", "Green", "Blue"};
            int selected = JOptionPane.showOptionDialog(this, "Choose a color", "Option Dialog",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
            if (selected != -1) {
                JOptionPane.showMessageDialog(this, "You selected: " + options[selected]);
            }
        }
    }

    public static void main(String[] args) {
        new q12();
    }
}
