package lab_4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class q6 extends JFrame   {
    private JLabel lblImage;
    private int x = 150, y = 150; // initial position

    public q6() {
        setTitle("Move Image with Arrow Keys");
        setSize(500, 500);
        setLayout(null); // use absolute positioning
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Load the image
        ImageIcon icon = new ImageIcon("src/lab_4/earth.png"); // replace with your image path
        lblImage = new JLabel(icon);
        lblImage.setBounds(x, y, icon.getIconWidth(), icon.getIconHeight());
        add(lblImage);

        // Set focusable to receive key events
        this.setFocusable(true);
        this.requestFocusInWindow();

        // Add key listener
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                switch (key) {
                    case KeyEvent.VK_LEFT:
                        x -= 10;
                        break;
                    case KeyEvent.VK_RIGHT:
                        x += 10;
                        break;
                    case KeyEvent.VK_UP:
                        y -= 10;
                        break;
                    case KeyEvent.VK_DOWN:
                        y += 10;
                        break;
                }
                lblImage.setLocation(x, y);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new q6();
    }
}
