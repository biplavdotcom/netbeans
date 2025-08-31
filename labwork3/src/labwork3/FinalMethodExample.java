/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

class Parent {
    final void display() {
        System.out.println("Final method in Parent class");
    }
}

class Child extends Parent {
     void display() { 
         System.out.println("Trying to override");
     }
}

public class FinalMethodExample {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();  // Calls Parent's final method
    }
}
