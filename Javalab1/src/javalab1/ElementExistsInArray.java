/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javalab1;
import java.util.Scanner;

public class ElementExistsInArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input array size
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        // Input array elements
        System.out.println("Enter " + n + " integer values:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // Input the element to search for
        System.out.print("Enter the element to search: ");
        int target = scanner.nextInt();

        boolean found = false;

        // Check if the element exists in the array
        for (int num : arr) {
            if (num == target) {
                found = true;
                break;
            }
        }

        // Display result
        if (found) {
            System.out.println("Element " + target + " exists in the array.");
        } else {
            System.out.println("Element " + target + " does not exist in the array.");
        }

        scanner.close();
    }
}
