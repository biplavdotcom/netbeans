/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2;

// Base class
class Account {
    protected String accountNumber;
    protected double balance;

    // Constructor
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Method to deposit money
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Method to display account details
    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

// Derived class
class SavingsAccount extends Account {
    private double interestRate;

    // Constructor
    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance); // Call parent constructor
        this.interestRate = interestRate;
    }

    // Override deposit method to include interest
    @Override
    public void deposit(double amount) {
        super.deposit(amount); // Call parent deposit
        double interest = (balance * interestRate) / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }

    // Override displayDetails to include interest rate
    @Override
    public void displayDetails() {
        super.displayDetails(); // Call parent displayDetails
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

// Main class to test
public class Main7 {
    public static void main(String[] args) {
        SavingsAccount mySavings = new SavingsAccount("SA12345", 1000.0, 5.0);

        mySavings.deposit(500);         // Deposit money with interest
        System.out.println();
        mySavings.displayDetails();     // Display all details
        System.out.println("Lab 2, Kshitij Shrestha");
    }
}
