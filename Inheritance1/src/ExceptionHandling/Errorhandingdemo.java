/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExceptionHandling;
import java.util.Scanner;

/**
 *
 * @author sundippahimlimbu
 */

public class Errorhandingdemo {
    public static void main(String[] args){
       int[] arr = new int[6];
       int size;
       Scanner sc = new Scanner(System.in);
       try{
        System.out.println("Enter the size of array limit is 6: ");
        size = sc.nextInt();
        System.out.println("Enter the elements : ");
         for ( int i =0 ; i < 10 ; i++){
           arr[i] = sc.nextInt();
         }
       }
       catch(ArrayIndexOutOfBoundsException e){
           System.out.println("out of bounds ");
       }
    }
}
      
