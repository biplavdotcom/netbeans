/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labworkpart3;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SwingJDBCCrud extends JFrame {
    // Components
    JTextField txtRollNo, txtName;
    JRadioButton rMale, rFemale;
    JComboBox<String> comboCourse;
    JButton btnAdd, btnUpdate, btnDelete, btnView;
    JTable table;
    DefaultTableModel model;

    // Database info
    String url = "jdbc:mysql://localhost:3306/java"; 
    String user = "root";
    String password = "";

    public SwingJDBCCrud() {
        setTitle("Swing JDBC CRUD Application");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel for input
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        inputPanel.add(new JLabel("Roll No:"));
        txtRollNo = new JTextField();
        inputPanel.add(txtRollNo);

        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rMale);
        bg.add(rFemale);
        genderPanel.add(rMale);
        genderPanel.add(rFemale);
        inputPanel.add(genderPanel);

        inputPanel.add(new JLabel("Course:"));
        comboCourse = new JComboBox<>(new String[]{"CSIT", "Math", "Physics", "Chemistry"});
        inputPanel.add(comboCourse);

        // Panel for buttons
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnView = new JButton("View All");
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnView);

        // Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Roll No", "Name", "Gender", "Course"});
        table = new JTable(model);
        JScrollPane tableScroll = new JScrollPane(table);

        add(inputPanel, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);
        add(tableScroll, BorderLayout.SOUTH);

        // Button actions
        btnAdd.addActionListener(e -> addRecord());
        btnUpdate.addActionListener(e -> updateRecord());
        btnDelete.addActionListener(e -> deleteRecord());
        btnView.addActionListener(e -> viewRecords());

        setVisible(true);
    }

    // Helper to get gender
    private String getGender() {
        return rMale.isSelected() ? "Male" : rFemale.isSelected() ? "Female" : "";
    }

    // Add record
    private void addRecord() {
        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = con.prepareStatement("INSERT INTO students VALUES (?, ?, ?, ?)")) {

            pstmt.setInt(1, Integer.parseInt(txtRollNo.getText()));
            pstmt.setString(2, txtName.getText());
            pstmt.setString(3, getGender());
            pstmt.setString(4, comboCourse.getSelectedItem().toString());

            int rows = pstmt.executeUpdate();
            if (rows > 0) JOptionPane.showMessageDialog(this, "Record added successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
        viewRecords();
    }

    // Update record
    private void updateRecord() {
        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = con.prepareStatement(
                     "UPDATE students SET name=?, gender=?, course=? WHERE roll_no=?")) {

            pstmt.setString(1, txtName.getText());
            pstmt.setString(2, getGender());
            pstmt.setString(3, comboCourse.getSelectedItem().toString());
            pstmt.setInt(4, Integer.parseInt(txtRollNo.getText()));

            int rows = pstmt.executeUpdate();
            if (rows > 0) JOptionPane.showMessageDialog(this, "Record updated successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
        viewRecords();
    }

    // Delete record
    private void deleteRecord() {
        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = con.prepareStatement("DELETE FROM students WHERE roll_no=?")) {

            pstmt.setInt(1, Integer.parseInt(txtRollNo.getText()));
            int rows = pstmt.executeUpdate();
            if (rows > 0) JOptionPane.showMessageDialog(this, "Record deleted successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
        viewRecords();
    }

    // View all records
    private void viewRecords() {
        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM students")) {

            model.setRowCount(0); // Clear table
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("roll_no"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getString("course")
                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SwingJDBCCrud::new);
    }
}

