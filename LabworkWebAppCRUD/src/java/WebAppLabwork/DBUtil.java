/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package WebAppLabwork;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/web_crud_demo";
    private static final String USER = "root";          // <- change
    private static final String PASS = "";  // <- change

    static {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException e) { throw new RuntimeException(e); }
    }

    public static Connection getConnection() {
        try { return DriverManager.getConnection(URL, USER, PASS); }
        catch (Exception e) { throw new RuntimeException("DB connection failed", e); }
    }
}
