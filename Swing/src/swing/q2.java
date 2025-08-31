package lab_4;
import javax.swing.*;
import java.awt.*;

public class q2 {
    public static void main(String[] args) {
        // 1. FlowLayout Demo
        JFrame flowFrame = new JFrame("FlowLayout Demo by Samarpan Piya");
        flowFrame.setSize(300, 200);
        flowFrame.setLayout(new FlowLayout());
        flowFrame.add(new JButton("Button 1"));
        flowFrame.add(new JButton("Button 2"));
        flowFrame.add(new JButton("Button 3"));
        flowFrame.add(new JButton("Button 4"));
        flowFrame.setVisible(true);

        // 2. BorderLayout Demo
        JFrame borderFrame = new JFrame("BorderLayout Demo by Samarpan Piya");
        borderFrame.setSize(300, 200);
        borderFrame.setLayout(new BorderLayout());
        borderFrame.add(new JButton("North"), BorderLayout.NORTH);
        borderFrame.add(new JButton("South"), BorderLayout.SOUTH);
        borderFrame.add(new JButton("East"), BorderLayout.EAST);
        borderFrame.add(new JButton("West"), BorderLayout.WEST);
        borderFrame.add(new JButton("Center"), BorderLayout.CENTER);
        borderFrame.setVisible(true);

        // 3. GridLayout Demo
        JFrame gridFrame = new JFrame("GridLayout Demo by Samarpan Piya");
        gridFrame.setSize(300, 200);
        gridFrame.setLayout(new GridLayout(2, 3, 5, 5)); // 2 rows, 3 cols
        for (int i = 1; i <= 6; i++) {
            gridFrame.add(new JButton("Button " + i));
        }
        gridFrame.setVisible(true);

        // 4. GridBagLayout Demo
        JFrame gridBagFrame = new JFrame("GridBagLayout Demo by Samarpan Piya");
        gridBagFrame.setSize(400, 250);
        gridBagFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0;
        gridBagFrame.add(new JButton("Button 1"), gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        gridBagFrame.add(new JButton("Button 2"), gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        gridBagFrame.add(new JButton("Button 3 (span 2 cols)"), gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        gridBagFrame.add(new JButton("Button 4"), gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        gridBagFrame.add(new JButton("Button 5"), gbc);

        gridBagFrame.setVisible(true);

        // 5. GroupLayout Demo
        JFrame groupFrame = new JFrame("GroupLayout Demo by Samarpan Piya");
        groupFrame.setSize(300, 200);
        JPanel groupPanel = new JPanel();
        GroupLayout layout = new GroupLayout(groupPanel);
        groupPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        JButton b1 = new JButton("Button 1");
        JButton b2 = new JButton("Button 2");
        JButton b3 = new JButton("Button 3");
        JButton b4 = new JButton("Button 4");

        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                  .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                          .addComponent(b1)
                          .addComponent(b3))
                  .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                          .addComponent(b2)
                          .addComponent(b4))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                  .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                          .addComponent(b1)
                          .addComponent(b2))
                  .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                          .addComponent(b3)
                          .addComponent(b4))
        );

        groupFrame.add(groupPanel);
        groupFrame.setVisible(true);
    }
  
}
