/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class OuterClass {
    // Static variable of outer class
    static int outerData = 100;

    // Static nested class
    static class NestedStaticClass {
        void display() {
            // Can access static members of outer class
            System.out.println("Accessing outerData: " + outerData);
        }
    }

    public static void main(String[] args) {
        // Create an instance of static nested class
        OuterClass.NestedStaticClass nested = new OuterClass.NestedStaticClass();
        nested.display();
    }
}

