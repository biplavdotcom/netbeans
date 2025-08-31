/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.*;

public class LayoutManagersDemo {
    public static void main(String[] args) {
        // FlowLayout Demo
        JFrame flowFrame = new JFrame("FlowLayout Example");
        flowFrame.setLayout(new FlowLayout());
        for (int i = 1; i <= 5; i++) {
            flowFrame.add(new JButton("Button " + i));
        }
        flowFrame.setSize(400, 100);
        flowFrame.setVisible(true);
        flowFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // BorderLayout Demo
        JFrame borderFrame = new JFrame("BorderLayout Example");
        borderFrame.setLayout(new BorderLayout());
        borderFrame.add(new JButton("North"), BorderLayout.NORTH);
        borderFrame.add(new JButton("South"), BorderLayout.SOUTH);
        borderFrame.add(new JButton("East"), BorderLayout.EAST);
        borderFrame.add(new JButton("West"), BorderLayout.WEST);
        borderFrame.add(new JButton("Center"), BorderLayout.CENTER);
        borderFrame.setSize(400, 200);
        borderFrame.setVisible(true);

        // GridLayout Demo
        JFrame gridFrame = new JFrame("GridLayout Example");
        gridFrame.setLayout(new GridLayout(2, 3)); // 2 rows, 3 columns
        for (int i = 1; i <= 6; i++) {
            gridFrame.add(new JButton("Btn " + i));
        }
        gridFrame.setSize(400, 200);
        gridFrame.setVisible(true);

        // GridBagLayout Demo
        JFrame gridBagFrame = new JFrame("GridBagLayout Example");
        gridBagFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JButton btn1 = new JButton("Button 1");
        gbc.gridx = 0; gbc.gridy = 0;
        gridBagFrame.add(btn1, gbc);

        JButton btn2 = new JButton("Button 2");
        gbc.gridx = 1; gbc.gridy = 0;
        gridBagFrame.add(btn2, gbc);

        JButton btn3 = new JButton("Button 3");
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2; // spans two columns
        gridBagFrame.add(btn3, gbc);

        gridBagFrame.setSize(400, 200);
        gridBagFrame.setVisible(true);

        // GroupLayout Demo
        JFrame groupFrame = new JFrame("GroupLayout Example");
        JPanel panel = new JPanel();
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);

        JButton b1 = new JButton("Button A");
        JButton b2 = new JButton("Button B");

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // Horizontal grouping
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                  .addComponent(b1)
                  .addComponent(b2)
        );

        // Vertical grouping
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                  .addComponent(b1)
                  .addComponent(b2)
        );

        groupFrame.add(panel);
        groupFrame.setSize(400, 200);
        groupFrame.setVisible(true);
    }
}

