/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chp1;

/**
 *
 * @author sundippahimlimbu
 */
import java.util.Scanner;
public class oddeven {
    public static void main(String[] args)
    {
        int num1;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number");
        num1 = sc.nextInt();
        
        if(num1 % 2 == 0)
        {
            System.out.println("even");
            
        }
        else{
            System.out.println("odd number");
        }
          
    
    }
}
