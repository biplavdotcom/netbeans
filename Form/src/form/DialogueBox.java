/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;
import javax.swing.*;

class InputDialog{
    JFrame f;
    InputDialog(){
        f = new JFrame();
        String name = JOptionPane.showInputDialog(f,"Enter name");
    }
}
public class DialogueBox {
    public static void main(String[] args){
        InputDialog obj = new  InputDialog();
    }
    
}
