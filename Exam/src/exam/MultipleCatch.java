/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

import java.util.*;

/**
 *
 * @author sundippahimlimbu
 */
public class MultipleCatch {
    public static void main(String[] args){
        try{
            int[] arr = new int[5];
            arr[5] = 30 / 0;  // This will cause ArithmeticException first
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero: " + e);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out of bound: " + e);
        }
        System.out.println("Program continues");
    } 
}

