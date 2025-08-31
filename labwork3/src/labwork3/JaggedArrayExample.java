/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class JaggedArrayExample {
    public static void main(String[] args) {
        // Declare a jagged array with 3 rows
        int[][] jagged = new int[3][];

        // Initialize each row with different number of columns
        jagged[0] = new int[] {1, 2};            // 2 columns
        jagged[1] = new int[] {3, 4, 5, 6};      // 4 columns
        jagged[2] = new int[] {7, 8, 9};         // 3 columns

        // Display the jagged array
        System.out.println("Jagged Array Elements:");
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println(); // new line after each row
        }
    }
}

