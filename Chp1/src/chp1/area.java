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
public class area {
    public static void rec(String[] args){
        int l, b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length");
        l = sc.nextInt();
        System.out.println("enter breath");
        b = sc.nextInt();
        System.out.println("the area of rec is "+ l*b);
        
    }
    public static void square(String[] args){
        int l;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length");
        l = sc.nextInt();
        System.out.println("the area of square is "+ l*l);
    }
    
    public static void circle(String[] args){
        
        
    }
}
