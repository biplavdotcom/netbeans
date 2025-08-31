import java.awt.*;
import javax.swing.*;

public class GridBagLayoutDemo {
    JFrame frame;

    GridBagLayoutDemo() {
        frame = new JFrame("GridBagLayout Example");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        // Button 1 — (0,0)
        gbc.gridx = 0;
        gbc.gridy = 0;
        frame.add(new JButton("Button 1"), gbc);

        // Button 2 — (1,0)
        gbc.gridx = 1;
        gbc.gridy = 0;
        frame.add(new JButton("Button 2"), gbc);

        // Button 3 — (0,1), spans 2 columns
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        frame.add(new JButton("Button 3"), gbc);

        // Button 4 — (0,2)
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;  // reset to default
        frame.add(new JButton("Button 4"), gbc);

        // Button 5 — (1,2)
        gbc.gridx = 1;
        gbc.gridy = 2;
        frame.add(new JButton("Button 5"), gbc);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new GridBagLayoutDemo();
    }
}
