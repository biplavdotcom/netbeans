/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        int result;

        try {
            // This will cause ArithmeticException
            result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes.");
        }

        System.out.println("Program continues after try-catch-finally.");
    }
}
