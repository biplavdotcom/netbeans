/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

class Bank {
    private String bankName = "ABC Bank";

    class Account {
        private int balance = 1000;

        void display() {
            System.out.println("Bank: " + bankName); // Access outer class member
            System.out.println("Balance: " + balance);
        }
    }
}

public class BankDemo {
    public static void main(String[] args) {
        Bank bank = new Bank();                // Outer class object
        Bank.Account account = bank.new Account(); // Inner class object
        account.display();
    }
}
