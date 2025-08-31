///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package inheritance1;
//import java.util.Scanner;
//
///**
// *
// * @author sundippahimlimbu
// */
//class Parent{
//    int a;
//    
//    public void getA(){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number you want to reverse.");
//        a = sc.nextInt();
//    }
//    int setA(){
//        return this.a;
//    }
//    
//}
//
//class Rev extends Parent{
//    
//    public int findrev(){
//    int temp = a;
//    int rem,rev=0;
//    while(temp!=0){
//        rem = temp%10;
//        rev = rem+rev*10;
//        temp = temp/10;
//    }   
//    return rev;
//    }
//}
//
//public class reverse {
//    public static void main(String[] args){
//        Rev r = new Rev();
//        r.getA();
//        System.out.println("the reverse is "+ r.findrev());
//        
//        
//    }
//}
//    
//
////write a program to find largest form three where first is taken from  class a and sec no is taken from class b and third no is taken from class c. also class a was inherited by class B and class B is inherited from class c.
