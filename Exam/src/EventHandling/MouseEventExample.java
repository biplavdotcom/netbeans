///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
package EventHandling;

import javax.swing.*;
import java.awt.event.*;

public class MouseEventExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Mouse Event Example");
        JLabel label = new JLabel("Click or move mouse", SwingConstants.CENTER);
        label.setBounds(50, 50, 200, 200);

        // Add MouseListener and MouseMotionListener using MouseAdapter
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                label.setText("Mouse Clicked at: (" + e.getX() + ", " + e.getY() + ")");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                label.setText("Mouse Entered");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                label.setText("Mouse Exited");
            }
        });

        label.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                label.setText("Mouse Moved at: (" + e.getX() + ", " + e.getY() + ")");
            }
        });

        frame.add(label);
        frame.setLayout(null);
        frame.setSize(300, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

//
//import javax.swing.*;
//import java.awt.event.*;
//
//public class MouseEventExample {
//    public static void main(String[] args) {
//        JFrame frame = new JFrame("MouseListener Example");
//        JLabel label = new JLabel("Click inside the label", SwingConstants.CENTER);
//        label.setBounds(50, 50, 200, 100);
//
//        // Add MouseListener directly
//        label.addMouseListener(new MouseListener() {
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                label.setText("Mouse Clicked at: (" + e.getX() + ", " + e.getY() + ")");
//            }
//
//            @Override
//            public void mousePressed(MouseEvent e) {
//                label.setText("Mouse Pressed");
//            }
//
//            @Override
//            public void mouseReleased(MouseEvent e) {
//                label.setText("Mouse Released");
//            }
//
//            @Override
//            public void mouseEntered(MouseEvent e) {
//                label.setText("Mouse Entered");
//            }
//
//            @Override
//            public void mouseExited(MouseEvent e) {
//                label.setText("Mouse Exited");
//            }
//        });
//
//        frame.add(label);
//        frame.setSize(300, 250);
//        frame.setLayout(null);
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setVisible(true);
//    }
//}
//
