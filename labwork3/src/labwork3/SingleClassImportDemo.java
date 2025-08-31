/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

import java.util.Scanner;

public class SingleClassImportDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // direct usage after import
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("You are " + age + " years old.");
    }
}
