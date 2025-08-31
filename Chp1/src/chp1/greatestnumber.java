/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chp1;
import java.util.Scanner;

/**
 *
 * @author sundippahimlimbu
 */
public class greatestnumber {
    public static void main(String[] args)
    {
        int num1, num2, num3;
        Scanner sc= new Scanner(System.in);
        
        System.out.println("enter frist number");
        num1 = sc.nextInt();
        
        System.out.println("enter second number");
        num2 = sc.nextInt();
        
        System.out.println("enter third number");
        num3 = sc.nextInt();
        
        if(num1 > num2 && num1 > num2){
            System.out.println(num1+ " is the greatest");
        }
        else if(num2 > num1 && num2 > num3){
            System.out.println(num2+ " is the greatest");
        }
        else{
            System.out.println(num3+ " is the greatest");
            
        }
    }
}