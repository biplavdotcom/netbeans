/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;
import javax.swing.*;
import javax.swing.*;

public class InputDialog {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog(null, "Enter your name:", "Input Dialog", JOptionPane.QUESTION_MESSAGE);
        if (name != null) {
            System.out.println("User entered: " + name);
        } else {
            System.out.println("User cancelled the input.");
        }
    }
}
