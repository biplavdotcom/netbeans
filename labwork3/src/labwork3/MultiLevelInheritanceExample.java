/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;



// Base class (Grandparent)
class Animal1 {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Intermediate class (Parent)
class Mammal1 extends Animal1 {
    void walk() {
        System.out.println("Mammals can walk.");
    }
}

// Derived class (Child)
class Dog1 extends Mammal1 {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Main class
public class MultiLevelInheritanceExample {
    public static void main(String[] args) {
        // Create object of Dog
        Dog1 dog = new Dog1();

        // Dog can use methods from Animal, Mammal, and Dog
        dog.eat();   // Inherited from Animal
        dog.walk();  // Inherited from Mammal
        dog.bark();  // Defined in Dog
    }
}

