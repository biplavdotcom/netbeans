
package lab_4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class q10 extends JFrame implements ActionListener   {
    
    private JButton btnFileChooser, btnColorChooser;

    public q10() {
        setTitle("File & Color Chooser Demo");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Buttons
        btnFileChooser = new JButton("File Chooser");
        btnColorChooser = new JButton("Color Chooser");

        btnFileChooser.addActionListener(this);
        btnColorChooser.addActionListener(this);

        add(btnFileChooser);
        add(btnColorChooser);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnFileChooser) {
            // Open File Chooser dialog
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showOpenDialog(this);
            if (option == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                JOptionPane.showMessageDialog(this, "Selected File: " + selectedFile.getAbsolutePath());
            }
        } else if (e.getSource() == btnColorChooser) {
            // Open Color Chooser dialog
            Color selectedColor = JColorChooser.showDialog(this, "Choose a Color", Color.WHITE);
            if (selectedColor != null) {
                getContentPane().setBackground(selectedColor);
            }
        }
    }

    public static void main(String[] args) {
        new q10();
    }
}
