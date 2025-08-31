/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

// Superclass
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Subclass
class Dog extends Animal {
    // Overriding the sound method
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Main class
public class MethodOverridingDemo {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.sound();  // Calls Animal's sound()

        Dog d = new Dog();
        d.sound();  // Calls Dog's overridden sound()

        Animal ref = new Dog();
        ref.sound();  // Calls Dog's sound() due to dynamic method dispatch
    }
}

