/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exam;

import java.sql.*;

public class MultipleResultsxample {
    public static void main(String[] args) {
        // Database connection details
        final String JDBC_URL = "jdbc:mysql://localhost:3306/java";  // your DB name
        final String DB_USER = "root";
        final String DB_PASS = ""; // change this to your actual password

        try {
            // Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);

            // Prepare SQL to fetch all movies
            String sql = "SELECT * FROM MOVIE";
            Statement stmt = conn.createStatement();

            // Execute the query
            ResultSet rs = stmt.executeQuery(sql);

            // Loop through the result set
            System.out.println("🎬 All Movies:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String genre = rs.getString("genre");

                System.out.println("ID: " + id + ", Title: " + title + ", Genre: " + genre);
            }

            // Close resources
            rs.close();
            stmt.close();
            conn.close();

        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver not found.");
        } catch (SQLException e) {
            System.out.println("❌ SQL Error: " + e.getMessage());
        }
    }
}

