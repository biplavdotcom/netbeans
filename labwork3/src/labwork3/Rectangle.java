/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;


// Step 1: Define the interface
interface Shape2 {
    void area(double x, double y);
    void perimeter(double x, double y);
}

// Step 2: Implement the interface in Rectangle class
public class Rectangle implements Shape2 {
    double length;
    double breadth;

    // Step 3: Implement interface methods
    public void area(double x, double y) {
        length = x;
        breadth = y;
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }

    public void perimeter(double x, double y) {
        length = x;
        breadth = y;
        double perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of Rectangle: " + perimeter);
    }

    // Step 4: Main method to demonstrate
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.area(10, 5);
        rect.perimeter(10, 5);
    }
}
