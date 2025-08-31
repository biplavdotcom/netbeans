/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

public class TryCatchExample {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;

            // This will throw ArithmeticException (division by zero)
            int result = a / b;

            System.out.println("Result: " + result); // This won't run
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!" +" "+ e);
           
        }

        System.out.println("Program continues after exception handling.");
    }
}

