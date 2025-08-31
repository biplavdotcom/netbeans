/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

// Base class
class LivingBeing {
    void breathe() {
        System.out.println("Living beings breathe.");
    }
}

// Derived from LivingBeing
class Animal extends LivingBeing {
    void walk() {
        System.out.println("Animals can walk.");
    }
}

// Derived from Animal (multilevel)
class Bird extends Animal {
    void fly() {
        System.out.println("Birds can fly.");
    }
}

// Main class to demonstrate multilevel inheritance
public class Main4 {
    public static void main(String[] args) {
        Bird myBird = new Bird();

        // Calling methods from all levels of inheritance
        myBird.breathe(); // from LivingBeing
        myBird.walk();    // from Animal
        myBird.fly();     // from Bird
        System.out.println("Lab 2, Kshitij Shrestha");
    }
}

