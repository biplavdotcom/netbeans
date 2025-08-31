/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inheritance1;
import java.util.Scanner;
//write a program to find the reverse of a given no where the no. taken form one class and from the second class, find the reverse where second class inherits first class
/*
 *
 * @author sundippahimlimbu
 */

class GetA
{
    public int a , b;
    public void getA(){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the vlaue of A");
        a = s.nextInt();
        
    }
    
    int SetA(){
        return this.a;
    }
}
class GetB extends GetA
{
        public void getB(){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the vlaue of B");
        b = s.nextInt();
        
    }
        
    int SetB()
    {
        return this.b;
    }
}

public class Inheritance1 {
    public static void main(String[] args) {
        GetB gb = new GetB();
        gb.getA();
        gb.getB();
        int sum = gb.SetA() + gb.SetB();
        System.out.println("sum is "+ sum);
        
    }
    
}
