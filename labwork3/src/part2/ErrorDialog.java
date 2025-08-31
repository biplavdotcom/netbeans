/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;

public class ErrorDialog {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Error Dialog Example");
        JButton btn = new JButton("Show Error");
        btn.setBounds(50, 50, 200, 40);

        btn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, 
                "An error occurred!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        });

        frame.add(btn);
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
