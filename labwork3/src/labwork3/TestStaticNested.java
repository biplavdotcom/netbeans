/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

class Calculator {
    static int baseValue = 100;

    static class MathHelper {
        static int square(int x) {
            return x * x;
        }

        void showBase() {
            System.out.println("Base value from outer: " + baseValue);
        }
    }
}

public class TestStaticNested {
    public static void main(String[] args) {
        // Access static method directly
        System.out.println("Square of 5: " + Calculator.MathHelper.square(5));

        // Access instance method of nested class
        Calculator.MathHelper helper = new Calculator.MathHelper();
        helper.showBase();
    }
}
