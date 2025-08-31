/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentLoginApp extends JFrame implements ActionListener {
    private JButton submitButton;
    private JPanel formPanel;
    private JLabel userLabel;
    private JTextField usernameField;

    // Constructor
    public StudentLoginApp() {
        // Set frame properties
        setTitle("Student Login");
        setSize(400, 200); // Reduced height since password field is removed
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Initialize components
        userLabel = new JLabel("Name:");
        usernameField = new JTextField(15);
        submitButton = new JButton("Submit");

        // Create panel with GridBagLayout for better control
        formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Padding
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Add components to panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(userLabel, gbc);

        gbc.gridx = 1;
        formPanel.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(submitButton, gbc);

        // Add panel to frame
        add(formPanel, BorderLayout.CENTER);

        // Add action listener to button
        submitButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String username = usernameField.getText().trim();

        // Validate input
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a name", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Authenticate user against database
        if (authenticateUser(username)) {
            // Hide login form
            setVisible(false);

            // Create new welcome frame
            JFrame welcomeFrame = new JFrame("Home Page");
            welcomeFrame.setSize(500, 300);
            welcomeFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            welcomeFrame.setLocationRelativeTo(null);

            JLabel welcomeLabel = new JLabel("Welcome, " + username + "!", SwingConstants.CENTER);
            welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
            welcomeFrame.add(welcomeLabel, BorderLayout.CENTER);

            welcomeFrame.setVisible(true);

            JOptionPane.showMessageDialog(welcomeFrame, "Login Successful", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid name", "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean authenticateUser(String username) {
        final String JDBC_URL = "jdbc:mysql://localhost:3306/java";
        final String DB_USER = "root";
        final String DB_PASS = ""; // Replace with your actual MySQL password

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {
                // SQL query to check name
                String sql = "SELECT * FROM student WHERE name = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, username);

                    // Execute query
                    try (ResultSet rs = stmt.executeQuery()) {
                        return rs.next(); // Return true if a match is found
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public static void main(String[] args) {
        // Run on Event Dispatch Thread for Swing thread safety
        SwingUtilities.invokeLater(() -> {
            try {
                StudentLoginApp form = new StudentLoginApp();
                form.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
z 