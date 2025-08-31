/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

// Superclass
class Shape {
    double area() {
        System.out.println("Area of shape is undefined.");
        return 0.0;
    }
}

// Subclass
class Circle extends Shape {
    double radius;

    // Constructor
    Circle(double radius) {
        this.radius = radius;
    }

    // Override area() to calculate area of a circle
    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// Main class to test
public class Main5 {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        double circleArea = circle.area();
        System.out.println("Area of the circle: " + circleArea);
        System.out.println("Lab 2, Kshitij Shrestha");

    }
}

