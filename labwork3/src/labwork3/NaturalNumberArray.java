/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class NaturalNumberArray {
    public static void main(String[] args) {
        int[] numbers = new int[15]; // array to hold first 15 natural numbers

        // Fill the array with 1 to 15
        for (int i = 0; i < 15; i++) {
            numbers[i] = i + 1;
        }

        // Accessing 3rd and last element
        int thirdElement = numbers[2];      // index 2 = 3rd element
        int lastElement = numbers[14];      // index 14 = 15th element

        int sum = thirdElement + lastElement;

        // Output
        System.out.println("3rd Element: " + thirdElement);
        System.out.println("Last Element: " + lastElement);
        System.out.println("Sum: " + sum);
    }
}

