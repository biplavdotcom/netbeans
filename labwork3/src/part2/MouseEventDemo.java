/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.event.*;

public class MouseEventDemo extends JFrame {
    JLabel label;

    public MouseEventDemo() {
        setTitle("Mouse Adapter Demo");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        label = new JLabel("Move / Click the Mouse", JLabel.CENTER);
        add(label);

        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                label.setText("Mouse Clicked at (" + e.getX() + ", " + e.getY() + ")");
            }
        });

        addMouseMotionListener(new MouseAdapter() {
            public void mouseMoved(MouseEvent e) {
                label.setText("Mouse Moved at (" + e.getX() + ", " + e.getY() + ")");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new MouseEventDemo();
    }
}
