/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class Staticmethod {
    // Static method
    static void greet() {
        System.out.println("Hello from static method!");
    }

    public static void main(String[] args) {
        // Call static method without creating object
        Staticmethod.greet();

//        // You can also call static method via an object, but not recommended
//        Staticmethod obj = new Staticmethod();
//        obj.greet();
    }
}
