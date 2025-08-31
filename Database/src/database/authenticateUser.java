package database;

import java.sql.*;
import java.util.Scanner;

public class StudentLogin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Login ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (authenticateUser(username, password)) {
            System.out.println("✅ Login successful. Welcome " + username + "!");
        } else {
            System.out.println("❌ Invalid username or password.");
        }

        scanner.close();
    }

    public static boolean authenticateUser(String username, String password) {
        // TODO: Update these values based on your DB config
        final String JDBC_URL = "jdbc:mysql://localhost:3306/your_database"; // <-- change `your_database`
        final String DB_USER = "root";
        final String DB_PASS = "your_password"; // <-- change this to your MySQL root password

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);

            // SQL query with placeholders
            String sql = "SELECT * FROM student WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);

            // Execute query
            ResultSet rs = stmt.executeQuery();

            // Check if a match was found
            boolean authenticated = rs.next();

            // Close resources
            rs.close();
            stmt.close();
            conn.close();

            return authenticated;

        } catch (Exception e) {
            System.out.println("❗ Database connection error: " + e.getMessage());
            return false;
        }
    }
}
