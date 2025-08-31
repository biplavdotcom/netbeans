/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EventHandling;


import javax.swing.*;
import java.awt.event.*;

public class MouseMotionExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Mouse Motion Listener Example");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel statusLabel = new JLabel("Move the mouse here...");
        statusLabel.setBounds(50, 100, 300, 30);
        frame.add(statusLabel);

        // Add MouseMotionListener to the frame
        frame.addMouseMotionListener(new MouseMotionListener() {
            @Override
            public void mouseDragged(MouseEvent e) {
                statusLabel.setText("Mouse Dragged at: X=" + e.getX() + " Y=" + e.getY());
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                statusLabel.setText("Mouse Moved at: X=" + e.getX() + " Y=" + e.getY());
            }
        });

        frame.setVisible(true);
    }
}

