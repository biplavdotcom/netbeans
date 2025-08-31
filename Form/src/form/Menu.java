/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;

import javax.swing.*;

class MenuExample{
    JMenu menu, submenu, test;
    JMenu i1, i2, i3, i4, i5;
    MenuExample(){
       JFrame f= new JFrame("ACHS College");
       JMenuBar mb =new JMenuBar();
       menu= new JMenu("Menu");
       test = new JMenu("Hello");
       
       submenu = new JMenu("Project"); //dropdown inside project
       
       i1 = new JMenu("Java");
       i2 = new JMenu("C");
       i3 = new JMenu("C#");
       i4 = new JMenu("Py");
       i5 = new JMenu("Djg");
       
       menu.add(i1); menu.add(i2); menu.add(i3);
       
       submenu.add(i4); submenu.add(i5); 
       
       menu.add(submenu);
       
       mb.add(menu);
       mb.add(test);
       
       test.add(i1);
       test.add(submenu); //Hello bhitra submenu call xa so dropdown inside Project
       
       f.setJMenuBar(mb);
       f.setSize(400,400);
       f.setLayout(null);
       f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       f.setVisible(true);
       
   } 
}

public class Menu{
    public static void main(String[] args){
        MenuExample m = new MenuExample();
    }
}
