/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;

import javax.swing.*;

import javax.swing.*;

public class OptionDialogExample {
    public static void main(String[] args) {
        String[] options = {"Confirm", "Deny", "Cancel"};
        int choice = JOptionPane.showOptionDialog(
                null,  //parent frame
                "Do you want to continue?",  //msg
                "Option Dialog",  //msg title 
                JOptionPane.DEFAULT_OPTION,  //option_type 
                JOptionPane.INFORMATION_MESSAGE,  //msg_type
                null, //icon
                options,   //options
                options[0]); //defualt_options

        if (choice >= 0) {
            System.out.println("User selected: " + options[choice]);
        } else {
            System.out.println("User closed the dialog without selection.");
        }
    }
}


