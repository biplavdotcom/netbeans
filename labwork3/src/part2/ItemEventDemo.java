/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package part2;

import javax.swing.*;
import java.awt.event.*;

public class ItemEventDemo extends JFrame implements ItemListener {
    JCheckBox checkBox;
    JComboBox<String> comboBox;
    JLabel label;

    public ItemEventDemo() {
        setTitle("Item Event Demo");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        checkBox = new JCheckBox("Accept Terms");
        comboBox = new JComboBox<>(new String[]{"Red", "Green", "Blue"});
        label = new JLabel("Select an option...");

        checkBox.addItemListener(this);
        comboBox.addItemListener(this);

        JPanel panel = new JPanel();
        panel.add(checkBox);
        panel.add(comboBox);
        panel.add(label);

        add(panel);
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == checkBox) {
            label.setText("CheckBox: " + (checkBox.isSelected() ? "Checked" : "Unchecked"));
        } else if (e.getSource() == comboBox) {
            label.setText("ComboBox: " + comboBox.getSelectedItem());
        }
    }

    public static void main(String[] args) {
        new ItemEventDemo();
    }
}

