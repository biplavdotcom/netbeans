/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventhandling;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener, WindowListener{
    JLabel lb1,lb2,lb3;
    JTextField txt1,txt2,txt3;
    
    JButton btn1,btn2,btn3,btn4,btn5,btn6,btn7;
    
    public Calculator()
    {
        lb1 = new JLabel("First Number");
        lb2 = new JLabel("Second Number");
        lb3 = new JLabel("Result");
        
        txt1 = new JTextField(10);
        txt2 = new JTextField(10);
        txt3 = new JTextField(10);
        
        this.addWindowListener(this);
        btn1 = new JButton ("Add");
        btn2 = new JButton ("Sub");
        btn3 = new JButton ("Mul");
        btn4 = new JButton ("ADiv");
        btn5 = new JButton ("AMod");
        btn6 = new JButton ("Reset");
        btn7 = new JButton ("Close");
        
        add(lb1);
        add(txt1);
        add(lb2);
        add(txt2);
        add(lb3);
        add(txt3);
        add(btn1);
        add(btn2);
        add(btn3);
        add(btn4);
        add(btn5);
        add(btn6);
        add(btn7);
        
        setSize(300,300);
        setTitle("Calculator");
        setLayout(new FlowLayout(FlowLayout.CENTER, 20,30));
        
        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btn3.addActionListener(this);
        btn4.addActionListener(this);
        btn5.addActionListener(this);
        btn6.addActionListener(this);
        btn7.addActionListener(this);
        
        
                
        
        
        
        
    }
    public void actionPerformed(ActionEvent ae){
        double a=0,b=0,c=0;
        try 
        {
            a= Double.parseDouble(txt1.getText());
        }
        catch (NumberFormatException e){
            txt1.setText("Invalid Inout");
        }
        try
        {
            b=Double.parseDouble(txt2.getText());
        }
        catch(NumberFormatException e) {
           txt1.setText("Invalid input");
           
           
        }
        if(ae.getSource()==btn1){
            c=a+b;
            txt3.setText(String.valueOf(b))
        }
        
    }
    
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.setVisible(true);
        c.setLocation(300,300);
        
        @override
        public void; windowopened(windowEvent e)
        {
            System.out.println("Calculator");
        }
        @override    
        public void windowclosing(windowEvent e)
        {
            this.setExtendsState(JFrame.NORMAL);
            
        }
        @override    
        public void windowDeiconified(WindowEvent e)
        {
            this.setExtendsState(JFrame.NORMAL);
        }
        @override    
        public void windowDeiconified(WindowEvent e)
        {
            this.setExtendsState(JFrame.NORMAL);
        }
    }
}


