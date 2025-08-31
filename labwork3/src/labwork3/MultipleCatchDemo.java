/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class MultipleCatchDemo {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        String str = null;

        try {
            System.out.println("Accessing array element: " + numbers[5]); // May throw ArrayIndexOutOfBoundsException
            System.out.println("String length: " + str.length());         // May throw NullPointerException
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds!");
        } 
        catch (NullPointerException e) {
            System.out.println("String is null!");
        } 
        catch (Exception e) {
            System.out.println("Some other exception occurred: " + e);
        } 
        finally {
            System.out.println("This block always executes.");
        }
    }
}
