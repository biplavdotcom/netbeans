/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

// Step 1: Create a custom exception class
class UnderAgeException extends Exception {
    public UnderAgeException(String message) {
        super(message);  // Call the constructor of Exception class
    }
}


// Step 2: Use the custom exception
public class CustomExceptionDemo {

    static void checkAge(int age) throws UnderAgeException {
        if (age < 18) {
            throw new UnderAgeException("You must be at least 18 years old.");
        } else {
            System.out.println("Access granted. You are old enough.");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(15); // Will throw UnderAgeException
        } catch (UnderAgeException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }
        finally{
        System.out.println("Program continues...");
        }
    }
}

