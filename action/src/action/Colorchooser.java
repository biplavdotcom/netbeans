/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package action;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Colorchooser extends JFrame implements ActionListener{
    JButton b;
    Container c;
    Colorchooser(){
        c= getContentPane();
        c.setLayout(new FlowLayout());
        b = new JButton("color");
        b.addActionListener(this);
        c.add(b);
        
    }
public void actionPerformed(ActionEvent e)
{
    Color initialcolor = Color.RED;
    Color color = JColorChooser.showDialog(this,"select a color", initialcolor);
    c.setBackground(color);
}
    public static void main(String[] args) {
       Colorchooser ch = new Colorchooser() ;
       ch.setSize(400,400);
       ch.setVisible(true);
       ch.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}


