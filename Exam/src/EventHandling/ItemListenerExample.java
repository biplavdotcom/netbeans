/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EventHandling;
import javax.swing.*;
import java.awt.event.*;

public class ItemListenerExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("ItemListener Demo");
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JCheckBox checkBox = new JCheckBox("Male");
        checkBox.setBounds(50, 30, 120, 25);

        String[] colors = {"Red", "Green", "Blue"};
        JComboBox<String> comboBox = new JComboBox<>(colors);
        comboBox.setBounds(50, 70, 120, 25);

        JLabel label = new JLabel("Select an option"); //to change the label
        label.setBounds(50, 110, 200, 25);

        // Add ItemListener to JCheckBox
        checkBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(e.getStateChange() == ItemEvent.SELECTED) {
                    label.setText("Checkbox Selected");
                } else {
                    label.setText("Checkbox Deselected");
                }
            }
        });

        // Add ItemListener to JComboBox
        comboBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                // Only handle when an item is selected (not deselected)
                if(e.getStateChange() == ItemEvent.SELECTED) {
                    label.setText("Selected Color: " + e.getItem());
                }
            }
        });

        frame.add(checkBox);
        frame.add(comboBox);
        frame.add(label);

        frame.setVisible(true);
    }
}
