/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Layout;

import javax.swing.*;

public class GroupLayoutExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GroupLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        // Create components
        JLabel label1 = new JLabel("Name:");
        JTextField textField1 = new JTextField(15);

        JLabel label2 = new JLabel("Email:");
        JTextField textField2 = new JTextField(15);

        JButton btnSave = new JButton("Save");
        JButton btnCancel = new JButton("Cancel");

        // Create GroupLayout
        GroupLayout layout = new GroupLayout(frame.getContentPane());
        frame.setLayout(layout);

        // Auto gaps between components and container edges
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // Horizontal group
        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(label1)
                    .addComponent(label2))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(textField1)
                    .addComponent(textField2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSave)
                        .addComponent(btnCancel)
                    )
                )
        );

        // Vertical group
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(label1)
                    .addComponent(textField1))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(label2)
                    .addComponent(textField2))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave)
                    .addComponent(btnCancel))
        );

        frame.setVisible(true);
    }
}
