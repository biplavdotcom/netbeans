package lab_4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class q3 extends JFrame implements ActionListener {
     JButton btn1, btn2, btn3, btn4;

    public q3() {
        setTitle("Event Handling Demo");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Button 1: Event handler in the SAME CLASS
        btn1 = new JButton("Handler in Same Class");
        btn1.addActionListener(this); // this class implements ActionListener
        add(btn1);

        // Button 2: Event handler in an INNER CLASS
        btn2 = new JButton("Handler in Inner Class");
        btn2.addActionListener(new InnerHandler());
        add(btn2);

        // Button 3: Event handler in an ANONYMOUS INNER CLASS
        btn3 = new JButton("Handler in Anonymous Class");
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Handled in Anonymous Inner Class!");
            }
        });
        add(btn3);

        // Button 4: Event handler in ANOTHER CLASS
        btn4 = new JButton("Handler in Another Class");
        btn4.addActionListener(new ExternalHandler());
        add(btn4);

        setVisible(true);
    }

    // SAME CLASS handler for btn1
    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Handled in Same Class!");
    }

    // INNER CLASS handler for btn2
    private class InnerHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JOptionPane.showMessageDialog(null, "Handled in Inner Class!");
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {
        new q3();
    }
}
// ANOTHER CLASS handler for btn4
class ExternalHandler implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(null, "Handled in Another Class!");
    }
}