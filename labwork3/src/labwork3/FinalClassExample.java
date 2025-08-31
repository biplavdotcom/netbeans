/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

final class Immutable {
    void show() {
        System.out.println("This is a final class");
    }
}

 class SubClass extends Immutable { 
     void show(){
         System.out.println("This is subclass show");
     }
 }

public class FinalClassExample {
    public static void main(String[] args) {
        Immutable obj = new Immutable();
        obj.show();
    }
}

