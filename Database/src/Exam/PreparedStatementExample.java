/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exam;

import java.sql.*;

public class PreparedStatementExample {
    public static void main(String[] args) {
        final String JDBC_URL = "jdbc:mysql://localhost:3306/java"; // "java" is your DB name
        final String DB_USER = "root";
        final String DB_PASS = ""; // change if you set a MySQL password

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
            System.out.println("✅ Connected to MySQL.");

            // INSERT 3 records into MOVIE
//            String insertSQL = "INSERT INTO MOVIE (id, title, genre) VALUES (?, ?, ?)";
//            PreparedStatement psInsert = conn.prepareStatement(insertSQL);
//
//            // Movie 1
//            psInsert.setInt(1, 1);
//            psInsert.setString(2, "Jatra");
//            psInsert.setString(3, "Drama");
//            psInsert.executeUpdate();
//
//            // Movie 2
//            psInsert.setInt(1, 2);
//            psInsert.setString(2, "Loot");
//            psInsert.setString(3, "Action");
//            psInsert.executeUpdate();
//
//            // Movie 3
//            psInsert.setInt(1, 3);
//            psInsert.setString(2, "Kabaddi");
//            psInsert.setString(3, "Romance");
//            psInsert.executeUpdate();
//
//            psInsert.close();
//            System.out.println("✅ Records inserted.");

            // UPDATE genre of Jatra to Comedy
            String updateSQL = "UPDATE MOVIE SET genre = ? WHERE title = ?";
            PreparedStatement psUpdate = conn.prepareStatement(updateSQL);

            psUpdate.setString(1, "Testing"); // new genre
            psUpdate.setString(2, "Jatra");  // condition
            int rowsUpdated = psUpdate.executeUpdate();
            System.out.println("✅ Rows updated: " + rowsUpdated);

            psUpdate.close();
            conn.close();
            System.out.println("✅ Connection closed.");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
