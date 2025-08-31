/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.event.*;

public class WindowEventDemo extends JFrame implements WindowListener {

    public WindowEventDemo() {
        setTitle("Window Event Demo");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(this);
        setVisible(true);
    }

    public void windowOpened(WindowEvent e) { System.out.println("Window Opened"); }
    public void windowClosing(WindowEvent e) { 
        System.out.println("Window Closing...");
        dispose(); 
    }
    public void windowClosed(WindowEvent e) { System.out.println("Window Closed"); }
    public void windowIconified(WindowEvent e) { System.out.println("Window Minimized"); }
    public void windowDeiconified(WindowEvent e) { System.out.println("Window Restored"); }
    public void windowActivated(WindowEvent e) { System.out.println("Window Activated"); }
    public void windowDeactivated(WindowEvent e) { System.out.println("Window Deactivated"); }

    public static void main(String[] args) {
        new WindowEventDemo();
    }
}
