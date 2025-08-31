/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;
import java.awt.*;
import javax.swing.*;

public class TextAreaExample {
    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("JTextArea Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        frame.setSize(400, 300);

        // Create a JTextArea (5 rows, 20 columns)
        
        JLabel label = new JLabel("paragraph:");
        
        
        JTextArea textArea = new JTextArea(5, 20);
        textArea.setLineWrap(true); // Enable line wrapping
        textArea.setWrapStyleWord(true); // Wrap at word boundaries

        // Put JTextArea inside a JScrollPane (so it can scroll)
        
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Add the scroll pane (with the text area) to the frame
        frame.add(label);
        frame.add(scrollPane);

        // Make the frame visible
        frame.setVisible(true);
    }
}
