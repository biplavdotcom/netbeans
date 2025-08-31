/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

//using suoer keyword

//// Superclass
//class Animal {
//    void sound() {
//        System.out.println("Animal makes a sound");
//    }
//}
//
//// Subclass
//class Dog extends Animal {
//    @Override
//    void sound() {
//        super.sound();  // Calls the superclass method
//        System.out.println("Dog barks");
//    }
//}
//
//// Main class
//public class MethodOverrideDemo {
//    public static void main(String[] args) {
//        Dog d = new Dog();
//        d.sound();  // Calls Dog's overridden method
//    }
//}


//without super keyword
class Animal {
    void sound() {
        System.out.println("Some generic animal sound");
    }
}


class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Main class
public class MethodOverrideDemo {
    public static void main(String[] args) {
        
        Dog d = new Dog();  // Dog reference to Dog object
      
        d.sound();   // Calls Dog's method

    }
}
