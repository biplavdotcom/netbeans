/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

// Parent class
class ParentClass {
    String name = "I am parent";

    // Parent class method
    void display() {
        System.out.println("This is the display method of Parent class.");
    }
}

// Child class
class ChildClass extends ParentClass {
    String name = "I am child"; // Name hiding

    // Child class method
    void display() {
        System.out.println("This is the display method of Child class.");
    }

    // Method to demonstrate usage of super to access parent class members
    void show() {
        System.out.println("Accessing parent class variable using super to overcome name hiding: " + super.name);
    }
}

// Main class
public class SuperKeywordExample {
    public static void main(String[] args) {
        // Create an object of the Child class
        ChildClass child = new ChildClass();

        // Call the show method to demonstrate name hiding resolution
        child.show();
    }
}