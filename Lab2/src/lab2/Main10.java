/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

// Abstract class
abstract class Appliance {
    // Abstract method
    abstract void turnOn();
}

// Subclass 1
class Fan extends Appliance {
    @Override
    void turnOn() {
        System.out.println("Fan is now spinning.");
    }
}

// Subclass 2
class WashingMachine extends Appliance {
    @Override
    void turnOn() {
        System.out.println("Washing Machine is now running.");
    }
}

// Class to demonstrate dynamic binding
public class Main10 {
    // Method that accepts any Appliance and turns it on
    public static void activateAppliance(Appliance appliance) {
        appliance.turnOn();  // Dynamic binding occurs here
    }

    public static void main(String[] args) {
        Appliance myFan = new Fan();
        Appliance myWasher = new WashingMachine();

        activateAppliance(myFan);      // Outputs: Fan is now spinning.
        activateAppliance(myWasher);   // Outputs: Washing Machine is now running.
        System.out.println("Lab 2, Kshitij Shrestha");
    }
}
