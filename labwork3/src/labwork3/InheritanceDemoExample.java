/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

import java.util.Scanner;

// Base class
class Student1 {
    int roll_no;

    void readRollNo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll Number: ");
        roll_no = sc.nextInt();
    }

    void displayRollNo() {
        System.out.println("Roll Number: " + roll_no);
    }
}

// Derived class from Student
class Test extends Student1 {
    int marks1, marks2;

    void readMarks() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Marks for Subject 1: ");
        marks1 = sc.nextInt();
        System.out.print("Enter Marks for Subject 2: ");
        marks2 = sc.nextInt();
    }

    void displayMarks() {
        System.out.println("Marks 1: " + marks1);
        System.out.println("Marks 2: " + marks2);
    }
}

// Derived class from Test
class Result extends Test {
    int total;

    void calculateTotal() {
        total = marks1 + marks2;
    }

    void displayTotal() {
        System.out.println("Total Marks: " + total);
    }
}

// Main class
public class InheritanceDemoExample {
    public static void main(String[] args) {
        // Creating object of Result (which inherits everything)
        Result student1 = new Result();

        // Calling methods
        student1.readRollNo();
        student1.readMarks();
        student1.calculateTotal();

        System.out.println("\n--- Student Result ---");
        student1.displayRollNo();
        student1.displayMarks();
        student1.displayTotal();
    }
}

