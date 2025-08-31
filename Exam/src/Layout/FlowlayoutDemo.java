package Layout;

import java.awt.*;    
import javax.swing.*; 

public class FlowlayoutDemo {
    JFrame frameObj;   
    
    // Constructor    
    FlowlayoutDemo() {    
        // Creating a frame object  
        frameObj = new JFrame("FLOWLAYOUT DEMO");  

        // Set layout manager
        frameObj.setLayout(new FlowLayout(FlowLayout.LEFT));  

        // Set size and close operation
        frameObj.setSize(300, 300);    
        frameObj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add buttons to frame
        frameObj.add(new JButton("A"));
        frameObj.add(new JButton("B")); 
        frameObj.add(new JButton("C"));
        frameObj.add(new JButton("D"));      
        frameObj.add(new JButton("E"));
        frameObj.add(new JButton("F"));
        frameObj.add(new JButton("G"));
        frameObj.add(new JButton("H"));    
        frameObj.add(new JButton("I"));
        frameObj.add(new JButton("J"));      

        // Make frame visible
        frameObj.setVisible(true); 
    }    

    // Main method  
    public static void main(String[] args) {    
        new FlowlayoutDemo();    
    }    
}
