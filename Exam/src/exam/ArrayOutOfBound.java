/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

public class ArrayOutOfBound {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        try {
            // Valid access
            System.out.println("Element at index 1: " + numbers[1]);

            // Invalid access (index 3 does not exist)
            System.out.println("Element at index 3: " + numbers[3]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("You tried to access an index outside the array's range.");
        }

        System.out.println("Program continues after handling exception.");
    }
}
