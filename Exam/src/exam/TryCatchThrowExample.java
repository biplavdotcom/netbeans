/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

public class TryCatchThrowExample {

    // Method to check if age is valid
    static void checkAge(int age) {
        if (age < 18) {
            // throwing an exception manually
            throw new IllegalArgumentException("Age is less than 18 – not allowed!");
        } else {
            System.out.println("You are allowed to vote.");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(15);  // This will throw an exception
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }
}


//import java.util.Scanner;
//
//public class TryCatchThrowFinallyExample {
//
//    // Method that throws an exception if the age is invalid
//    static void validateAge(int age) throws IllegalArgumentException {
//        if (age < 18) {
//            // Explicitly throw an exception
//            throw new IllegalArgumentException("Age must be 18 or older.");
//        }
//        System.out.println("Age is valid: " + age);
//    }
//
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        try {
//            System.out.print("Enter your age: ");
//            int age = scanner.nextInt();
//
//            // Call method that may throw exception
//            validateAge(age);
//
//            System.out.println("Access granted.");
//
//        } catch (IllegalArgumentException e) {
//            // Catch the thrown exception
//            System.out.println("Exception caught: " + e.getMessage());
//
//        } catch (Exception e) {
//            // Catch other exceptions like InputMismatchException
//            System.out.println("Invalid input. Please enter a valid number.");
//
//        } finally {
//            // This block always executes
//            System.out.println("Execution of try-catch block finished.");
//            scanner.close();
//        }
//    }
//}
