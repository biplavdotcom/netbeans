/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

// Superclass
class Person {
    String name;

    // Constructor of superclass
    Person(String name) {
        this.name = name;
        System.out.println("Person constructor called.");
    }
}

// Subclass
class Student extends Person {
    int rollNo;

    // Constructor of subclass
    Student(String name, int rollNo) {
        super(name);  // Call superclass constructor
        this.rollNo = rollNo;
        System.out.println("Student constructor called.");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

// Main class
public class SuperConstructorDemo {
    public static void main(String[] args) {
        Student s = new Student("Alice", 101);
        s.display();
    }
}
