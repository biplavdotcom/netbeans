/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

class GrandParent {
    GrandParent() {
        System.out.println("GrandParent constructor called");
    }
}

class Parent1 extends GrandParent {
    Parent1() {
        System.out.println("Parent constructor called");
    }
}

class Child1 extends Parent1 {
    Child1() {
        System.out.println("Child constructor called");
    }
}

public class ConstructorChainDemo {
    public static void main(String[] args) {
        Child1 c = new Child1();
    }
}

