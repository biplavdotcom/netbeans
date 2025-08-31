/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

import java.util.*;  

public class PackageWildcardImportDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        System.out.print("Enter 3 items:\n");
        for (int i = 0; i < 3; i++) {
            list.add(sc.nextLine());
        }

        System.out.println("Your list: " + list);
    }
}

