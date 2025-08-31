/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;
// Base class
class Person {
    String name;
    int age;

    // Constructor for Person
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

// Derived class
class Student extends Person {
    char grade;

    // Constructor for Student (calls super constructor)
    public Student(String name, int age, char grade) {
        super(name, age); // Call Person constructor
        this.grade = grade;
    }

    // Method to display student details
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }
}

// Main class to test
public class Main2 {
    public static void main(String[] args) {
        Student s = new Student("Kshitij", 21, 'A');
        s.displayInfo();
        System.out.println("Lab 2, Kshitij Shrestha");
    }
}
