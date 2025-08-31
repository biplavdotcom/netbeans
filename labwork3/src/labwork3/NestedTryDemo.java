/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class NestedTryDemo {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        String str = null;

        try {
            // Outer try
            System.out.println("Outer try started.");

            try {
                // Inner try
                System.out.println("Accessing array element: " + numbers[5]); // ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Caught in inner try: Array index out of bounds!");
            }

            System.out.println("Inner try completed.");

            // Another risky operation in outer try
            System.out.println("String length: " + str.length()); // NullPointerException

        } catch (NullPointerException e) {
            System.out.println("Caught in outer try: String is null!");
        } finally {
            System.out.println("Finally block always executes.");
        }

        System.out.println("Program continues...");
    }
}
