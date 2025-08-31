/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exam;

import java.sql.*;

public class MovieJDBCExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/java"; // Replace `java` with your DB name
        String user = "root";
        String password = ""; // Set your MySQL password if you have one

        try {
            // Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to database");

            // 1. Insert 3 records
            Statement stmt = conn.createStatement();
            String insertSQL = "INSERT INTO MOVIE (id, title, genre) VALUES " +
                               "(4, 'Jack reacher', 'Action'), " +
                               "(5, 'Ludo', 'comdey'), " +
                               "(6, 'Krish', 'action-drama')";
            int rowsInserted = stmt.executeUpdate(insertSQL);
            System.out.println("✅ Inserted " + rowsInserted + " records");

            // 2. Update genre to "Comedy" where title is "Jatra"
            String updateSQL = "UPDATE MOVIE SET genre = ? WHERE title = ?";
            PreparedStatement pstmt = conn.prepareStatement(updateSQL);
            pstmt.setString(1, "Comedy");
            pstmt.setString(2, "Jatra");
            int rowsUpdated = pstmt.executeUpdate();
            System.out.println("✅ Updated rows: " + rowsUpdated);

            // Close resources
            pstmt.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}



//using prepared statement
//package Exam;
//
//import java.sql.*;
//
//public class MovieJDBCExample {
//    public static void main(String[] args) {
//        String url = "jdbc:mysql://localhost:3306/java"; // Your DB name
//        String user = "root";
//        String password = ""; // Your MySQL password
//
//        try {
//            // Load JDBC driver
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            // Establish connection
//            Connection conn = DriverManager.getConnection(url, user, password);
//            System.out.println("✅ Connected to database");
//
//            // 1️⃣ Insert using PreparedStatement
//            String insertSQL = "INSERT INTO MOVIE (id, title, genre) VALUES (?, ?, ?)";
//            PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
//
//            // First record
//            insertStmt.setInt(1, 4);
//            insertStmt.setString(2, "Jack Reacher");
//            insertStmt.setString(3, "Action");
//            insertStmt.executeUpdate();
//            insertStmt.addBatch();

//
//            // Second record
//            insertStmt.setInt(1, 5);
//            insertStmt.setString(2, "Ludo");
//            insertStmt.setString(3, "Comedy");
//            insertStmt.addBatch();
//
//            // Third record
//            insertStmt.setInt(1, 6);
//            insertStmt.setString(2, "Krish");
//            insertStmt.setString(3, "Action-Drama");
//            insertStmt.addBatch();
//
//            int[] rowsInserted = insertStmt.executeBatch();
//            System.out.println("✅ Inserted " + rowsInserted.length + " records");
//
//            // 2️⃣ Update genre using PreparedStatement
//            String updateSQL = "UPDATE MOVIE SET genre = ? WHERE title = ?";
//            PreparedStatement updateStmt = conn.prepareStatement(updateSQL);
//            updateStmt.setString(1, "Comedy");
//            updateStmt.setString(2, "Jatra");
//
//            int rowsUpdated = updateStmt.executeUpdate();
//            System.out.println("✅ Updated rows: " + rowsUpdated);

//            String deleteSQL = "DELETE FROM MOVIE WHERE title = ?";
//            PreparedStatement deleteStmt = conn.prepareStatement(deleteSQL);
//            deleteStmt.setString(1, "Jack Reacher");
//
//            int rowsDeleted = deleteStmt.executeUpdate();
//            System.out.println("✅ Deleted rows: " + rowsDeleted);
//
//            // Close resources
//            deleteStmt.close();
//            updateStmt.close();
//            insertStmt.close();
//            conn.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
