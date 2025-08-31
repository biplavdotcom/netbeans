/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MoveImageWithKeys extends JFrame implements KeyListener {
    private int x = 100, y = 100;   // initial position of the image
    private ImageIcon icon;
    private JLabel label;

    public MoveImageWithKeys() {
        setTitle("Move Image with Arrow Keys");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Load image
        icon = new ImageIcon("addition.png"); // <-- replace with your image path
        label = new JLabel(icon);
        label.setBounds(x, y, icon.getIconWidth(), icon.getIconHeight());
        add(label);

        // Add key listener to frame
        addKeyListener(this);
        setFocusable(true);
        setVisible(true);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_LEFT) {
            x -= 10;
        } else if (code == KeyEvent.VK_RIGHT) {
            x += 10;
        } else if (code == KeyEvent.VK_UP) {
            y -= 10;
        } else if (code == KeyEvent.VK_DOWN) {
            y += 10;
        }

        // Update image position
        label.setBounds(x, y, icon.getIconWidth(), icon.getIconHeight());
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // not needed
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // not needed
    }

    public static void main(String[] args) {
        new MoveImageWithKeys();
    }
}
