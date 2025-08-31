package lab2;

// Base class
class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

// Derived class
class Car extends Vehicle {
    void playMusic() {
        System.out.println("Playing music in the car");
    }
}

// Main class to demonstrate functionality
public class Main3 {
    public static void main(String[] args) {
        Car myCar = new Car();

        // Calling methods
        myCar.start();       // Inherited from Vehicle
        myCar.playMusic();   // Defined in Car
        System.out.println("Lab 2, Kshitij Shrestha");
    }
}
