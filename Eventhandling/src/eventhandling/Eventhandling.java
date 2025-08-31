/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eventhandling;
import javax.swing.*;
import java.awt.event.*;

class AEvent extends JFrame implements ActionListener{
    JTextField tf;
    AEvent(){

//create components
        tf=new JTextField();
        tf.setBounds(60,50,170,20);
        JButton b = new JButton("click me");
        b.setBounds(100,120,80,30);

//register listener
        b.addActionListener(this); //passinng curretn instance

//add components and set size, layout and visibility
        add(b);add(tf);
        setSize(300,300);
        setLayout(null);
        setVisible(true);
     }

    public void actionPerformed(ActionEvent e){
    tf.setText("Welcome");
    }
}

public class Eventhandling {
    public static void main(String[] args) {
        new AEvent();
    }
    
}
