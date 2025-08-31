/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package action;

import javax.swing.*;

public class TableExample {
    public static void main(String[] args) {
        // Frame
        JFrame frame = new JFrame("Java Table");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Data for the table
        String[][] data = {
            {"101", "Alice", "Computer Science"},
            {"102", "Bob", "Electrical"},
            {"103", "Charlie", "Mechanical"},
            {"101", "Alice", "Computer Science"},
            {"102", "Bob", "Electrical"},
            {"103", "Charlie", "Mechanical"},
            {"101", "Alice", "Computer Science"},
            {"102", "Bob", "Electrical"},
            {"103", "Charlie", "Mechanical"},
            {"101", "Alice", "Computer Science"},
            {"102", "Bob", "Electrical"},
            {"103", "Charlie", "Mechanical"},
            {"101", "Alice", "Computer Science"},
            {"102", "Bob", "Electrical"},
            {"103", "Charlie", "Mechanical"},
            {"101", "Alice", "Computer Science"},
            {"102", "Bob", "Electrical"},
            {"103", "Charlie", "Mechanical"}
        };

        // Column headers
        String[] columnNames = {"ID", "Name", "Department"};

        // Create JTable
        JTable table = new JTable(data, columnNames);

        // Add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);

        // Display
        frame.setVisible(true);
    }
}