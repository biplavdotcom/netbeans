/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;

import javax.swing.*;
import java.awt.event.*;
import java.io.File;

public class FileChooserExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("File Chooser Example");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JButton openButton = new JButton("Choose File");
        openButton.setBounds(130, 70, 120, 30);
        frame.add(openButton);

        JLabel fileLabel = new JLabel("No file selected");
        fileLabel.setBounds(50, 120, 300, 30);
        frame.add(fileLabel);

        openButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();

                int result = fileChooser.showOpenDialog(frame); // Open File Dialog
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    fileLabel.setText("Selected: " + selectedFile.getName());
                } else {
                    fileLabel.setText("No file selected");
                }
            }
        });

        frame.setVisible(true);
    }
}
