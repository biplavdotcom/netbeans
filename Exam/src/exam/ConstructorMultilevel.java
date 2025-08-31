/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;
//
//// Base class
//class A {
//    A() {
//        System.out.println("Inside A constructor called");
//    }
//}
//
//// Intermediate class
//class B extends A {
//    B() {
//        System.out.println("Inside B constructor called");
//    }
//}
//
//// Subclass
//class C extends B {
//    C() {
//        System.out.println("Inside C constructor called");
//    }
//}
//
//// Main class
//public class ConstructorMultilevel {
//    public static void main(String[] args) {
//            C c = new C();
//    }
//}
//


// Base class
class Animal {
    Animal(String name) {
        System.out.println("Animal constructor called. Name: " + name);
    }
}

// Intermediate class
class Dog extends Animal {
    Dog(String name) {
        super(name);  // Call Animal constructor with parameter
        System.out.println("Dog constructor called. Name: " + name);
    }
}

// Subclass
class Puppy extends Dog {
    Puppy(String name) {
        super(name);  // Call Dog constructor with parameter
        System.out.println("Puppy constructor called. Name: " + name);
    }
}

// Main class
public class ConstructorMultilevel {
    public static void main(String[] args) {
        Puppy myPuppy = new Puppy("Buddy");
    }
}
