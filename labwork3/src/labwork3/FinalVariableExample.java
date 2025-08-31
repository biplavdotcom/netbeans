/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

public class FinalVariableExample {
    final int MAX_VALUE = 100;

    public void showValue() {
//        MAX_VALUE = 200; cannot assign new value after final
        System.out.println("Max value: " + MAX_VALUE);

    }

    public static void main(String[] args) {
        FinalVariableExample obj = new FinalVariableExample();
        obj.showValue();
    }
}
