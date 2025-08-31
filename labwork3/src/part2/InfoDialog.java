/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;
import javax.swing.*;

public class InfoDialog {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Information Dialog Example");
        JButton btn = new JButton("Show Info");
        btn.setBounds(50, 50, 200, 40);

        btn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, 
                "This is an information message!", 
                "Info", 
                JOptionPane.INFORMATION_MESSAGE);
        });

        frame.add(btn);
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

