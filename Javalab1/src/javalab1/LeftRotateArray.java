/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javalab1;

import java.util.Scanner;

public class LeftRotateArray {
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

        // Store the first element
        int first = arr[0];

        // Shift elements to the left by one
        for (int i = 0; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        // Place the first element at the end
        arr[n - 1] = first;

        // Print the rotated array
        System.out.println("Array after left rotation by one position:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        scanner.close();
    }
}
