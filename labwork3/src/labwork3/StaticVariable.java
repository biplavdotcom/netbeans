/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class StaticVariable {
    static int number = 10;  // static variable

    public static void main(String[] args) {
        System.out.println("Value of static variable: " + number);

        // Change static variable
        number = 20;

        System.out.println("Updated value of static variable: " + number);
    }
}
