/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class MethodOverloadingExample {

    // Method with one int parameter
    void display(int a) {
        System.out.println("Displaying one integer: " + a);
    }

    // Method with two int parameters
    void display(int a, int b) {
        System.out.println("Displaying two integers: " + a + " and " + b);
    }

    // Method with a String parameter
    void display(String s) {
        System.out.println("Displaying a string: " + s);
    }

    public static void main(String[] args) {
        MethodOverloadingExample obj = new MethodOverloadingExample();

        // Calling overloaded methods
        obj.display(10);
        obj.display(10, 20);
        obj.display("Hello Java");
    }
}

