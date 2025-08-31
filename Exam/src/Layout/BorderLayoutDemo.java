/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Layout;

import java.awt.*;    
import javax.swing.*; 

public class BorderLayoutDemo {
    JFrame jframe;    

    // Constructor  
    BorderLayoutDemo() {  
        jframe = new JFrame("BorderLayout Example");

        // Create buttons  
        JButton btn1 = new JButton("NORTH");    
        JButton btn2 = new JButton("SOUTH");    
        JButton btn3 = new JButton("EAST");   
        JButton btn4 = new JButton("WEST");    
        JButton btn5 = new JButton("CENTER");  

        // Set BorderLayout with horizontal gap = 20, vertical gap = 15
        jframe.setLayout(new BorderLayout());  

        // Add buttons to the frame with appropriate positions
        jframe.add(btn1, BorderLayout.NORTH);    
        jframe.add(btn2, BorderLayout.SOUTH);    
        jframe.add(btn3, BorderLayout.EAST);    
        jframe.add(btn4, BorderLayout.WEST);    
        jframe.add(btn5, BorderLayout.CENTER);    

        jframe.setSize(300, 300);    
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setVisible(true);    
    }    

    // Main method  
    public static void main(String[] args) {    
        new BorderLayoutDemo();    
    }    
}

