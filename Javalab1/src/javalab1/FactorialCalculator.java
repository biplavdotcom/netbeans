/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javalab1;
import java.util.Scanner;


public class FactorialCalculator {
     public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();

        
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long factorial = 1;

          
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            
            System.out.println("Factorial of " + number + " is: " + factorial);
        }

       
    }
}
