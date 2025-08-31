/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;
// Superclass
class Employee {
    // Method to be overridden
    double calculateSalary() {
        System.out.println("Calculating generic employee salary...");
        return 0.0;
    }
}

// Subclass for full-time employee
class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

// Subclass for part-time employee
class PartTimeEmployee extends Employee {
    double hoursWorked;
    double hourlyRate;

    PartTimeEmployee(double hoursWorked, double hourlyRate) {
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

// Main class to demonstrate polymorphism
public class Main6 {
    public static void main(String[] args) {
        // Polymorphic references
        Employee emp1 = new FullTimeEmployee(50000);
        Employee emp2 = new PartTimeEmployee(120, 100);

        System.out.println("Full-time employee salary: " + emp1.calculateSalary());
        System.out.println("Part-time employee salary: " + emp2.calculateSalary());
        System.out.println("Lab 2, Kshitij Shrestha");

    }
}
