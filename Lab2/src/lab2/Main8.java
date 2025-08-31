/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

// Base class A
class A {
    A() {
        System.out.println("Constructor of A");
    }
}

// Class B extends A
class B extends A {
    B() {
        System.out.println("Constructor of B");
    }
}

// Class C extends B
class C extends B {
    C() {
        System.out.println("Constructor of C");
    }
}

// Main class to test constructor chaining
public class Main8 {
    public static void main(String[] args) {
        // Creating object of class C
        C obj = new C();
        System.out.println("Lab 2, Kshitij Shrestha");
    }
}
