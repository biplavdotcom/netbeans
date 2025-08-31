/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

class Distance {
    private int feet;
    private float inches;

    // Constructor
    public Distance(int feet, float inches) {
        this.feet = feet;
        this.inches = inches;
        normalize();
    }

    // Normalize inches to feet if >= 12
    private void normalize() {
        if (inches >= 12.0f) {
            feet += (int)(inches / 12);
            inches = inches % 12;
        }
    }

    // Method to add two Distance objects
    public Distance add(Distance other) {
        int totalFeet = this.feet + other.feet;
        float totalInches = this.inches + other.inches;
        return new Distance(totalFeet, totalInches); // auto-normalized
    }

    // Compare: equals
    public boolean equals(Distance other) {
        return this.toInches() == other.toInches();
    }

    // Compare: greater than
    public boolean greaterThan(Distance other) {
        return this.toInches() > other.toInches();
    }

    // Compare: less than
    public boolean lessThan(Distance other) {
        return this.toInches() < other.toInches();
    }

    // Convert entire distance to inches
    private float toInches() {
        return feet * 12 + inches;
    }

    // Display the distance
    public void display() {
        System.out.println(feet + " feet " + inches + " inches");
    }

    // Main method for demonstration
    public static void main(String[] args) {
        Distance d1 = new Distance(5, 8.5f);
        Distance d2 = new Distance(4, 11.8f);

        System.out.print("Distance 1: ");
        d1.display();

        System.out.print("Distance 2: ");
        d2.display();

        // Adding distances
        Distance sum = d1.add(d2);
        System.out.print("Sum of distances: ");
        sum.display();

        // Comparisons
        if (d1.equals(d2))
            System.out.println("Distance 1 is equal to Distance 2");
        else if (d1.greaterThan(d2))
            System.out.println("Distance 1 is greater than Distance 2");
        else
            System.out.println("Distance 1 is less than Distance 2");
    }
}
