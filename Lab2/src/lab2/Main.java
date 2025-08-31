/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;
// Base class
class Animal {
    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

// Derived class
class Dog extends Animal {
    // Override makeSound method
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

// Main class to test the functionality
public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog();   // Create instance of Dog
        myDog.makeSound();       // Call the overridden method
        System.out.println("Lab 2, Kshitij Shrestha");
    }
}
