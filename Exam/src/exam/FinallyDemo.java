/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

/**
 *
 * @author sundippahimlimbu
 */
public class FinallyDemo {
    public static void main(String[] args){
        try{
            int x=25/0;
            System.out.println("Quotient"+ x);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Finally block is always executed");
        }
        System.out.println("rest of the code");
    }   
}


