/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class Box {
    // Instance variables
    double length;
    double breadth;
    double height;

    // Method to print box dimensions
    void printDimensions() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Height: " + height);
    }

    // Method to calculate and print volume
    void printVolume() {
        double volume = length * breadth * height;
        System.out.println("Volume: " + volume);
    }

    // Main method to create and use Box objects
    public static void main(String[] args) {
        // Create first Box object
        Box box1 = new Box();
        box1.length = 5.0;
        box1.breadth = 3.0;
        box1.height = 2.0;

        // Create second Box object
        Box box2 = new Box();
        box2.length = 7.5;
        box2.breadth = 4.0;
        box2.height = 3.5;

        // Print details and volume for box1
        System.out.println("Box 1 Details:");
        box1.printDimensions();
        box1.printVolume();

        System.out.println();

        // Print details and volume for box2
        System.out.println("Box 2 Details:");
        box2.printDimensions();
        box2.printVolume();
        System.out.println("Lab 3, Kshitij Shrestha");
    }
}
