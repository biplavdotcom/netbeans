/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;
import javax.swing.*;
import java.awt.*;

public class LayoutDemo {
    public static void main(String[] args) {
        // 1. FlowLayout
        JFrame flowFrame = new JFrame("FlowLayout Demo");
        flowFrame.setLayout(new FlowLayout());
        flowFrame.setSize(300, 200);
        flowFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        flowFrame.add(new JButton("Button 1"));
        flowFrame.add(new JButton("Button 2"));
        flowFrame.add(new JButton("Button 3"));

        flowFrame.setLocation(100, 100);
        flowFrame.setVisible(true);

        // 2. BorderLayout
        JFrame borderFrame = new JFrame("BorderLayout Demo");
        borderFrame.setLayout(new BorderLayout());
        borderFrame.setSize(300, 200);

        borderFrame.add(new JButton("North"), BorderLayout.NORTH);
        borderFrame.add(new JButton("South"), BorderLayout.SOUTH);
        borderFrame.add(new JButton("East"), BorderLayout.EAST);
        borderFrame.add(new JButton("West"), BorderLayout.WEST);
        borderFrame.add(new JButton("Center"), BorderLayout.CENTER);

        borderFrame.setLocation(450, 100);
        borderFrame.setVisible(true);

        // 3. GridLayout
        JFrame gridFrame = new JFrame("GridLayout Demo");
        gridFrame.setLayout(new GridLayout(2, 3, 5, 5)); // 2 rows, 3 columns
        gridFrame.setSize(300, 200);

        for (int i = 1; i <= 6; i++) {
            gridFrame.add(new JButton("Button " + i));
        }

        gridFrame.setLocation(800, 100);
        gridFrame.setVisible(true);

        // 4. GridBagLayout
        JFrame gridBagFrame = new JFrame("GridBagLayout Demo");
        gridBagFrame.setSize(400, 300);
        gridBagFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JButton btn1 = new JButton("Button 1");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gridBagFrame.add(btn1, gbc);

        JButton btn2 = new JButton("Button 2");
        gbc.gridx = 1;
        gbc.gridy = 0;
        gridBagFrame.add(btn2, gbc);

        JButton btn3 = new JButton("Button 3");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gridBagFrame.add(btn3, gbc);

        gridBagFrame.setLocation(100, 350);
        gridBagFrame.setVisible(true);

        // 5. GroupLayout
        JFrame groupFrame = new JFrame("GroupLayout Demo");
        groupFrame.setSize(400, 250);
        JPanel panel = new JPanel();
        groupFrame.setContentPane(panel);

        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        JButton b1 = new JButton("Button 1");
        JButton b2 = new JButton("Button 2");
        JButton b3 = new JButton("Button 3");

        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addComponent(b1)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(b2)
                    .addComponent(b3))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(b1)
                    .addComponent(b2))
                .addComponent(b3)
        );

        groupFrame.setLocation(550, 350);
        groupFrame.setVisible(true);
    }
}
