/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class Forms extends JFrame{
    JLabel l0, l1, l2, l3, l4, l5, l6, l7;
    JTextField t0, t1;
    JPasswordField p1, p2;
    JRadioButton r1, r2;
    JCheckBox c1, c2, c3;
    JComboBox cb1;
    JButton b1;
    
    public void setForms() {
        l0 = new JLabel("Id");
        l1 = new JLabel("Username");
        l2 = new JLabel("Password");
        l3 = new JLabel("Repassword");
        l4 = new JLabel("Gender");
        l5 = new JLabel("Course");
        l6 = new JLabel("Country");
        l7 = new JLabel("Result");
        
        t0 = new JTextField(20);
        t1 = new JTextField(20);
        p1 = new JPasswordField(20);
        p2 = new JPasswordField(20);
        
        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");
        
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        
        c1 = new JCheckBox("C");
        c2 = new JCheckBox("C++");
        c3 = new JCheckBox("Java");
        
        String[] item = {"Nepal", "USA", "India", "Other"};
        cb1 = new JComboBox(item);
        
        b1 = new JButton("Submit");
        
        // Adding components into window
        add(l0); add(t0);
        add(l1); add(t1);
        add(l2); add(p1);
        add(l3); add(p2);
        add(l4); add(r1); add(r2);
        add(l5); add(c1); add(c2); add(c3);
        add(l6); add(cb1);
        add(b1); add(l7);
        
        // Setting properties of window
        setVisible(true);
        setSize(400, 400);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Add ActionListener for button
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                String id = t0.getText();
                String uname = t1.getText();
                String pass = new String(p1.getPassword());
                String repass = new String(p2.getPassword());
                
                // Validate passwords
                if (!pass.equals(repass)) {
                    l7.setText("Passwords do not match.");
                    return;
                }
                
                String gender = r1.isSelected() ? r1.getText() : r2.getText();
                
                String course = "";
                if (c1.isSelected()) course += c1.getText() + " ";
                if (c2.isSelected()) course += c2.getText() + " ";
                if (c3.isSelected()) course += c3.getText() + " ";
                
                String country = (String) cb1.getSelectedItem();
                
                // Add database connection
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    String url = "";
                    String susername = "root";
                    String spassword = "";
                    
                    Connection conn = DriverManager.getConnection(url, susername, spassword);
                    String insQuery = "INSERT INTO login VALUES (id, uname, pass, repass, gender, course, country)";
                    PreparedStatement ps = conn.prepareStatement(insQuery);
                    
                    ps.setString(1, id);
                    ps.setString(2, uname);
                    ps.setString(3, pass);
                    ps.setString(4, repass);
                    ps.setString(5, gender);
                    ps.setString(6, course.trim());
                    ps.setString(7, country);
                    
                    int res = ps.executeUpdate();
                    if (res > 0) {
                        l7.setText("Data inserted successfully.");
                    }
                } catch (SQLException | ClassNotFoundException s) {
                    System.out.println(s);
                    l7.setText("Database error.");
                }
            }
        });
    }
}

public class Updated_Login_page {
    public static void main(String[] args) {
        Forms f = new Forms();
        f.setForms();
    }
}
