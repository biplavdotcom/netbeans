/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EventHandling;

//import javax.swing.*;
//import java.awt.event.*;

//public class WindowEventExample {
//    public static void main(String[] args) {
//        JFrame frame = new JFrame("No Implements Example");
//        frame.setSize(300, 200);
//        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Prevent auto-close
//
//        // Add window listener using WindowAdapter
//        frame.addWindowListener(new WindowAdapter() {
//            @Override
//            public void windowClosing(WindowEvent e) {
//                // Handle close event
//                int confirm = JOptionPane.showConfirmDialog(
//                        frame,
//                        "Are you sure you want to exit?",
//                        "Exit Confirmation",
//                        JOptionPane.YES_NO_OPTION
//                );
//                if (confirm == JOptionPane.YES_OPTION) {
//                    frame.dispose(); // Close the window
//                }
//            }
//
//            @Override
//            public void windowActivated(WindowEvent e) {
//                System.out.println("Window activated");
//            }
//
//            @Override
//            public void windowDeactivated(WindowEvent e) {
//                System.out.println("Window deactivated");
//            }
//        });
//
//        frame.setVisible(true);
//    }
//}

import javax.swing.*;
import java.awt.event.*;

public class WindowEventExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Swing WindowListener Example");
        frame.setSize(400, 300);
        frame.setLayout(null);

        JLabel label = new JLabel("Perform window actions to see events in console");
        label.setBounds(30, 100, 350, 30);
        frame.add(label);

        // Add WindowListener
        frame.addWindowListener(new WindowListener() {
            public void windowOpened(WindowEvent e) {
                System.out.println("Window opened");
            }

            public void windowClosing(WindowEvent e) {
                System.out.println("Window closing");
                frame.dispose(); // Close the frame
            }

            public void windowClosed(WindowEvent e) {
                System.out.println("Window closed");
            }

            public void windowIconified(WindowEvent e) {
                System.out.println("Window minimized");
            }

            public void windowDeiconified(WindowEvent e) {
                System.out.println("Window restored");
            }

            public void windowActivated(WindowEvent e) {
                System.out.println("Window activated");
            }

            public void windowDeactivated(WindowEvent e) {
                System.out.println("Window deactivated");
            }
        });

        frame.setVisible(true);
    }
}


