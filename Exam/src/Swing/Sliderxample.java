/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class Sliderxample {
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("JSlider Example");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Create label to show value
        JLabel label = new JLabel("Value: 50");
        label.setBounds(150, 30, 100, 30);

        // Create slider
        JSlider slider = new JSlider(0, 100, 50); // min=0, max=100, initial=50
        slider.setBounds(50, 80, 300, 50);

        // Show tick marks
        slider.setPaintTicks(true);
        slider.setMajorTickSpacing(20);
        slider.setMinorTickSpacing(5);
        slider.setPaintLabels(true);

        // Add change listener to update label
        slider.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                int value = slider.getValue();
                label.setText("Value: " + value);
            }
        });

        // Add components to frame
        frame.add(label);
        frame.add(slider);

        frame.setVisible(true);
    }
}

