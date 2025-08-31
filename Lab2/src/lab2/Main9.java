/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

// Base class
class Vehicle {
    protected int speed;

    // Constructor to initialize speed
    public Vehicle(int speed) {
        this.speed = speed;
    }
}

// Derived class
class Bike extends Vehicle {

    // Constructor for Bike
    public Bike(int initialSpeed) {
        super(initialSpeed);  // Call parent constructor
    }

    // Method to increase speed
    public void increaseSpeed(int increment) {
        speed += increment;  // Accessing protected member
        System.out.println("Speed increased by " + increment + ". New speed: " + speed);
    }

    // Display current speed
    public void displaySpeed() {
        System.out.println("Current speed: " + speed);
    }
}

// Main class to test
public class Main9 {
    public static void main(String[] args) {
        Bike myBike = new Bike(40);    // Initialize speed to 40
        myBike.displaySpeed();         // Show initial speed
        myBike.increaseSpeed(20);      // Increase speed by 20
        System.out.println("Lab 2, Kshitij Shrestha");
    }
}

