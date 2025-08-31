/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

//When a class has more than one constructor, each with different parameter lists, it is called constructor overloading. This allows creating objects in different ways.

class Box1 {
    double length, breadth, height;

    // Constructor 1: No parameters (default)
    Box1() {
        length = breadth = height = 1.0;
        System.out.println("Default constructor called");
    }

    // Constructor 2: One parameter (cube)
    Box1(double side) {
        length = breadth = height = side;
        System.out.println("Cube constructor called");
    }

    // Constructor 3: Three parameters (length, breadth, height)
    Box1(double l, double b, double h) {
        length = l;
        breadth = b;
        height = h;
        System.out.println("Parameterized constructor called");
    }

    // Method to calculate volume
    double volume() {
        return length * breadth * height;
    }
}

public class ConstructorOverloading{
    public static void main(String[] args) {
        Box1 box1 = new Box1();              // Calls default constructor
        Box1 box2 = new Box1(5.0);           // Calls cube constructor
        Box1 box3 = new Box1(2.0, 3.0, 4.0); // Calls parameterized constructor

        System.out.println("Volume of box1: " + box1.volume());
        System.out.println("Volume of box2: " + box2.volume());
        System.out.println("Volume of box3: " + box3.volume());
    }
}
