package lab_4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class q5 extends JFrame {
     private JTextField tfFocus, tfKey;
    private JCheckBox checkBox;
    private JLabel lblMouse;

    public q5() {
        setTitle("Swing Event Handling Demo");
        setSize(500, 300);
        setLayout(new FlowLayout());

        // ---------------- Window Event ----------------
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.out.println("Window is closing!");
                System.exit(0);
            }

            @Override
            public void windowActivated(WindowEvent e) {
                System.out.println("Window activated!");
            }
        });

        // ---------------- Item Event ----------------
        checkBox = new JCheckBox("Accept Terms");
        checkBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (checkBox.isSelected()) {
                    System.out.println("Checkbox selected");
                } else {
                    System.out.println("Checkbox deselected");
                }
            }
        });
        add(checkBox);

        // ---------------- Focus Event ----------------
        tfFocus = new JTextField(15);
        tfFocus.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                System.out.println("Focus gained in text field");
            }

            @Override
            public void focusLost(FocusEvent e) {
                System.out.println("Focus lost from text field");
            }
        });
        add(new JLabel("Focus TextField:"));
        add(tfFocus);

        // ---------------- Mouse Event (with Adapter) ----------------
        lblMouse = new JLabel("Mouse here");
        lblMouse.setOpaque(true);
        lblMouse.setBackground(Color.CYAN);
        lblMouse.setPreferredSize(new Dimension(120, 50));
        lblMouse.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("Mouse clicked on label at (" + e.getX() + "," + e.getY() + ")");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lblMouse.setBackground(Color.GREEN);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblMouse.setBackground(Color.CYAN);
            }
        });
        add(lblMouse);

        // ---------------- Key Event ----------------
        tfKey = new JTextField(15);
        tfKey.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                System.out.println("Key typed: " + e.getKeyChar());
            }
        });
        add(new JLabel("Key TextField:"));
        add(tfKey);

        setVisible(true);
    }

    public static void main(String[] args) {
        new q5();
    }
}
